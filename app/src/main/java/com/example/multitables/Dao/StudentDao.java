package com.example.multitables.Dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.multitables.Student;
import com.example.multitables.model.StudentWithCourse;

import java.util.List;

@Dao
public interface StudentDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertStudent(Student student);

    @Query("SELECT * FROM Student ORDER BY id DESC")
    LiveData<List<Student>> getAllStudents();

    @Query("SELECT " +
            "Student.id AS id, " +
            "Student.name AS name, " +
            "Student.department AS department, " +
            "Student.photo AS photo, " +
            "Student.dateOfBirth AS dateOfBirth, " +
            "Course.courseName AS courseName " +
            "FROM Student " +
            "INNER JOIN Course ON Student.courseId = Course.courseId " +
            "ORDER BY Student.id DESC")
    LiveData<List<StudentWithCourse>> getStudentsWithCourse();
}