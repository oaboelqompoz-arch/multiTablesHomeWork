package com.example.multitables;

import android.Manifest;
import android.app.DatePickerDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.content.pm.PackageManager;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AddStudentActivity extends AppCompatActivity {

    private EditText etStudentName, etDepartment;
    private Spinner spinnerCourses;
    private TextView tvSelectedDate;
    private ImageView imagePreview;
    private Button btnPickDate, btnTakePhoto, btnSaveStudent, btnBackHome;

    private MyViewModel myViewModel;

    private Date selectedDate;
    private Bitmap selectedBitmap;

    private final List<Course> courseList = new ArrayList<>();
    private ArrayAdapter<Course> spinnerAdapter;

    private final ActivityResultLauncher<Intent> cameraLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            Bundle bundle = result.getData().getExtras();
                            if (bundle != null) {
                                selectedBitmap = (Bitmap) bundle.get("data");
                                if (selectedBitmap != null) {
                                    imagePreview.setImageBitmap(selectedBitmap);
                                }
                            }
                        }
                    });

    private final ActivityResultLauncher<String> cameraPermissionLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.RequestPermission(),
                    isGranted -> {
                        if (isGranted) {
                            openCamera();
                        } else {
                            Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show();
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        myViewModel = new ViewModelProvider(this).get(MyViewModel.class);

        etStudentName = findViewById(R.id.etStudentName);
        etDepartment = findViewById(R.id.etDepartment);
        spinnerCourses = findViewById(R.id.spinnerCourses);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);
        imagePreview = findViewById(R.id.imagePreview);
        btnPickDate = findViewById(R.id.btnPickDate);
        btnTakePhoto = findViewById(R.id.btnTakePhoto);
        btnSaveStudent = findViewById(R.id.btnSaveStudent);
        btnBackHome = findViewById(R.id.btnBackHome);

        imagePreview.setImageResource(android.R.drawable.ic_menu_gallery);

        spinnerAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                courseList
        );
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCourses.setAdapter(spinnerAdapter);

        myViewModel.getAllCourses().observe(this, courses -> {
            courseList.clear();
            if (courses != null) {
                courseList.addAll(courses);
            }
            spinnerAdapter.notifyDataSetChanged();
        });

        btnPickDate.setOnClickListener(v -> showDatePicker());
        btnTakePhoto.setOnClickListener(v -> checkCameraPermissionAndOpen());
        btnSaveStudent.setOnClickListener(v -> saveStudent());
        btnBackHome.setOnClickListener(v -> goToHome());
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    Calendar selectedCalendar = Calendar.getInstance();
                    selectedCalendar.set(year, month, dayOfMonth);
                    selectedDate = selectedCalendar.getTime();

                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                    tvSelectedDate.setText(sdf.format(selectedDate));
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        dialog.show();
    }

    private void checkCameraPermissionAndOpen() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            openCamera();
        } else {
            cameraPermissionLauncher.launch(Manifest.permission.CAMERA);
        }
    }

    private void openCamera() {
        try {
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);

            if (intent.resolveActivity(getPackageManager()) != null) {
                cameraLauncher.launch(intent);
            } else {
                Toast.makeText(this, "No camera app found on this device", Toast.LENGTH_SHORT).show();
            }
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "Camera is not available", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Failed to open camera", Toast.LENGTH_SHORT).show();
        }
    }

    private void saveStudent() {
        String studentName = etStudentName.getText().toString().trim();
        String department = etDepartment.getText().toString().trim();

        if (studentName.isEmpty()) {
            etStudentName.setError("Enter student name");
            return;
        }

        if (department.isEmpty()) {
            etDepartment.setError("Enter department");
            return;
        }

        if (courseList.isEmpty()) {
            Toast.makeText(this, "Please add a course first", Toast.LENGTH_SHORT).show();
            return;
        }

        Course selectedCourse = (Course) spinnerCourses.getSelectedItem();
        if (selectedCourse == null) {
            Toast.makeText(this, "Please select a course", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedDate == null) {
            Toast.makeText(this, "Please choose date of birth", Toast.LENGTH_SHORT).show();
            return;
        }

        Bitmap bitmapToSave = selectedBitmap;
        if (bitmapToSave == null) {
            bitmapToSave = getDefaultBitmap();
        }

        Student student = new Student(
                studentName,
                department,
                bitmapToSave,
                selectedDate,
                selectedCourse.getCourseId()
        );

        myViewModel.insertStudent(student);

        Toast.makeText(this, "Student added successfully", Toast.LENGTH_SHORT).show();

        resetFields();
    }

    private Bitmap getDefaultBitmap() {
        return BitmapFactory.decodeResource(getResources(), android.R.drawable.ic_menu_gallery);
    }

    private void resetFields() {
        etStudentName.setText("");
        etDepartment.setText("");
        tvSelectedDate.setText("No date selected");
        imagePreview.setImageResource(android.R.drawable.ic_menu_gallery);
        selectedDate = null;
        selectedBitmap = null;
        etStudentName.requestFocus();
    }

    private void goToHome() {
        Intent intent = new Intent(AddStudentActivity.this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}