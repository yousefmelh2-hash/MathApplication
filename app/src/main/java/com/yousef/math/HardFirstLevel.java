package com.yousef.math;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;

import androidx.appcompat.app.AppCompatActivity;

public class HardFirstLevel extends AppCompatActivity {
RadioButton radioButton1, radioButton2, radioButtonTrue;
Intent intent;
Button buttonShow, buttonNextQues;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medium_first_level);
        initComponents();
        buttonNextQues.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(intent);
            }
        });
        radioButtonTrue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButtonTrue.setTextColor(Color.GREEN);
                radioButton1.setTextColor(Color.BLACK);
                radioButton2.setTextColor(Color.BLACK);
            }
        });
        radioButton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButtonTrue.setTextColor(Color.BLACK);
                radioButton1.setTextColor(Color.RED);
                radioButton2.setTextColor(Color.BLACK);
            }
        });
        radioButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButton2.setTextColor(Color.RED);
                radioButton1.setTextColor(Color.BLACK);
                radioButtonTrue.setTextColor(Color.BLACK);
            }
        });
    }

    private void initComponents() {
        radioButton1=findViewById(R.id.Radiobutton1);
        radioButton2=findViewById(R.id.Radiobutton2);
        radioButtonTrue=findViewById(R.id.RadiobuttonTrue);
        buttonShow=findViewById(R.id.buttonShow);
        buttonNextQues=findViewById(R.id.buttonNextQues);
        intent=new Intent(getApplicationContext(), HardSecondLevel.class);

    }
}