package com.example.projectexpensetracker;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    // Declare the Database Helper
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        // Initialize DatabaseHelper
        dbHelper = new DatabaseHelper(this);

        // Link the UI elements from activity_confirmation.xml
        // (Make sure your XML has a TextView with ID 'tvSummary')
        TextView tvSummary = findViewById(R.id.tvSummary);
        Button btnConfirm = findViewById(R.id.btnConfirm);
        Button btnEdit = findViewById(R.id.btnEdit);

        // 1. Get ALL the data from the Intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String summary = "Project ID: " + extras.getString("ID") + "\n" +
                    "Name: " + extras.getString("NAME") + "\n" +
                    "Description: " + extras.getString("DESCRIPTION") + "\n" +
                    "Start Date: " + extras.getString("START_DATE") + "\n" +
                    "End Date: " + extras.getString("END_DATE") + "\n" +
                    "Manager: " + extras.getString("MANAGER") + "\n" +
                    "Status: " + extras.getString("STATUS") + "\n" +
                    "Budget: £" + extras.getString("BUDGET") + "\n" +
                    "Special Req: " + extras.getString("SPECIAL") + "\n" +
                    "Client: " + extras.getString("CLIENT");

            tvSummary.setText(summary);
        }

        // 2. 'Edit' button: Close this activity and go back to the form
        btnEdit.setOnClickListener(v -> finish());

        // 3. 'Confirm' button: Save everything to the SQLite Database
        btnConfirm.setOnClickListener(v -> {
            if (extras != null) {
                long result = dbHelper.addProject(
                        extras.getString("ID"),
                        extras.getString("NAME"),
                        extras.getString("DESCRIPTION"),
                        extras.getString("START_DATE"),
                        extras.getString("END_DATE"),
                        extras.getString("MANAGER"),
                        extras.getString("STATUS"),
                        extras.getString("BUDGET")
                );

                if (result != -1) {
                    Toast.makeText(this, "Project Saved Successfully!", Toast.LENGTH_SHORT).show();
                    finish(); // Go back to the main screen
                } else {
                    Toast.makeText(this, "Error: Project ID already exists!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}