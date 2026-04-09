package com.example.multitables.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.multitables.R;
import com.example.multitables.model.StudentWithCourse;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private List<StudentWithCourse> studentList = new ArrayList<>();
    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    public void setStudentList(List<StudentWithCourse> studentList) {
        this.studentList = studentList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        StudentWithCourse student = studentList.get(position);

        holder.tvStudentId.setText("ID: " + student.id);
        holder.tvStudentName.setText("Name: " + student.name);
        holder.tvDepartment.setText("Department: " + student.department);
        holder.tvCourseName.setText("Course: " + student.courseName);

        if (student.dateOfBirth != null) {
            holder.tvDateOfBirth.setText("Date of Birth: " + sdf.format(student.dateOfBirth));
        } else {
            holder.tvDateOfBirth.setText("Date of Birth: -");
        }
    }

    @Override
    public int getItemCount() {
        return studentList == null ? 0 : studentList.size();
    }

    static class StudentViewHolder extends RecyclerView.ViewHolder {
        TextView tvStudentId, tvStudentName, tvDepartment, tvCourseName, tvDateOfBirth;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvStudentId = itemView.findViewById(R.id.tvStudentId);
            tvStudentName = itemView.findViewById(R.id.tvStudentName);
            tvDepartment = itemView.findViewById(R.id.tvDepartment);
            tvCourseName = itemView.findViewById(R.id.tvCourseName);
            tvDateOfBirth = itemView.findViewById(R.id.tvDateOfBirth);
        }
    }
}