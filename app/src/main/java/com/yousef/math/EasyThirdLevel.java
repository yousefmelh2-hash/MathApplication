package com.yousef.math;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;

import androidx.appcompat.app.AppCompatActivity;

public class EasyThirdLevel extends AppCompatActivity {
    Button buttonShow, buttonNextQues;
    Intent intent, recieve;
    int a=0;
    RadioButton radioButton1, radioButton2, radioButton3, radioButtonTrue;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_easy_third_level);
        initComponents();
        radioButtonTrue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButtonTrue.setTextColor(Color.GREEN);
                radioButton1.setTextColor(Color.BLACK);
                radioButton2.setTextColor(Color.BLACK);
                a++;
                radioButton3.setTextColor(Color.BLACK);
            }
        });
        radioButton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButton1.setTextColor(Color.RED);
                radioButton2.setTextColor(Color.BLACK);
                radioButton3.setTextColor(Color.BLACK);
                radioButtonTrue.setTextColor(Color.BLACK);
            }
        });
        radioButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButton2.setTextColor(Color.RED);
                radioButton1.setTextColor(Color.BLACK);
                radioButton3.setTextColor(Color.BLACK);
                radioButtonTrue.setTextColor(Color.BLACK);
            }
        });
        radioButton3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButton3.setTextColor(Color.RED);
                radioButtonTrue.setTextColor(Color.BLACK);
                radioButton1.setTextColor(Color.BLACK);
                radioButton2.setTextColor(Color.BLACK);
            }
        });
        buttonShow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButtonTrue.setTextColor(Color.GREEN);
            }
        });
        buttonNextQues.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(intent);
            }
        });
    }

    private void initComponents() {
        recieve=getIntent();
        a=recieve.getExtras().getInt("a");
        buttonShow=findViewById(R.id.buttonShow);
        buttonNextQues=findViewById(R.id.buttonNextQues);
        radioButton1=findViewById(R.id.Radiobutton1);
        radioButton2=findViewById(R.id.Radiobutton2);
        radioButton3=findViewById(R.id.RadiobuttonTrue1);
        radioButtonTrue=findViewById(R.id.RadiobuttonTrue);
        intent=new Intent(getApplicationContext(), inTake.class);
        intent.putExtra("a",a);
             }
        }