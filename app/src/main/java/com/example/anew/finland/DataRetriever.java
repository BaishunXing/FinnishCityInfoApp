package com.example.anew.finland;

import android.content.Context;
import android.content.res.AssetManager;

import java.io.InputStream;
import java.lang.reflect.Array;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import org.json.JSONObject;

import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/**
 * Class DataRetriever
 */
public class DataRetriever {

    //
    // Fields
    //
    public Context context;
    private  static HashMap<String, String> cityNameToCode;

    //
    // Constructors
    //
    public DataRetriever(Context context) {
        this.context = context;
    }


//  // Other methods
//  //
//
//  /**
//   * @return       PopulationData
//   */
    public ArrayList<PopulationData> getPopulation(String cityName) {
        String url = "https://pxdata.stat.fi:443/PxWeb/api/v1/en/StatFin/synt/statfin_synt_pxt_12dy.px";
        JsonNode  data;
        if (cityName == null)
        data = fetchData(url);
        else{
            data = fetchData(url,cityName);
        }
        ArrayList<String> years = new ArrayList<>();
        JsonNode populations = null;

        //System.out.println(municipalityData.toPrettyString() );

        for (JsonNode node :data.get("dimension").get("Vuosi")
                .get("category").get("label")) {
            years.add(node.asText());
        }

        populations = data.get("value");

        ArrayList<PopulationData> populationData = new ArrayList<>();
        int k = 0;
        for (int i = 20; i < populations.size(); i += 21) {
            Integer population = populations.get(i).asInt();
            populationData.add(new PopulationData(Integer.parseInt(years.get(k)), population));
            k++;
        }

        return populationData;
    }
    //
//
//  /**
//   * @return       WeatherData
//   */
    public WeatherData getWeather(String cityName) {
        JsonNode data = sendWeather(cityName);
        return sendWeatherData(data.get("lat").toString(),data.get("lon").toString());
    }

//
//  /**
//   * @return       PoliticalData
//   */
    public  ArrayList<PoliticalData> getPolitics(String cityName) {
        String url = "https://pxdata.stat.fi:443/PxWeb/api/v1/en/StatFin/tyokay/statfin_tyokay_pxt_115x.px";
        JsonNode employment_data = fetchData(url);
        url = "https://pxdata.stat.fi:443/PxWeb/api/v1/en/StatFin/tyokay/statfin_tyokay_pxt_125s.px";
        JsonNode self_sufficiency_data;
        if (cityName == null)
            self_sufficiency_data = fetchData(url);
        else{
            self_sufficiency_data = fetchData(url,cityName);
        }
        ArrayList<String> years = new ArrayList<>();
        JsonNode politics = null;
        JsonNode politics1 = null;
        for (JsonNode node :employment_data.get("dimension").get("Vuosi")
                .get("category").get("label")) {
            years.add(node.asText());
        }
        politics = employment_data.get("value");
        politics1 = self_sufficiency_data.get("value");
        ArrayList<PoliticalData> politicalData = new ArrayList<>();
        int k = 0;
        for (int i = 0; i < politics.size(); i+=3) {
            double employment_rate = politics.get(i).asDouble();
            double self_sufficiency = politics1.get(k).asDouble();
            politicalData.add(new PoliticalData(Integer.parseInt(years.get(k)), employment_rate,self_sufficiency));
            k++;
        }
        return politicalData;
    }

    public JsonNode fetchData(String url) {
        ObjectMapper objectMapper = new ObjectMapper();
        AssetManager assetManager = this.context.getAssets();
        ArrayList<PopulationData> populationData = new ArrayList<>();
        JsonNode data = null;
        try {
            // The query for fetching data from a single municipality is stored in query.json
//          JsonNode jsonQuery = objectMapper.readTree(new File("query.json"));
            // Let's replace the municipality code in the query with the municipality that the user gave
            // as input
            InputStream inputStream = assetManager.open("query.json");
            JsonNode jsonQuery = objectMapper.readTree(inputStream);
            HttpURLConnection con = connectToAPIAndSendPostRequest(url, objectMapper, jsonQuery);
            try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"))) {
                StringBuilder response = new StringBuilder();
                String responseLine = null;
                while ((responseLine = br.readLine()) != null) {
                    response.append(responseLine.trim());
                }
                data = objectMapper.readTree(response.toString());

            }
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return data;

    }

    public static HashMap<String, String> readAreaDataFromTheAPIURL(ObjectMapper objectMapper) {
        JsonNode areas = null;
        try {
            areas = objectMapper.readTree(new URL("https://pxdata.stat.fi:443/PxWeb/api/v1/en/StatFin/synt/statfin_synt_pxt_12dy.px"));

        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        HashMap<String, String> municipalityNamesToCodesMap = createMunicipalityNamesToCodesMap(areas);
        return municipalityNamesToCodesMap;
    }
    private static HashMap<String, String> createMunicipalityNamesToCodesMap(JsonNode areas) {
        JsonNode codes = null;
        JsonNode names = null;

        // Here we find the element "variables", and inside it we have the element "text", that has value "Area".
        // Within the same element, we have the keys "values" which contains the municipality codes (e.g. KU123) as a list
        // and "valueTexts" which contains the municipality names (e.g. Lahti) as a list
        for (JsonNode node :areas.findValue("variables")) {
            if (node.findValue("text").asText().equals("Area")) {
                codes =  node.findValue("values");
                names = node.findValue("valueTexts");
            }
        }

        // Let's store the municipality names as keys, and municipality codes as values in a HashMap

        HashMap<String, String> municipalityNamesToCodesMap = new HashMap<>();

        // Here we can assume that the size of names and codes are equal, at there are as many municipality codes
        // as there are municipality names
        for (int i = 0; i < names.size(); i++) {
            String name = names.get(i).asText();
            String code = codes.get(i).asText();
            municipalityNamesToCodesMap.put(name, code);

        }
        return municipalityNamesToCodesMap;
    }
  /**
   * @param        url
   * @param        query
   */
  private JsonNode fetchData(String url, String query)
  {
      ObjectMapper objectMapper = new ObjectMapper();
      AssetManager assetManager = this.context.getAssets();
      cityNameToCode = readAreaDataFromTheAPIURL(objectMapper);
      ArrayList<PopulationData> populationData = new ArrayList<>();
      JsonNode data = null;
      try {
          // The query for fetching data from a single municipality is stored in query.json
//          JsonNode jsonQuery = objectMapper.readTree(new File("query.json"));
          // Let's replace the municipality code in the query with the municipality that the user gave
          // as input
          InputStream inputStream = assetManager.open("query.json");
          JsonNode jsonQuery = objectMapper.readTree(inputStream);
          String code =  cityNameToCode.get(query);
          ((ObjectNode)jsonQuery.findValue("query").get(0).get("selection")).putArray("values").add(code);
          HttpURLConnection con = connectToAPIAndSendPostRequest(url, objectMapper, jsonQuery);
          try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"))) {
              StringBuilder response = new StringBuilder();
              String responseLine = null;
              while ((responseLine = br.readLine()) != null) {
                  response.append(responseLine.trim());
              }
              data = objectMapper.readTree(response.toString());

          }
      } catch (IOException e) {
          // TODO Auto-generated catch block
          e.printStackTrace();
      }
      return data;

  }
    public  String sendCompany(String cityName){
        if (cityName == null)
            cityName = "Akaa";
        String num = null;
        OkHttpClient client = new OkHttpClient();
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonObject = objectMapper.createObjectNode();
        JsonNode data = null;
        HttpUrl.Builder urlBuilder = HttpUrl.parse("https://avoindata.prh.fi/tr/v1").newBuilder();
        urlBuilder.addQueryParameter("totalResults", "true");
        urlBuilder.addQueryParameter("maxResults=1", "5");
        urlBuilder.addQueryParameter("registeredOffice", cityName);
        urlBuilder.addQueryParameter("companyRegistrationFrom", "2000-02-28");
        String url = urlBuilder.build().toString();
        Request request = new Request.Builder()
                .url(url)
                .build();
        try {
            Response response = client.newCall(request).execute();
            String responseBody = response.body().string();
            data = objectMapper.readTree(responseBody);
            num = data.get("totalResults").toString();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return num;
    }
  private  JsonNode sendWeather(String cityName){
      if (cityName == null)
          cityName = "Akaa";
      OkHttpClient client = new OkHttpClient();
      ObjectMapper objectMapper = new ObjectMapper();
      JsonNode jsonObject = objectMapper.createObjectNode();
      JsonNode data = null;
      HttpUrl.Builder urlBuilder = HttpUrl.parse("https://api.openweathermap.org/geo/1.0/direct").newBuilder();
      urlBuilder.addQueryParameter("q", cityName);
      urlBuilder.addQueryParameter("limit", "1");
      urlBuilder.addQueryParameter("appid", "71e0133d5496cd91d1715995bb57b7b4");
      String url = urlBuilder.build().toString();
      Request request = new Request.Builder()
              .url(url)
              .build();
      try {
          Response response = client.newCall(request).execute();
          String responseBody = response.body().string();
          data = objectMapper.readTree(responseBody);
          data = data.get(0);
          ((ObjectNode) jsonObject).set("lat", data.get("lat"));
          ((ObjectNode) jsonObject).set("lon", data.get("lon"));

      } catch (IOException e) {
          e.printStackTrace();
      }
      return jsonObject;
  }
    private  WeatherData sendWeatherData(String lat, String lon){

        OkHttpClient client = new OkHttpClient();
        double temp = 0;
        double speed = 0;
        String weather = "Sunny";
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode data = null;
        HttpUrl.Builder urlBuilder = HttpUrl.parse("https://api.openweathermap.org/data/2.5/weather").newBuilder();
        urlBuilder.addQueryParameter("lat", lat);
        urlBuilder.addQueryParameter("lon", lon);
        urlBuilder.addQueryParameter("appid", "71e0133d5496cd91d1715995bb57b7b4");
        String url = urlBuilder.build().toString();
        Request request = new Request.Builder()
                .url(url)
                .build();
        try {
            Response response = client.newCall(request).execute();
            String responseBody = response.body().string();
            data = objectMapper.readTree(responseBody);
            temp = data.get("main").get("temp").asDouble() - 273;
            speed = data.get("wind").get("speed").asDouble();
            weather = data.get("weather").get(0).get("main").asText();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new WeatherData(temp,speed,weather);
    }

  private static HttpURLConnection connectToAPIAndSendPostRequest(String uri,ObjectMapper objectMapper, JsonNode jsonQuery)
             throws MalformedURLException, IOException, ProtocolException, JsonProcessingException {
          URL url = new URL (uri);
          HttpURLConnection con = (HttpURLConnection)url.openConnection();

          con.setRequestMethod("POST");
          con.setRequestProperty("Content-Type", "application/json; utf-8");
          con.setRequestProperty("Accept", "application/json");
          con.setDoOutput(true);
          try(OutputStream os = con.getOutputStream()) {
               byte[] input = objectMapper.writeValueAsBytes(jsonQuery);
               os.write(input, 0, input.length);
          }
          return con;
     }
    private String fetchData1(String url, String query)
    {
        ObjectMapper objectMapper = new ObjectMapper();
        AssetManager assetManager = this.context.getAssets();
        cityNameToCode = readAreaDataFromTheAPIURL(objectMapper);
        ArrayList<PopulationData> populationData = new ArrayList<>();
        JsonNode data = null;
        String vaild_licence_num = null;
        try {
            // The query for fetching data from a single municipality is stored in query.json
//          JsonNode jsonQuery = objectMapper.readTree(new File("query.json"));
            // Let's replace the municipality code in the query with the municipality that the user gave
            // as input
            InputStream inputStream = assetManager.open("query1.json");
            JsonNode jsonQuery = objectMapper.readTree(inputStream);
            String code =  cityNameToCode.get(query);
            ((ObjectNode)jsonQuery.findValue("query").get(0).get("selection")).putArray("values").add(code);
            HttpURLConnection con = connectToAPIAndSendPostRequest(url, objectMapper, jsonQuery);
            try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"))) {
                StringBuilder response = new StringBuilder();
                String responseLine = null;
                while ((responseLine = br.readLine()) != null) {
                    response.append(responseLine.trim());
                }
                data = objectMapper.readTree(response.toString());
                vaild_licence_num = data.get("value").get(0).toString();
            }
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return vaild_licence_num;

    }
    public String getVaildLicence(String cityName) {
        String uri = "https://trafi2.stat.fi:443/PXWeb/api/v1/en/TraFi/Ajokortit/010_ajok_tau_101.px";
        return  fetchData1(uri, cityName);
    }
}
