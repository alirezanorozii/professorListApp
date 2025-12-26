package com.example.professorlistapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class ListActivity extends AppCompatActivity {

    ListView listViewProfessors;
    ArrayList<String> professorList;
    ArrayAdapter<String> arrayAdapter;
    SharedPreferences sharedPreferences;


    public static final String PREFS_NAME = "ProfessorPrefs";
    public static final String PROF_LIST_KEY = "ProfessorList";
    public static final String LAST_CLICKED_KEY = "LastClickedProfessor";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);


        listViewProfessors = findViewById(R.id.listViewProfessors);


        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        loadData();


        String newProfessorName = getIntent().getStringExtra("NEW_PROFESSOR_NAME");


        if (newProfessorName != null && !newProfessorName.isEmpty() && !professorList.contains(newProfessorName)) {
            professorList.add(newProfessorName);

            saveData();
        }

        arrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, professorList);
        listViewProfessors.setAdapter(arrayAdapter);

        listViewProfessors.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String clickedProfessor = professorList.get(position);

                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(LAST_CLICKED_KEY, clickedProfessor);
                editor.apply();


                Toast.makeText(ListActivity.this, "نام '" + clickedProfessor + "' به عنوان آخرین انتخاب ذخیره شد.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void saveData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Set<String> set = new HashSet<>(professorList);
        editor.putStringSet(PROF_LIST_KEY, set);
        editor.apply();
    }

    private void loadData() {
        Set<String> set = sharedPreferences.getStringSet(PROF_LIST_KEY, null);
        if (set != null) {
            professorList = new ArrayList<>(set);
        } else {
            professorList = new ArrayList<>();
        }
    }
}