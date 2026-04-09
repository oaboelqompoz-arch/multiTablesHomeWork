package com.example.multitables;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class AddCourseActivity extends AppCompatActivity {

    private EditText etCourseName, etNoOfStudents;
    private Button btnSaveCourse, btnBackHome;
    private MyViewModel myViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_course);

        myViewModel = new ViewModelProvider(this).get(MyViewModel.class);

        etCourseName = findViewById(R.id.etCourseName);
        etNoOfStudents = findViewById(R.id.etNoOfStudents);
        btnSaveCourse = findViewById(R.id.btnSaveCourse);
        btnBackHome = findViewById(R.id.btnBackHome);

        btnSaveCourse.setOnClickListener(v -> saveCourse());

        btnBackHome.setOnClickListener(v -> goToHome());
    }

    private void saveCourse() {
        String courseName = etCourseName.getText().toString().trim();
        String noOfStudentsStr = etNoOfStudents.getText().toString().trim();

        if (courseName.isEmpty()) {
            etCourseName.setError("Enter course name");
            return;
        }

        if (noOfStudentsStr.isEmpty()) {
            etNoOfStudents.setError("Enter number of students");
            return;
        }

        int noOfStudents = Integer.parseInt(noOfStudentsStr);

        Course course = new Course(courseName, noOfStudents);
        myViewModel.insertCourse(course);

        Toast.makeText(this, "Course added successfully", Toast.LENGTH_SHORT).show();

        goToHome();
    }

    private void goToHome() {
        Intent intent = new Intent(AddCourseActivity.this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}