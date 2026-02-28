package com.yousef.math;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.File;
import java.util.ArrayList;

public class Stats99 extends AppCompatActivity {
TextView numOfques, name;
Button button;
int a;
Intent reiceve;
UserInput userInput;
ListView listView;
ArrayList<Question> arrayList=new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stats99);
        initComponents();
        if (userInput != null) {
            name.setText(userInput.getName()+"," + " choosen subject: " + userInput.getSubject() +
                    "  difficulty : " + userInput.getDiffuclty());
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            String[] displayArray = new String[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++){
                Question q = arrayList.get(i);
                displayArray[i] = "Q: " + q.getText() + "\n" +
                        "Your answer: " + q.getYourAnswer() + "\n" +
                        "Correct Answer: " + q.getRightAnswer()+"\n\n";}
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, displayArray);
            listView.setAdapter(adapter);

            }

        button=findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetApp(); // clears and closes cache in background(improves performance).
                Intent intent=new Intent(getApplicationContext(), inTake.class);
                startActivity(intent);
            }
        });

    }

    private void initComponents() {
        numOfques=findViewById(R.id.numOfques);
        reiceve=getIntent();
        a=reiceve.getIntExtra("a",0);
        userInput= (UserInput) reiceve.getSerializableExtra("user");
        numOfques.setText(String.valueOf(a));
        name =findViewById(R.id.Name);
        arrayList=(ArrayList<Question>) reiceve.getSerializableExtra("array");
        listView=findViewById(R.id.Listview);
    }
















    private void resetApp() {
        new Thread(() -> deleteDir(getCacheDir())).start();
        new Thread(() -> deleteDir(getFilesDir())).start();
        getSharedPreferences("your_prefs_name", MODE_PRIVATE)
                .edit()
                .clear()
                .apply();

        // Go back to main screen and clear activity stack
        Intent intent = new Intent(this, inTake.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }

    // Recursive method to delete directories and files
    private boolean deleteDir(File dir) {
        if (dir != null && dir.isDirectory()) {
            File[] children = dir.listFiles();
            if (children != null) {
                for (File child : children) {
                    boolean success = deleteDir(child);
                    if (!success) return false;
                }
            }
            return dir.delete();
        } else if (dir != null && dir.isFile()) {
            return dir.delete();
        } else {
            return false;
        }
    }
}