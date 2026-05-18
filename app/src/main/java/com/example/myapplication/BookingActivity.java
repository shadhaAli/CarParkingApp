package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BookingActivity extends AppCompatActivity {

    EditText days;
    Button calcBtn;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        days = findViewById(R.id.days);
        calcBtn = findViewById(R.id.calcBtn);
        result = findViewById(R.id.result);

        calcBtn.setOnClickListener(v -> {
            String d = days.getText().toString();

            if(d.isEmpty()){
                Toast.makeText(this, "Enter days", Toast.LENGTH_SHORT).show();
            } else {
                int total = Integer.parseInt(d) * 2;
                result.setText("Total: " + total);
            }
        });
    }
}
