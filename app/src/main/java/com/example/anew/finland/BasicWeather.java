package com.example.anew.finland;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class BasicWeather extends AppCompatActivity {
    private Handler handler;
    private WeatherData weatherData;
    private Runnable runnableUi;
    private  String cityName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_basic_weather);
        final EditText weather_city = findViewById(R.id.weather_city);
        Button btn_search = findViewById(R.id.button2);
        final TextView temp = findViewById(R.id.weather_temp);
        final TextView city_name = findViewById(R.id.cityname_);
        final ImageView image = findViewById(R.id.weather_icon);
        final TextView group_wind = findViewById(R.id.group_wind);
        final TextView group_sunny = findViewById(R.id.group_sunny);
        final DataRetriever data = new DataRetriever(this);
        final TextView date90 = findViewById(R.id.date90);
        LocalDate date = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, d MMMM", Locale.ENGLISH);
        String formattedDate = date.format(formatter);
        date90.setText(formattedDate);
        btn_search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handler = new Handler();
                final String queryCity = weather_city.getText().toString();
                cityName = queryCity;
                new Thread() {
                    public void run() {
                        weatherData = data.getWeather(queryCity);
                        handler.post(runnableUi);
                    }
                }.start();
            }
        });
        runnableUi = new Runnable() {
            @Override
            public void run() {
                String weather1 = String.valueOf(weatherData.getWeather());
                int value = (int)weatherData.getTemp();
                city_name.setText(cityName +" Finland");
                temp.setText(String.valueOf(value));
                Drawable drawable;
                if (weather1.equals("Clouds")) {
                    drawable = getResources().getDrawable(R.drawable.cloud);
                } else if (weather1.equals("Rain"))
                    drawable = getResources().getDrawable(R.drawable.rain);
                else if (weather1.equals("Sunny"))
                    drawable = getResources().getDrawable(R.drawable.sunny);
                else {
                    drawable = getResources().getDrawable(R.drawable.snow);
                }
                image.setImageDrawable(drawable);
                group_sunny.setText(weatherData.getWeather());
                group_wind.setText("Wind "+ String.valueOf(weatherData.getSpeed())+" m/s");

            }

        };
        final Intent intent = new Intent(this, mainNavigation.class);
        View close = findViewById(R.id.close_17);
        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(intent);
                finish();
            }
        });
    }
}
