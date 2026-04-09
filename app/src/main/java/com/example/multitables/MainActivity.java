package com.example.multitables;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnAddCourse, btnAddStudent, btnViewData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAddCourse = findViewById(R.id.btnAddCourse);
        btnAddStudent = findViewById(R.id.btnAddStudent);
        btnViewData = findViewById(R.id.btnViewData);

        btnAddCourse.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddCourseActivity.class)));

        btnAddStudent.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddStudentActivity.class)));

        btnViewData.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ViewDataActivity.class)));
    }
}