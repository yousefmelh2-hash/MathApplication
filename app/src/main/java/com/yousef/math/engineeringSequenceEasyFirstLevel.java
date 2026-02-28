package com.yousef.math;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import java.util.Arrays;

import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class engineeringSequenceEasyFirstLevel extends AppCompatActivity {
Button buttonShow, buttonNextQues, buttonStop;
Intent  receive;
RadioGroup rgEngSeqEasy;

    ArrayList<Question> questions=new ArrayList<>();
int a=0, currentQuestion=0;
UserInput userInput;
TextView firstTv;
    Question q;
    boolean answeredCorrectly = false, attempted=false;
RadioButton radioButton1, radioButton2, radioButton3, radioButtonTrue;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_engineeringsequence_easy_first_level);
        initComponents();
        q = new Question();

        radioButtonTrue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radioButtonTrue.setTextColor(Color.GREEN);
                radioButton1.setTextColor(Color.BLACK);
                radioButton2.setTextColor(Color.BLACK);
                if (!answeredCorrectly&& !attempted) {
                    a++;
                    answeredCorrectly = true;
                    q.setText(firstTv.getText().toString());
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


                    q.setText(firstTv.getText().toString());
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


                    q.setText(firstTv.getText().toString());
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


                    q.setText(firstTv.getText().toString());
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
                rgEngSeqEasy.clearCheck();

                if (q != null && attempted) {
                    questions.add(q);
                }

                attempted = false;
                answeredCorrectly = false;
                resetColors();
                currentQuestion++;

                if (!buttonStop.isPressed()) {

                    int[] geoSequence = GenerateGeoSequence();
                    intializenewQuestion(geoSequence);

                } else {

                    Intent intent = new Intent(getApplicationContext(), Stats99.class);
                    intent.putExtra("array", questions);
                    intent.putExtra("a", a);
                    intent.putExtra("user", userInput);
                    startActivity(intent);
                }
            }
        });



        buttonStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getApplicationContext(), Stats99.class);
                intent.putExtra("a", a);
                intent.putExtra("array" ,questions);
                intent.putExtra("user", userInput);
                startActivity(intent);
            }
        });
    }

    private void initComponents() {
        buttonShow=findViewById(R.id.buttonShow);
        buttonNextQues=findViewById(R.id.buttonNextQues);
        radioButton1=findViewById(R.id.Radiobutton1);
        radioButton2=findViewById(R.id.Radiobutton2);
        buttonStop=findViewById(R.id.StopButton);

        radioButton3=findViewById(R.id.Radiobutton3);
        firstTv=findViewById(R.id.FirstTV);
        radioButtonTrue=findViewById(R.id.RadiobuttonTrue);
        receive=getIntent();
        userInput= (UserInput) receive.getSerializableExtra("user");
        rgEngSeqEasy=findViewById(R.id.rgEngSeqEasy);
    }
    public static int[] getRandomGeometricSequence() {
        Random rand = new Random();

        int[] sequence = new int[6];

        // First term: random int between 1 and 10
        int first = 1 + rand.nextInt(10);  // 1 <= first <= 10
        sequence[0] = first;

        // Ratio: random int between 2 and 5
        int ratio = 2 + rand.nextInt(4);  // 2 <= ratio <= 5

        // Fill the sequence
        for (int i = 1; i < 6; i++) {
            sequence[i] = sequence[i - 1] * ratio;
        }

        return sequence; // left-to-right
    }


    public static String getRandomWord() {
        String[] words = {
                "מצא את האיבר ה-6 בסדרה.",            // 6th term
                "חשב את סכום הסדרה עד לאיבר ה-6.",   // sum up to 6th term
                "מצא את הפרש בין האיברים ה-1 וה-6."  // difference from 1st to 6th
        };
        int index = (int) (Math.random() * words.length);
        return words[index];
    }


    private void shuffleButtons() {
        ViewGroup parent = (ViewGroup) radioButtonTrue.getParent();
        RadioButton[] buttons = {radioButtonTrue, radioButton1, radioButton2, radioButton3};
        parent.removeAllViews();
        List<RadioButton> list = Arrays.asList(buttons);
        Collections.shuffle(list);
        for (RadioButton rb : list) {
            parent.addView(rb);
        }
    }

    // =====================
    // RESET COLORS
    // =====================
    private void resetColors() {
        radioButton1.setTextColor(Color.BLACK);
        radioButton2.setTextColor(Color.BLACK);
        radioButton3.setTextColor(Color.BLACK);
        radioButtonTrue.setTextColor(Color.BLACK);
    }


    private void changeOrder1() {

        ViewGroup parent = (ViewGroup) radioButtonTrue.getParent();

        // collect buttons
        RadioButton[] buttons = {
                radioButtonTrue,
                radioButton1,
                radioButton2,
                radioButton3
        };

        // remove all
        parent.removeAllViews();

        // shuffle order
        List<RadioButton> list = Arrays.asList(buttons);
        Collections.shuffle(list);

        // re-add in random order
        for (RadioButton rb : list) {
            parent.addView(rb);
        }
    }

    private void intializenewQuestion(int[] geoSequence) {

        int first = geoSequence[0];
        int correctAnswer = first * 32; // a * 2^(6-1)

        q = new Question();
        attempted = false;
        answeredCorrectly = false;

        resetColors();


        String question = "מצא את האיבר ה-6 בסדרה.";

        firstTv.setText(
                "נתונה סדרה הנדסית:\n" +
                        Arrays.toString(geoSequence) +
                        "\n" + question
        );

        // ✅ set TRUE answer
        radioButtonTrue.setText(String.valueOf(correctAnswer));


        // ❌ wrong answers
        radioButton1.setText(String.valueOf(correctAnswer + 4));
        radioButton2.setText(String.valueOf(correctAnswer - 4));
        radioButton3.setText(String.valueOf(correctAnswer - 2));
        shuffleButtons();
    }



    public static int[] GenerateGeoSequence() {
        int[] arr = new int[4];

        int first = (int)(Math.random() * 10) + 1; // 1–10
        arr[0] = first;

        for (int i = 1; i < arr.length; i++) {
            arr[i] = arr[i - 1] * 2;
        }

        return arr;
    }

}
