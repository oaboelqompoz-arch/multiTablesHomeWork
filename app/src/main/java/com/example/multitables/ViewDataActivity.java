package com.example.multitables;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.multitables.adapter.CourseAdapter;
import com.example.multitables.adapter.ImageAdapter;
import com.example.multitables.adapter.StudentAdapter;

public class ViewDataActivity extends AppCompatActivity {

    private RecyclerView rvCourses, rvStudents, rvImages;
    private CourseAdapter courseAdapter;
    private StudentAdapter studentAdapter;
    private ImageAdapter imageAdapter;
    private MyViewModel myViewModel;
    private Button btnBackHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_data);

        myViewModel = new ViewModelProvider(this).get(MyViewModel.class);

        rvCourses = findViewById(R.id.rvCourses);
        rvStudents = findViewById(R.id.rvStudents);
        rvImages = findViewById(R.id.rvImages);
        btnBackHome = findViewById(R.id.btnBackHome);

        courseAdapter = new CourseAdapter();
        studentAdapter = new StudentAdapter();
        imageAdapter = new ImageAdapter();

        rvCourses.setLayoutManager(new LinearLayoutManager(this));
        rvStudents.setLayoutManager(new LinearLayoutManager(this));
        rvImages.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        rvCourses.setNestedScrollingEnabled(false);
        rvStudents.setNestedScrollingEnabled(false);
        rvImages.setNestedScrollingEnabled(false);

        rvCourses.setAdapter(courseAdapter);
        rvStudents.setAdapter(studentAdapter);
        rvImages.setAdapter(imageAdapter);

        myViewModel.getAllCourses().observe(this, courses -> courseAdapter.setCourseList(courses));
        myViewModel.getStudentsWithCourse().observe(this, students -> studentAdapter.setStudentList(students));
        myViewModel.getAllStudents().observe(this, students -> imageAdapter.setStudentList(students));

        btnBackHome.setOnClickListener(v -> goToHome());
    }

    private void goToHome() {
        Intent intent = new Intent(ViewDataActivity.this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}