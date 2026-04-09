package com.example.multitables;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.multitables.Dao.CourseDao;
import com.example.multitables.Dao.StudentDao;

@Database(entities = {Course.class, Student.class}, version = 2, exportSchema = false)
@TypeConverters(Converter.class)
public abstract class MyDatabase extends RoomDatabase {

    public abstract CourseDao courseDao();
    public abstract StudentDao studentDao();

    private static volatile MyDatabase instance;

    public static MyDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (MyDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    MyDatabase.class,
                                    "multi_tables_database"
                            )
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return instance;
    }
}