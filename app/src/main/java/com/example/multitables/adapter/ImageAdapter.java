package com.example.multitables.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.multitables.R;
import com.example.multitables.Student;

import java.util.ArrayList;
import java.util.List;

public class ImageAdapter extends RecyclerView.Adapter<ImageAdapter.ImageViewHolder> {

    private List<Student> studentList = new ArrayList<>();

    public void setStudentList(List<Student> studentList) {
        this.studentList = studentList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ImageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_image, parent, false);
        return new ImageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ImageViewHolder holder, int position) {
        Student student = studentList.get(position);

        holder.tvImageName.setText(student.getName());

        if (student.getPhoto() != null) {
            holder.imageStudent.setImageBitmap(student.getPhoto());
        } else {
            holder.imageStudent.setImageResource(android.R.drawable.ic_menu_gallery);
        }
    }

    @Override
    public int getItemCount() {
        return studentList == null ? 0 : studentList.size();
    }

    static class ImageViewHolder extends RecyclerView.ViewHolder {
        ImageView imageStudent;
        TextView tvImageName;

        public ImageViewHolder(@NonNull View itemView) {
            super(itemView);
            imageStudent = itemView.findViewById(R.id.imageStudent);
            tvImageName = itemView.findViewById(R.id.tvImageName);
        }
    }
}