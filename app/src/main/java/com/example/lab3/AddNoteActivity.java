package com.example.lab3;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Date;

public class AddNoteActivity extends AppCompatActivity {

    Button BackButton;
    Button addButton;
    EditText title,content;
    TextView display;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        addButton = findViewById(R.id.button3);
        title = findViewById(R.id.editTextText);
        content = findViewById(R.id.editTextText2);
        display = findViewById(R.id.textView);
        BackButton = findViewById(R.id.button2);
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String strOfTitle = title.getText().toString();
                String strOfContent = content.getText().toString();
                String strOfDate = new Date().toString();

                TextNote note1 = new TextNote();
                note1.setTitle(strOfTitle);
                //note1.title = strOfTitle;

                note1.setTextContent(strOfContent);

                note1.createdDate = strOfDate;

                display.setText(note1.getSummary());
            }
            NoteEntity entity = NoteMapper.toEntity();

            Context context = View.getContext();
        });
        BackButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                System.out.println("Click!!!!");
                Intent addNoteAct = new Intent(getApplicationContext(),MainActivity.class);
                startActivity(addNoteAct);
            }
        });
    }
}