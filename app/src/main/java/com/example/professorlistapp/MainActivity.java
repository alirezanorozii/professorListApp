package com.example.professorlistapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editTextProfessorName;
    Button buttonCreate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        editTextProfessorName = findViewById(R.id.editTextProfessorName);
        buttonCreate = findViewById(R.id.buttonCreate);


        buttonCreate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String professorName = editTextProfessorName.getText().toString().trim();


                if (!professorName.isEmpty()) {

                    Intent intent = new Intent(MainActivity.this, ListActivity.class);


                    intent.putExtra("NEW_PROFESSOR_NAME", professorName);


                    startActivity(intent);
                } else {

                    editTextProfessorName.setError("لطفا نام استاد را وارد کنید");
                }
            }
        });
    }
}