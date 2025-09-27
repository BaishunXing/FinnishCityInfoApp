package com.example.anew.finland;

import android.content.Intent;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import java.util.ArrayList;

public class BasicInformation extends AppCompatActivity {
    private Handler handler;
    private String city_name;
    private ArrayList<MunicipalityData> municipalityData = new ArrayList<MunicipalityData>();
    private Runnable runnableUi;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_basic_information);
        final String queryCity = getIntent().getStringExtra("cityName");
        final DataRetriever  data = new DataRetriever(this);
        final View close_4 = findViewById(R.id.close_4);
        final TextView city = findViewById(R.id.lahti);
        final TextView population = findViewById(R.id.population_);
        final TextView emloyment_rate = findViewById(R.id.employment_);
        final BasicApplication myApplication = (BasicApplication) getApplication();
        FIFOList<String> fifoList = myApplication.getCITY_NAME();
        final TextView sufficiency_ = findViewById(R.id.sufficiency_);
        final TextView company_num = findViewById(R.id.company_num);
        final TextView valid_licence = findViewById(R.id.vaild_licence);
        Boolean flag = false;
        if (fifoList != null){
            for (String item : myApplication.getCITY_NAME()) {
                if (item.equals(queryCity)){
                    flag =true;
                    break;
                }
            }
        }
        if (flag ) {
            city.setText(queryCity);
            municipalityData = myApplication.getCITY_INFORMATION().get(queryCity);
            String formattedNumber = String.format("%.2f", municipalityData.get(32).getNew_attribute_2().getPopulation() / 1000.0);
            population.setText("Population: " + formattedNumber + "K");
            emloyment_rate.setText("Employment Rate: " + String.valueOf(municipalityData.get(32).getNew_attribute().getEmployment_rate()) + "%");
            sufficiency_.setText("workplace self-sufficiency: " + String.valueOf(municipalityData.get(32).getNew_attribute().getWorkplace_self_sufficiency() +"%"));
            double c = Double.parseDouble(municipalityData.get(32).getRegistered_company_num()) /1000;
            String f = String.format("%.2f", c);
            company_num.setText("registered companies: " + f + "K");
            c = Double.parseDouble(municipalityData.get(32).getValid_licence_num()) / 1000;
            f = String.format("%.2f", c);
            valid_licence.setText("valid driving licences: " + f + "K");
        }
        else {
            handler = new Handler();
            new Thread() {
                public void run() {
                    String company_num = data.sendCompany(queryCity);
                    String valid_licence_num = data.getVaildLicence(queryCity);
                    ArrayList<PopulationData> populationData = data.getPopulation(queryCity);
                    ArrayList<PoliticalData> politicalData = data.getPolitics(queryCity);
                    municipalityData = new ArrayList<>();
                    for (int i = 0; i < populationData.size(); i++) {
                        municipalityData.add(new MunicipalityData(politicalData.get(i + 3), populationData.get(i), company_num , valid_licence_num));
                    }
                    city_name = queryCity;
                    handler.post(runnableUi);
                }
            }.start();
            runnableUi = new Runnable() {
                @Override
                public void run() {
                    city.setText(city_name);
                    String formattedNumber = String.format("%.2f", municipalityData.get(32).getNew_attribute_2().getPopulation() / 1000.0);
                    population.setText("Population: " + formattedNumber + "K");
                    emloyment_rate.setText("Employment Rate: " + String.valueOf(municipalityData.get(32).getNew_attribute().getEmployment_rate()) + "%");
                    sufficiency_.setText("workplace self-sufficiency: " + String.valueOf(municipalityData.get(32).getNew_attribute().getWorkplace_self_sufficiency() + "%"));
                    double c = Double.parseDouble(municipalityData.get(32).getRegistered_company_num()) /1000;
                    String f = String.format("%.2f", c);
                    company_num.setText("registered companies: " + f + "K");
                    c = Double.parseDouble(municipalityData.get(32).getValid_licence_num()) /1000;
                    f = String.format("%.2f", c);
                    valid_licence.setText("valid driving licences: " + f + "K");
                    myApplication.getCITY_NAME().add(city_name);
                    myApplication.getCITY_INFORMATION().put(city_name,municipalityData);
                }
            };
        }
        final Intent intent = new Intent(this, BasicSearch.class);
        close_4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(intent);
                finish();
            }
        });
    }
}
