package com.example.multitables;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.multitables.Repository.MyRepository;
import com.example.multitables.model.StudentWithCourse;

import java.util.List;

public class MyViewModel extends AndroidViewModel {

    private final MyRepository repository;
    private final LiveData<List<Course>> allCourses;
    private final LiveData<List<Student>> allStudents;
    private final LiveData<List<StudentWithCourse>> studentsWithCourse;

    public MyViewModel(@NonNull Application application) {
        super(application);
        repository = new MyRepository(application);
        allCourses = repository.getAllCourses();
        allStudents = repository.getAllStudents();
        studentsWithCourse = repository.getStudentsWithCourse();
    }

    public void insertCourse(Course course) {
        repository.insertCourse(course);
    }

    public void insertStudent(Student student) {
        repository.insertStudent(student);
    }

    public LiveData<List<Course>> getAllCourses() {
        return allCourses;
    }

    public LiveData<List<Student>> getAllStudents() {
        return allStudents;
    }

    public LiveData<List<StudentWithCourse>> getStudentsWithCourse() {
        return studentsWithCourse;
    }
}