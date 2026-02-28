package com.yousef.math;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class inTake extends AppCompatActivity {
RadioButton easy,hard;
EditText editText;
Spinner spinner;
UserInput userInput;

String name;
Intent ToEasy, ToHard, ToMathEasy, ToMathHard, exportInfo;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intake);
        initComponents();

        easy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                name=editText.getText().toString();
                if (spinner.getSelectedItem().toString().equals("סדרה חשבונית")){
                    name=editText.getText().toString();
                    userInput=new UserInput(name,"סדרה חשבונית","קשה");
                    ToMathEasy.putExtra("user", userInput);
                    startActivity(ToMathEasy);
                }
            if (spinner.getSelectedItem().toString().equals("סדרה הנדסית")){
                name=editText.getText().toString();
                userInput=new UserInput(name,"סדרה הנדסית","קשה");
                ToEasy.putExtra("user", userInput);
                startActivity(ToEasy);
            }
            }
        });
        hard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                name=editText.getText().toString();
                if (spinner.getSelectedItem().toString().equals("סדרה חשבונית")) {

                    userInput=new UserInput(name,"סדרה חשבונית","קשה");
                    ToMathHard.putExtra("user", userInput);
                    startActivity(ToMathHard);
                }
                if (spinner.getSelectedItem().toString().equals("סדרה הנדסית")){
                    userInput=new UserInput(name,"סדרה הנדסית","קשה");
                    ToHard.putExtra("user",userInput);
                    startActivity(ToHard);
                }
            }
        });
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
                String item=adapterView.getItemAtPosition(position).toString();
               Toast.makeText(inTake.this, "Item Selected: "+item, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        ArrayList<String> arrayList=new ArrayList<>();
        arrayList.add("סדרה הנדסית");
        arrayList.add("סדרה חשבונית");
        ArrayAdapter<String> adapter=new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,arrayList);
    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
    spinner.setAdapter(adapter);
    }

    private void initComponents() {
        easy=findViewById(R.id.easy);
        hard=findViewById(R.id.hard);
        editText=findViewById(R.id.Nameedittext);
        ToEasy =new Intent(inTake.this, engineeringSequenceEasyFirstLevel.class);
        spinner=findViewById(R.id.spinner);
        ToHard =new Intent(inTake.this, engineeringSequenceHardFirstLevel.class);
        ToMathEasy =new Intent(inTake.this, mathSequenceFirstLevelEasy.class);
        ToMathHard =new Intent(inTake.this,mathSequenceFirstLevelHard.class);

    }
}