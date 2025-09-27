package com.example.anew.finland;

import android.content.Intent;
import android.graphics.Color;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import java.util.ArrayList;

public class BasicQuiz extends AppCompatActivity {

    private static ArrayList<Quiz>  quiz_list = Quiz.buildQuiz();
    private int correct = 0;
    private  String choice_answer="";
    private int question_to = 1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_basic_quiz);
        final View question_len = findViewById(R.id.quesstion_len);
        final TextView question = findViewById(R.id.question_name);
        final TextView question_id = findViewById(R.id.quiz_id);
        final View result1 = findViewById(R.id.result1);
        final View result2 = findViewById(R.id.result2);
        final View group6 = findViewById(R.id.group_6);
        final int unit_len = group6.getLayoutParams().width / 10;
        question_id.setText("1/10");
        question_len.getLayoutParams().width = unit_len;
        question.setText(quiz_list.get(0).getQuestion());
        final TextView answer1 = findViewById(R.id.answer1);
        final TextView answer2 = findViewById(R.id.answer2);
        final View nextQuestion = findViewById(R.id.next);
        final TextView quiz_count = findViewById(R.id.quiz_count);
        final View close = findViewById(R.id.group_10);
        answer1.setText(quiz_list.get(0).getOption1());
        answer2.setText(quiz_list.get(0).getOption2());
        result1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                choice_answer = answer1.getText().toString();
                result1.setBackgroundColor(getResources().getColor(R.color.colorPrimary));
                result2.setBackgroundColor(Color.parseColor("#EDE8E3"));
            }
        });
        result2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                choice_answer = answer2.getText().toString();
                result2.setBackgroundColor(getResources().getColor(R.color.colorPrimary));
                result1.setBackgroundColor(Color.parseColor("#EDE8E3"));
            }
        });
        final Intent intent = new Intent(this, BasicResult.class);
        nextQuestion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (question_to >= 10){
                    intent.putExtra("quizCount", quiz_count.getText().toString());
                    intent.putExtra("correct", String.valueOf(correct));
                    startActivityForResult(intent, 200);
                }
                else{
                    if (choice_answer.equals(quiz_list.get(question_to - 1).getResult_id())){
                        correct += 1;
                    }
                    question_to++;
                    question_len.getLayoutParams().width = unit_len * question_to;
                    question_len.requestLayout();
                    question_id.setText(question_to + "/10");
                    question.setText(quiz_list.get(question_to -  1).getQuestion());
                    answer1.setText(quiz_list.get(question_to - 1).getOption1());
                    answer2.setText(quiz_list.get(question_to - 1).getOption2());
                    result2.setBackgroundColor(Color.parseColor("#EDE8E3"));
                    result1.setBackgroundColor(Color.parseColor("#EDE8E3"));

                }
            }
        });
        final Intent intent1 = new Intent(this, mainNavigation.class);
        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(intent1);
                finish();
            }
        });

    }
}
