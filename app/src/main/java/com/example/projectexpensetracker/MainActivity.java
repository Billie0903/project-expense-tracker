package com.example.projectexpensetracker;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    // 1. Declare all UI elements
    private EditText etProjectId, etProjectName, etDescription, etManager, etBudget, etSpecialReq, etClient;
    private TextView tvStartDate, tvEndDate;
    private Spinner spinStatus;
    private Button btnSubmit, btnPickStartDate, btnPickEndDate, btnViewList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Initialize all views (Ensure these IDs match your activity_main.xml)
        etProjectId = findViewById(R.id.etProjectId);
        etProjectName = findViewById(R.id.etProjectName);
        etDescription = findViewById(R.id.etDescription);
        etManager = findViewById(R.id.etManager);
        etBudget = findViewById(R.id.etBudget);
        etSpecialReq = findViewById(R.id.etSpecialReq);
        etClient = findViewById(R.id.etClient);
        tvStartDate = findViewById(R.id.tvStartDate);
        tvEndDate = findViewById(R.id.tvEndDate);
        spinStatus = findViewById(R.id.spinStatus);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnPickStartDate = findViewById(R.id.btnPickStartDate);
        btnPickEndDate = findViewById(R.id.btnPickEndDate);
        btnViewList = findViewById(R.id.btnViewList); // Make sure this ID exists in XML!

        // 3. Setup Spinner (Project Status)
        String[] statuses = {"Active", "Completed", "On Hold"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, statuses);
        spinStatus.setAdapter(adapter);

        // 4. Setup Date Pickers
        btnPickStartDate.setOnClickListener(v -> showDatePicker(tvStartDate));
        btnPickEndDate.setOnClickListener(v -> showDatePicker(tvEndDate));

        // 5. Submit Button Logic (Sends data to ConfirmationActivity)
        btnSubmit.setOnClickListener(v -> {
            if (validateInputs()) {
                Intent i = new Intent(this, ConfirmationActivity.class);
                i.putExtra("ID", etProjectId.getText().toString().trim());
                i.putExtra("NAME", etProjectName.getText().toString().trim());
                i.putExtra("DESCRIPTION", etDescription.getText().toString().trim());
                i.putExtra("START_DATE", tvStartDate.getText().toString());
                i.putExtra("END_DATE", tvEndDate.getText().toString());
                i.putExtra("MANAGER", etManager.getText().toString().trim());
                i.putExtra("STATUS", spinStatus.getSelectedItem().toString());
                i.putExtra("BUDGET", etBudget.getText().toString().trim());
                i.putExtra("SPECIAL", etSpecialReq.getText().toString().trim());
                i.putExtra("CLIENT", etClient.getText().toString().trim());
                startActivity(i);
            }
        });

        // 6. View List Button Logic (Opens ProjectListActivity)
        btnViewList.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProjectListActivity.class);
            startActivity(intent);
        });
    }

    private void showDatePicker(TextView targetView) {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, day) ->
                targetView.setText(day + "/" + (month + 1) + "/" + year),
                c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)
        ).show();
    }

    private boolean validateInputs() {
        boolean valid = true;

        if (etProjectId.getText().toString().trim().isEmpty()) {
            etProjectId.setError("Project ID is required");
            valid = false;
        }
        if (etProjectName.getText().toString().trim().isEmpty()) {
            etProjectName.setError("Project Name is required");
            valid = false;
        }
        if (tvStartDate.getText().toString().equals("Select Start Date") ||
                tvStartDate.getText().toString().isEmpty()) {
            Toast.makeText(this, "Please select a Start Date", Toast.LENGTH_SHORT).show();
            valid = false;
        }

        String budgetStr = etBudget.getText().toString().trim();
        if (budgetStr.isEmpty()) {
            etBudget.setError("Budget is required");
            valid = false;
        } else {
            try {
                double b = Double.parseDouble(budgetStr);
                if (b < 0) {
                    etBudget.setError("Budget must be a positive number");
                    valid = false;
                }
            } catch (NumberFormatException e) {
                etBudget.setError("Invalid number format");
                valid = false;
            }
        }

        return valid;
    }
}