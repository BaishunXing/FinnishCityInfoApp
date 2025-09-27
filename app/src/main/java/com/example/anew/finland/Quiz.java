package com.example.anew.finland;

import java.util.*;


/**
 * Class Quiz
 */
public class Quiz {

  //
  // Fields
  //
 private String question_id;
 private String question;
 private String option1;
 private String option2;
 private String option3;
 private String option4;
 private String result_id;
 public static ArrayList<Quiz> quiz_list;
  
  //
  // Constructors
  //
  public Quiz () { };
  
  //
  // Methods
  //
    public Quiz(String question_id, String question, String option1, String option2, String option3, String option4, String result_id) {
        this.question_id = question_id;
        this.question = question;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
        this.result_id = result_id;
    }

    public String getQuestion_id() {
        return question_id;
    }

    public void setQuestion_id(String question_id) {
        this.question_id = question_id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getOption1() {
        return option1;
    }

    public void setOption1(String option1) {
        this.option1 = option1;
    }

    public String getOption2() {
        return option2;
    }

    public void setOption2(String option2) {
        this.option2 = option2;
    }

    public String getOption3() {
        return option3;
    }

    public void setOption3(String option3) {
        this.option3 = option3;
    }

    public String getOption4() {
        return option4;
    }

    public void setOption4(String option4) {
        this.option4 = option4;
    }

    public String getResult_id() {
        return result_id;
    }

    public void setResult_id(String result_id) {
        this.result_id = result_id;
    }

    public static ArrayList<Quiz> buildQuiz()
    {
        ArrayList<String> problem = new ArrayList<>();
        ArrayList<String> result = new ArrayList<>();
        problem.add("How many companies were registered in Espoo during the past 12 months?");
        List<List<String>> optionList = new ArrayList<>();
        optionList.add(new ArrayList<String>());
        optionList.get(0).add("1000");
        optionList.get(0).add("1518");
        optionList.get(0).add("1200");
        optionList.get(0).add("1600");
        result.add("1518");
        optionList.add(new ArrayList<String>());
        optionList.add(new ArrayList<String>());
        problem.add("What is the number of valid driver's licenses in Lahti?");
        optionList.get(1).add("50000");
        optionList.get(1).add("78496");
        optionList.get(1).add("28");
        optionList.get(1).add("43");
        result.add("78496");
        problem.add("How many companies were registered in Eura during the past 12 months?");
        optionList.get(2).add("100");
        optionList.get(2).add("28");
        optionList.get(2).add("30");
        optionList.get(2).add("50");
        result.add("28");

        optionList.add(new ArrayList<String>());
        problem.add("What is the number of valid driver's licenses in Eura?");
        optionList.get(3).add("8287");
        optionList.get(3).add("8500");
        optionList.get(3).add("28");
        optionList.get(3).add("40");
        result.add("8287");
        optionList.add(new ArrayList<String>());
        problem.add("How many companies were registered in Akaa during the past 12 months?");
        optionList.get(4).add("100");
        optionList.get(4).add("43");
        optionList.get(4).add("28");
        optionList.get(4).add("43");
        result.add("43");
        optionList.add(new ArrayList<String>());
        problem.add("What is the number of valid driver's licenses in Akaa?");
        optionList.get(5).add("12000");
        optionList.get(5).add("11316");
        optionList.get(5).add("28");
        optionList.get(5).add("46");
        result.add("11316");
        optionList.add(new ArrayList<String>());
        problem.add("What is the average total Cost index of taxi transportation in Finland in 2020?");
        optionList.get(6).add("101.5");
        optionList.get(6).add("117.6");
        optionList.get(6).add("28");
        optionList.get(6).add("43");
        result.add("117.6");
        optionList.add(new ArrayList<String>());
        problem.add("How many companies were registered in Lahti during the past 12 months?");
        optionList.get(7).add("2789");
        optionList.get(7).add("2600");
        optionList.get(7).add("28");
        optionList.get(7).add("43");
        result.add("2789");
        optionList.add(new ArrayList<String>());
        problem.add("What is the number of water traffic accidents due to recreational boating in Finland in 2022?");
        optionList.get(8).add("1619");
        optionList.get(8).add("2000");
        optionList.get(8).add("28");
        optionList.get(8).add("43");
        result.add("1619");
        optionList.add(new ArrayList<String>());
        problem.add("How many companies were registered in Tamphere during the past 12 months?");
        optionList.get(9).add("8000");
        optionList.get(9).add("7988");
        optionList.get(9).add("28");
        optionList.get(9).add("43");
        result.add("7988");
        quiz_list = new ArrayList<>();
        for(int i = 0;i <10;i++){
            quiz_list.add(new Quiz(String.valueOf(i + 1),problem.get(i),optionList.get(i).get(0),optionList.get(i).get(1),optionList.get(i).get(2),optionList.get(i).get(3),result.get(i)));
        }
        return quiz_list;
    }
    //
  // Accessor methods
  //

  //
  // Other methods
  //


}
