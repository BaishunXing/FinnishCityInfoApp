package com.example.anew.finland;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import java.util.ArrayList;
import java.util.List;


public class BasicSearch extends AppCompatActivity {
    private List<RecycleBean> data = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_basic_search);
        Button btn_search = findViewById(R.id.button4);
        BasicApplication myApplication = (BasicApplication) getApplication();
        final Intent intent = new Intent(this, BasicInformation.class);
        if (myApplication.getCITY_NAME().size() > 0) {
            RecyclerView recyclerView = findViewById(R.id.recycleView);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
            recyclerView.setLayoutManager(linearLayoutManager);
            for (String item : myApplication.getCITY_NAME()) {
                RecycleBean bean = new RecycleBean(item);
                data.add(bean);
            }
            final BasicAdapter basicAdapter = new BasicAdapter(data, this);
            recyclerView.setAdapter(basicAdapter);
            basicAdapter.setMonRecyclerItemClickListener(new BasicAdapter.OnRecyclerItemClickListener() {
                @Override
                public void OnRecyclerItemClick(int position) {
                    RecycleBean bean = basicAdapter.getItem(position);
                    intent.putExtra("cityName", bean.getCity_name());
                    System.out.println(bean.getCity_name());
                    startActivityForResult(intent, 200);
                }
            });
        }
        final EditText cityName = findViewById(R.id.placeholder);
        View close = findViewById(R.id.close_1);
        final Intent intent1 = new Intent(this, mainNavigation.class);

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivityForResult(intent1, 200);
                finish();
            }
        });
        btn_search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent.putExtra("cityName", cityName.getText().toString());
                startActivityForResult(intent, 200);
            }
        });
        String temp = getIntent().getStringExtra("temp");

    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);


        }


}
