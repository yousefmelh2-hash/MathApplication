package com.yousef.math;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class intro extends AppCompatActivity {
Button button;
ImageView goldenratio;
int a=0;
Intent intent;
    CountDownTimer countDownTimer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro);
        initComponents();
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(intent);
                countDownTimer.cancel();
            }
        });
        countDownTimer=new CountDownTimer(10000, 1000) {
            @Override
            public void onFinish() {
        startActivity(intent);
            }

            @Override
            public void onTick(long millisUntilFinished) {
            a++;
                if (a == 3) {
                    goldenratio.animate().rotationBy(360f).setDuration(2000).start();
                }
                if (a == 7) {
                    goldenratio.animate().rotationBy(360f).setDuration(2000).start();
                }


            }
        }.start();

    }
    private void initComponents(){
        button=findViewById(R.id.proceedButton);
        goldenratio=findViewById(R.id.goldenratiopic);
        intent=new Intent(getApplicationContext(), inTake.class);
    }
}