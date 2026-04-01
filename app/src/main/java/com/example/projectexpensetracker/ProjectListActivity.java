package com.example.projectexpensetracker;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ProjectListActivity extends AppCompatActivity {

    DatabaseHelper dbHelper;
    ListView lvProjects;
    ArrayList<String> projectList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_project_list);

        dbHelper = new DatabaseHelper(this);
        lvProjects = findViewById(R.id.lvProjects);
        projectList = new ArrayList<>();

        displayProjects();
    }

    private void displayProjects() {
        Cursor cursor = dbHelper.getAllProjects();
        if (cursor.getCount() == 0) {
            projectList.add("No projects found.");
        } else {
            while (cursor.moveToNext()) {
                // Get Name (Column 1) and ID (Column 0)
                String info = "ID: " + cursor.getString(0) + "\nName: " + cursor.getString(1);
                projectList.add(info);
            }
        }

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, projectList);
        lvProjects.setAdapter(adapter);
    }
}