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
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class mathSequenceFirstLevelEasy extends AppCompatActivity {

    Button buttonShow, buttonNextQues, stopButton;
    Intent receive;
    ArrayList<Question> questions = new ArrayList<>();
    int a = 0;

    boolean answeredCorrectly = false, attempted = false;
    UserInput userInput;

    RadioButton radioButton1, radioButton2, radioButton3, radioButtonTrue;
    TextView firstTv;
    Question q;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mathsequence_easy_first_level);

        initComponents();
        q = new Question();

        // =====================
        // RADIO BUTTON CLICK LISTENERS
        // =====================
        radioButtonTrue.setOnClickListener(v -> {
            radioButtonTrue.setTextColor(Color.GREEN);
            radioButton1.setTextColor(Color.BLACK);
            radioButton2.setTextColor(Color.BLACK);
            radioButton3.setTextColor(Color.BLACK);

            if (!answeredCorrectly && !attempted) {
                a++;
                answeredCorrectly = true;
                q.setText(firstTv.getText().toString());
                q.setYourAnswer(radioButtonTrue.getText().toString());
                q.setRightAnswer(radioButtonTrue.getText().toString());
                q.setRight(true);
                attempted = true;
            }
        });

        radioButton1.setOnClickListener(v -> {
            radioButton1.setTextColor(Color.RED);
            radioButton2.setTextColor(Color.BLACK);
            radioButton3.setTextColor(Color.BLACK);
            radioButtonTrue.setTextColor(Color.BLACK);

            if (!answeredCorrectly && !attempted) {
                q.setText(firstTv.getText().toString());
                q.setYourAnswer(radioButton1.getText().toString());
                q.setRightAnswer(radioButtonTrue.getText().toString());
                q.setRight(false);
                attempted = true;
            }
        });

        radioButton2.setOnClickListener(v -> {
            radioButton2.setTextColor(Color.RED);
            radioButton1.setTextColor(Color.BLACK);
            radioButton3.setTextColor(Color.BLACK);
            radioButtonTrue.setTextColor(Color.BLACK);

            if (!answeredCorrectly && !attempted) {
                q.setText(firstTv.getText().toString());
                q.setYourAnswer(radioButton2.getText().toString());
                q.setRightAnswer(radioButtonTrue.getText().toString());
                q.setRight(false);
                attempted = true;
            }
        });

        radioButton3.setOnClickListener(v -> {
            radioButton3.setTextColor(Color.RED);
            radioButton1.setTextColor(Color.BLACK);
            radioButton2.setTextColor(Color.BLACK);
            radioButtonTrue.setTextColor(Color.BLACK);

            if (!answeredCorrectly && !attempted) {
                q.setText(firstTv.getText().toString());
                q.setYourAnswer(radioButton3.getText().toString());
                q.setRightAnswer(radioButtonTrue.getText().toString());
                q.setRight(false);
                attempted = true;
            }
        });

        // =====================
        // SHOW ANSWER BUTTON
        // =====================
        buttonShow.setOnClickListener(v -> radioButtonTrue.setTextColor(Color.GREEN));

        // =====================
        // NEXT QUESTION BUTTON
        // =====================
        buttonNextQues.setOnClickListener(v -> {
            if (q != null && attempted) {
                questions.add(q);
            }

            int[] sequence = getRandomArithmeticSequence();
            initializeNewQuestion(sequence);
        });

        // =====================
        // INITIAL QUESTION
        // =====================
        int[] sequence = getRandomArithmeticSequence();
        initializeNewQuestion(sequence);
        stopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getApplicationContext(), Stats99.class);
                intent.putExtra("array" ,questions);
                intent.putExtra("a", a);
                intent.putExtra("user", userInput);
                startActivity(intent);
            }
        });
    }

    // =====================
    // INIT COMPONENTS
    // =====================


    // =====================
    // RANDOM ARITHMETIC SEQUENCE
    // =====================
    // =====================
// GENERATE RANDOM ARITHMETIC SEQUENCE
// =====================
    private int[] getRandomArithmeticSequence() {
        Random rand = new Random();
        int[] seq = new int[12]; // at least 12 elements
        int first = 1 + rand.nextInt(10); // 1-10
        int diff = 1 + rand.nextInt(5);   // difference 1-5
        seq[0] = first;
        for (int i = 1; i < seq.length; i++) {
            seq[i] = seq[i - 1] + diff;
        }
        return seq;
    }

    // =====================
// INITIALIZE NEW QUESTION
// =====================
    private void initializeNewQuestion(int[] sequence) {

        q = new Question();
        attempted = false;
        answeredCorrectly = false;
        resetColors();

        // Random number of elements to sum (between 3 and 12, but max sequence length)
        Random rand = new Random();
        int sumCount = 3 + rand.nextInt(sequence.length - 2); // 3 to length

        // Compute the sum
        int sum = 0;
        for (int i = 0; i < sumCount; i++) {
            sum += sequence[i];
        }

        // Show only the first 3 elements
        firstTv.setText(
                "נתונה סדרה חשבונית:\n" +
                        Arrays.toString(Arrays.copyOfRange(sequence, 0, 3)) +
                        "\nחשב את סכום " + sumCount + " האיברים הראשונים."
        );

        // Set correct answer
        radioButtonTrue.setText(String.valueOf(sum));

        // Set wrong answers
        radioButton1.setText(String.valueOf(sum + rand.nextInt(5) + 1));
        radioButton2.setText(String.valueOf(sum - (rand.nextInt(5) + 1)));
        radioButton3.setText(String.valueOf(sum + rand.nextInt(3) + 2));

        shuffleButtons();
    }




    // =====================
    // SHUFFLE RADIO BUTTONS
    // =====================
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
    private void initComponents() {
        buttonShow = findViewById(R.id.buttonShow);
        buttonNextQues = findViewById(R.id.buttonNextQues);
        radioButton1 = findViewById(R.id.Radiobutton1);
        radioButton2 = findViewById(R.id.Radiobutton2);
        radioButton3 = findViewById(R.id.Radiobutton3);
        radioButtonTrue = findViewById(R.id.RadiobuttonTrue);
        firstTv = findViewById(R.id.FirstTV);
        stopButton=findViewById(R.id.StopButton);
        receive = getIntent();
        a = receive.getIntExtra("a", 0);
        userInput = (UserInput) receive.getSerializableExtra("user");
    }
}
