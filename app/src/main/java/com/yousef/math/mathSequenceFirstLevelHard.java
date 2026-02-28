package com.yousef.math;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class mathSequenceFirstLevelHard extends AppCompatActivity {
    Button buttonShow, buttonNextQues;
    Intent intent, receive;
    int a=0, currentQuestion=0;
    UserInput userInput;
    Question q;


    TextView FirstTV;
    ArrayList<Question> questions=new ArrayList<>();
    boolean answeredCorrectly = false, attempted=false;
    RadioButton radioButton1, radioButton2, radioButton3, radioButtonTrue;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mathsequence_hard_first_level);
        initComponents();
        radioButtonTrue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButtonTrue.setTextColor(Color.GREEN);
                radioButton1.setTextColor(Color.BLACK);
                radioButton2.setTextColor(Color.BLACK);
                radioButton3.setTextColor(Color.BLACK);
                if (!answeredCorrectly&& !attempted) {
                    a++;
                    answeredCorrectly = true;
                    q.setText(FirstTV.getText().toString());
                    q.setYourAnswer(radioButtonTrue.getText().toString());
                    attempted=true;
                    q.setRightAnswer(radioButtonTrue.getText().toString());
                    q.setRight(true);
                }
            }
        });
        radioButton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButton1.setTextColor(Color.RED);
                radioButton2.setTextColor(Color.BLACK);
                radioButton3.setTextColor(Color.BLACK);
                radioButtonTrue.setTextColor(Color.BLACK);
                if (!answeredCorrectly&& !attempted) {


                    q.setText(FirstTV.getText().toString());
                    q.setYourAnswer(radioButton1.getText().toString());
                    attempted=true;
                    q.setRightAnswer(radioButtonTrue.getText().toString());
                    q.setRight(false);
                }
            }
        });
        radioButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButton2.setTextColor(Color.RED);
                radioButton1.setTextColor(Color.BLACK);
                radioButton3.setTextColor(Color.BLACK);
                radioButtonTrue.setTextColor(Color.BLACK);
                if (!answeredCorrectly&& !attempted) {


                    q.setText(FirstTV.getText().toString());
                    q.setYourAnswer(radioButton2.getText().toString());
                    attempted=true;
                    q.setRightAnswer(radioButtonTrue.getText().toString());
                    q.setRight(false);
                }
            }
        });
        radioButton3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButton3.setTextColor(Color.RED);
                radioButtonTrue.setTextColor(Color.BLACK);
                radioButton1.setTextColor(Color.BLACK);
                radioButton2.setTextColor(Color.BLACK);
                if (!answeredCorrectly&& !attempted) {


                    q.setText(FirstTV.getText().toString());
                    q.setYourAnswer(radioButton3.getText().toString());
                    attempted=true;
                    q.setRightAnswer(radioButtonTrue.getText().toString());
                    q.setRight(false);
                }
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
                if (q.getYourAnswer() != null && !q.getYourAnswer().isEmpty()) {
                    questions.add(currentQuestion,q);
                }

                // Reset UI
                resetColors();
                answeredCorrectly = false;
                attempted = false;

                // Increment question index
                currentQuestion++;
                q = new Question();

                // Load the next question based on currentQuestion
                switch (currentQuestion) {
                    case 1:
                        Question2();
                        break;
                    case 2:
                        Question3();
                        break;
                    default:
                        // Quiz finished, maybe open StatsActivity
                        intent=new Intent(getApplicationContext(), Stats99.class);
                        intent.putExtra("array" ,questions);
                        intent.putExtra("a", a);
                        intent.putExtra("user", userInput);
                        startActivity(intent);
                        return;
                }
            }
        });
    }

    private void initComponents() {
        buttonShow=findViewById(R.id.buttonShow);
        buttonNextQues=findViewById(R.id.buttonNextQues);
        radioButton1=findViewById(R.id.Radiobutton1);
        radioButton2=findViewById(R.id.Radiobutton2);
        radioButton3=findViewById(R.id.Radiobutton3);
        radioButtonTrue=findViewById(R.id.RadiobuttonTrue);
        FirstTV=findViewById(R.id.FirstTV);
         receive = getIntent();
        a = receive.getIntExtra("a",0);
        q=new Question();
        receive=getIntent();
        userInput= (UserInput) receive.getSerializableExtra("user");
    }
    private void resetColors() {
        radioButton1.setTextColor(Color.BLACK);
        radioButton2.setTextColor(Color.BLACK);
        radioButton3.setTextColor(Color.BLACK);
        radioButtonTrue.setTextColor(Color.BLACK);
    }
    private void Question2(){
        ViewGroup parent = (ViewGroup) radioButtonTrue.getParent();

        // remove and re-add in reverse order
        parent.removeView(radioButtonTrue);
        parent.removeView(radioButton1);

        parent.addView(radioButton1);   // first
        parent.addView(radioButtonTrue); // second


        radioButtonTrue.setVisibility(View.VISIBLE);
        radioButton1.setVisibility(View.VISIBLE);

        radioButton1.setText("3");
        radioButton2.setText("-5");
        radioButton3.setText("4");
        radioButtonTrue.setText("1");
        FirstTV.setText("סכום 5 האיברים הראשונים הוא 25\n" +
                "\n" +
                "סכום 10 האיברים הראשונים הוא 100, מצא את האיבר הראשון בסדרה");
    }
    private void Question3(){
        ViewGroup parent = (ViewGroup) radioButtonTrue.getParent();

        // remove and re-add in reverse order
        parent.removeView(radioButtonTrue);
        parent.removeView(radioButton3);

        parent.addView(radioButton3);   // first
        parent.addView(radioButtonTrue); // second


        radioButtonTrue.setVisibility(View.VISIBLE);
        radioButton3.setVisibility(View.VISIBLE);

        radioButton1.setText("11");
        radioButton2.setText("9");
        radioButton3.setText("12");
        radioButtonTrue.setText("10");

        FirstTV.setText(" בסדרה חשבונית יש 20 איברים.\n" +
                "ידוע כי:\n" +
                "האיבר הראשון חיובי\n" +
                "האיבר האחרון שלילי\n" +
                "סכום כל האיברים שווה ");
    }
}