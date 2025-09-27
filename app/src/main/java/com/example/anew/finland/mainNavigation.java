package com.example.anew.finland;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.TextView;

public class mainNavigation extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_navigation);
        TextView view = findViewById(R.id.basic_infor);
        final Intent intent = new Intent(this, BasicSearch.class);
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivityForResult(intent, 200);
            }
        });
        TextView  quiz_btn = findViewById(R.id.quiz);
        final Intent intent1 = new Intent(this, BasicQuiz.class);
        quiz_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivityForResult(intent1, 200);
            }
        });
        TextView view_compare = findViewById(R.id.compare);
        final Intent intent2 = new Intent(this, BasicCompare.class);
        view_compare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivityForResult(intent2, 200);
            }
        });
        TextView view_weather = findViewById(R.id.weather);
        final Intent intent3 = new Intent(this, BasicWeather.class);
        view_weather.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivityForResult(intent3, 200);
            }
        });

    }

}
