package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    Spinner spinner;
    Button bookBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        spinner = findViewById(R.id.slotSpinner);
        bookBtn = findViewById(R.id.bookBtn);

        String[] slots = {"Slot A", "Slot B", "Slot C"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, slots);

        spinner.setAdapter(adapter);

        bookBtn.setOnClickListener(v -> {
            startActivity(new Intent(this, BookingActivity.class));
        });
    }
}
