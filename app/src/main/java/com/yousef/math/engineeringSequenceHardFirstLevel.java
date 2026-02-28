package com.yousef.math;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class engineeringSequenceHardFirstLevel extends AppCompatActivity {
RadioButton radioButton1, radioButton2, radioButtonTrue;
    Intent intent, reiceve;
    TextView FirstTV;

    int a=0, currentQuestion=0;
    UserInput userInput;

    Question q;
    ArrayList<Question> questions = new ArrayList<>();
    boolean answeredCorrectly = false, attempted=false;
Button buttonShow, buttonNextQues;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_engineeringsequence_hard_first_level);
        initComponents();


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
        radioButtonTrue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButtonTrue.setTextColor(Color.GREEN);
                radioButton1.setTextColor(Color.BLACK);
                radioButton2.setTextColor(Color.BLACK);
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

        buttonShow.setOnClickListener(new View.OnClickListener() {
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
                radioButtonTrue.setTextColor(Color.BLACK);
                if (!answeredCorrectly&& !attempted) {
                    q.setText(FirstTV.getText().toString());
                    q.setYourAnswer(radioButton2.getText().toString());
                    q.setRightAnswer(radioButtonTrue.getText().toString());
                    attempted=true;
                }
            }
        });
    }
    private void resetColors() {
        radioButton1.setTextColor(Color.BLACK);
        radioButton2.setTextColor(Color.BLACK);
        radioButtonTrue.setTextColor(Color.BLACK);
    }
    private void Question2(){
        ViewGroup parent = (ViewGroup) radioButtonTrue.getParent();

        // remove and re-add in reverse order
        parent.removeView(radioButtonTrue);
        parent.removeView(radioButton2);

        parent.addView(radioButton2);   // first
        parent.addView(radioButtonTrue); // second


        radioButtonTrue.setVisibility(View.VISIBLE);
        radioButton2.setVisibility(View.VISIBLE);

        radioButton1.setText("אי אפשר לקבוע בלי עוד נתונים");
        radioButton2.setText("a5=-2, a5=-1");
        radioButtonTrue.setText("a5=-1, a5=1");
        FirstTV.setText("נתונה סדרה הנדסית שמנתה Q, נתון: a3*a7=1 מצא את a5, (מצא את שתי הפשריות)");
    }
    private void Question3(){
        ViewGroup parent = (ViewGroup) radioButtonTrue.getParent();

        // remove and re-add in reverse order
        parent.removeView(radioButtonTrue);
        parent.removeView(radioButton1);

        parent.addView(radioButton1);   // first
        parent.addView(radioButtonTrue); // second


        radioButtonTrue.setVisibility(View.VISIBLE);
        radioButton1.setVisibility(View.VISIBLE);

        radioButton1.setText("2");
        radioButton2.setText("5");
        radioButtonTrue.setText("4");
        FirstTV.setText("בסדרה הנדסית חיובית נתון\n" +
                "a4+a2=20\n" +
                "a5+a3=80\n" +
                "חשב את היבר הראשון של הדסרה");
    }
    private void initComponents() {
        radioButton1=findViewById(R.id.Radiobutton1);
        radioButton2=findViewById(R.id.Radiobutton2);
        radioButtonTrue=findViewById(R.id.RadiobuttonTrue);
        buttonShow=findViewById(R.id.buttonShow);

        buttonNextQues=findViewById(R.id.buttonNextQues);
        FirstTV=findViewById(R.id.FirstTV);
        q=new Question();
        reiceve=getIntent();
        userInput= (UserInput) reiceve.getSerializableExtra("user");



    }

}