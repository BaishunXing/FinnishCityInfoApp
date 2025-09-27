package com.example.anew.finland;

import android.content.Intent;
import android.graphics.Color;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.jjoe64.graphview.series.BarGraphSeries;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import lecho.lib.hellocharts.model.PieChartData;
import lecho.lib.hellocharts.model.SliceValue;
import lecho.lib.hellocharts.view.PieChartView;

public class BasicCompare extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_basic_compare);
        View close = findViewById(R.id.close_5);
        final Intent intent = new Intent(this, mainNavigation.class);
        final View compare_view = findViewById(R.id.compare_view);
        final TextView compare_1 = findViewById(R.id.compare);
        final TextView contrast =  findViewById(R.id.lahti_vs_ta);
        final TextView city1 = findViewById(R.id.city_1);
        final TextView city2 = findViewById(R.id.city_2);
        final PieChartView pieChartView1 = findViewById(R.id.pie_chart1);
        final PieChartView pieChartView2 = findViewById(R.id.pie_chart2);
        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(intent);
                finish();
            }
        });
       final  BasicApplication myApplication = (BasicApplication) getApplication();
        if (myApplication.getCITY_NAME().size() > 0) {
            final ArrayList<String> d = new ArrayList<>();
            for (String item : myApplication.getCITY_NAME()) {
                d.add(item);
            }
            final MyGraphView graphView = findViewById(R.id.bar_chart);
            if (d.size() >= 2) {

                compare_view.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        int first_index = random_index(d.size() - 1);
                        int last_index;
                        if(first_index == 0){
                             last_index = first_index +  1;
                        }
                        else{
                            last_index = first_index - 1;
                        }
                        String city1_name = d.get(first_index);
                        String city2_name = d.get(last_index);
                        contrast.setText(city1_name + " vs " + city2_name);
                        city1.setText(city1_name);
                        city2.setText(city2_name);
                        ArrayList<MunicipalityData> municipalityData1 = myApplication.getCITY_INFORMATION().get(city1_name);
                        ArrayList<MunicipalityData> municipalityData2 = myApplication.getCITY_INFORMATION().get(city2_name);
                        graphView.invalidate();
                        graphView.removeAllSeries();
                        compareData[] data1 = new compareData[]{
                                new compareData(2017, municipalityData1.get(27).getNew_attribute_2().getPopulation()),
                                new compareData(2018, municipalityData1.get(28).getNew_attribute_2().getPopulation()),
                                new compareData(2019, municipalityData1.get(29).getNew_attribute_2().getPopulation()),
                                new compareData(2020, municipalityData1.get(30).getNew_attribute_2().getPopulation()),
                                new compareData(2021, municipalityData1.get(31).getNew_attribute_2().getPopulation()),
                                new compareData(2022, municipalityData1.get(32).getNew_attribute_2().getPopulation()),
                        };

                        compareData[] data2 = new compareData[]{
                                new compareData(2017, municipalityData2.get(27).getNew_attribute_2().getPopulation()),
                                new compareData(2018, municipalityData2.get(28).getNew_attribute_2().getPopulation()),
                                new compareData(2019, municipalityData2.get(29).getNew_attribute_2().getPopulation()),
                                new compareData(2020, municipalityData2.get(30).getNew_attribute_2().getPopulation()),
                                new compareData(2021, municipalityData2.get(31).getNew_attribute_2().getPopulation()),
                                new compareData(2022, municipalityData2.get(32).getNew_attribute_2().getPopulation()),
                        };
                        BarGraphSeries<compareData> series1 = new BarGraphSeries<>(data1);
                        BarGraphSeries<compareData> series2 = new BarGraphSeries<>(data2);
                        series1.setColor(getResources().getColor(R.color.legend1));
                        series2.setColor(getResources().getColor(R.color.legend2));
                        series1.setSpacing(5);
                        series2.setSpacing(5);
                        graphView.addSeries(series1);
                        graphView.addSeries(series2);

                        graphView.getGridLabelRenderer().setHorizontalAxisTitle("year");
                        graphView.getGridLabelRenderer().setVerticalAxisTitle("population");

                        graphView.getGridLabelRenderer().setTextSize(16);
                        graphView.getGridLabelRenderer().setHorizontalLabelsColor(Color.BLACK);
                        graphView.getGridLabelRenderer().setVerticalLabelsColor(Color.BLACK);
                        List<SliceValue> pieData = new ArrayList<>();
                        int d1 = (int)municipalityData1.get(32).getNew_attribute().getWorkplace_self_sufficiency();
                        int d2 = (int)municipalityData2.get(32).getNew_attribute().getWorkplace_self_sufficiency();
                        pieData.add(new SliceValue(d1,getResources().getColor(R.color.legend1)));
                        pieData.add(new SliceValue(d2, getResources().getColor(R.color.legend2)));
                        PieChartData  data = new PieChartData(pieData);
                        data.setSlicesSpacing(2);
                        pieChartView1.setChartRotationEnabled(false);
                        data.setValueLabelBackgroundAuto(true);
                        pieChartView1.setChartRotationEnabled(false);
                        data.setCenterText1("self-sufficiency");
                        data.setCenterText1FontSize(10);
                        data.setCenterText1Color(Color.BLACK);
                        data.setHasLabels(true);
                        data.setHasLabelsOnlyForSelected(false);
                        data.setHasLabelsOutside(false);
                        data.setHasCenterCircle(true);
                        pieChartView1.setPieChartData(data);
//                        1232123
                        List<SliceValue> pieData1 = new ArrayList<>();
                        d1 = (int)municipalityData1.get(32).getNew_attribute().getEmployment_rate();
                        d2 = (int)municipalityData2.get(32).getNew_attribute().getEmployment_rate();
                        pieData1.add(new SliceValue(d1,getResources().getColor(R.color.legend1)));
                        pieData1.add(new SliceValue(d2, getResources().getColor(R.color.legend2)));
                        PieChartData  data3 = new PieChartData(pieData1);
                        data3.setSlicesSpacing(2);
                        pieChartView2.setChartRotationEnabled(false);
                        data.setValueLabelBackgroundAuto(true);
                        data3.setCenterText1("employment rate");
                        data3.setCenterText1FontSize(10);
                        data3.setCenterText1Color(Color.BLACK);
                        data3.setHasLabels(true);
                        data3.setHasLabelsOnlyForSelected(false);
                        data3.setHasLabelsOutside(false);
                        data3.setHasCenterCircle(true);
                        pieChartView2.setPieChartData(data3);

                    }
                });

            }
        }

    }
    public int random_index(int num){
        Random random = new Random();
        int randomNumber = random.nextInt(num);
        return randomNumber;
    }
}
