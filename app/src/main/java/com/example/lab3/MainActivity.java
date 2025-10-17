package com.example.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button addButton;
    ImageView logo;
    Button checkButton;
    Button browseButton;
    ProgressBar progressBar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        browseButton = findViewById(R.id.button5);
        progressBar = findViewById(R.id.progressBar2);
        progressBar.setVisibility(View.GONE);
        checkButton = findViewById(R.id.button4);
        logo = findViewById(R.id.imageView);
        logo.setImageResource(R.drawable.concept_card_1);
        addButton = findViewById(R.id.button);
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                Intent addNoteAct = new Intent(getApplicationContext(),AddNoteActivity.class);
                startActivity(addNoteAct);
            }
        });
        browseButton.setOnClickListener(v -> {
            progressBar.setVisibility(android.view.View.VISIBLE);
            new Thread(() -> {
                try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
                runOnUiThread(() -> {
                    progressBar.setVisibility(android.view.View.GONE);
                    startActivity(new Intent(getApplicationContext(), BrowseNote.class));
                });
            }).start();
        });
    }

//    public static String main(String[] args) {
//
//        TextNote textNote1 = new TextNote();
//        textNote1.title = "My name";
//        textNote1.setTextContent("OOP");
//        textNote1.createdDate = "31/7/2568";
//
//        User User1 = new User();
//
//        User1.name = "Thawarit";
//        User1.age = 19;
//        User1.gender = "Male";
//
//    }
}