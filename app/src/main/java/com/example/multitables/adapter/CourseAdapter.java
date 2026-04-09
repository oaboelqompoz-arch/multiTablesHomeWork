package com.example.multitables.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.multitables.Course;
import com.example.multitables.R;

import java.util.ArrayList;
import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private List<Course> courseList = new ArrayList<>();

    public void setCourseList(List<Course> courseList) {
        this.courseList = courseList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courseList.get(position);
        holder.tvCourseId.setText("ID: " + course.getCourseId());
        holder.tvCourseName.setText("Course Name: " + course.getCourseName());
        holder.tvNoOfStudents.setText("No. of Students: " + course.getNoOfStudents());
    }

    @Override
    public int getItemCount() {
        return courseList == null ? 0 : courseList.size();
    }

    static class CourseViewHolder extends RecyclerView.ViewHolder {
        TextView tvCourseId, tvCourseName, tvNoOfStudents;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCourseId = itemView.findViewById(R.id.tvCourseId);
            tvCourseName = itemView.findViewById(R.id.tvCourseName);
            tvNoOfStudents = itemView.findViewById(R.id.tvNoOfStudents);
        }
    }
}