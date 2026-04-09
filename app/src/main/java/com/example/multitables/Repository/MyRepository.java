package com.example.multitables.Repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.multitables.Course;
import com.example.multitables.Dao.CourseDao;
import com.example.multitables.Dao.StudentDao;
import com.example.multitables.MyDatabase;
import com.example.multitables.Student;
import com.example.multitables.model.StudentWithCourse;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MyRepository {

    private final CourseDao courseDao;
    private final StudentDao studentDao;

    private final LiveData<List<Course>> allCourses;
    private final LiveData<List<Student>> allStudents;
    private final LiveData<List<StudentWithCourse>> studentsWithCourse;

    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    public MyRepository(Application application) {
        MyDatabase database = MyDatabase.getInstance(application);

        courseDao = database.courseDao();
        studentDao = database.studentDao();

        allCourses = courseDao.getAllCourses();
        allStudents = studentDao.getAllStudents();
        studentsWithCourse = studentDao.getStudentsWithCourse();
    }

    public void insertCourse(Course course) {
        executorService.execute(() -> courseDao.insertCourse(course));
    }

    public void insertStudent(Student student) {
        executorService.execute(() -> studentDao.insertStudent(student));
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