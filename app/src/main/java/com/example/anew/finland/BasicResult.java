package com.example.anew.finland;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class BasicResult extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_basic_result);
         String quizCount = getIntent().getStringExtra("quizCount");
         String correct = getIntent().getStringExtra("correct");
         TextView quiz_c = findViewById(R.id.results_of_);
         TextView correct_id = findViewById(R.id.correct_id);
         quiz_c.setText("Results of  Quiz #" + quizCount);
        final Intent intent = new Intent(this, mainNavigation.class);
         correct_id.setText(correct);
         View close = findViewById(R.id.close_10);
         close.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View view) {
                 startActivity(intent);
                 finish();
             }
         });
    }
}
