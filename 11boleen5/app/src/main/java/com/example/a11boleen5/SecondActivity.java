package com.example.a11boleen5;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    private TextView textViewStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        textViewStatus = findViewById(R.id.textViewStatus);


        boolean isPremiumEnabled = getIntent().getBooleanExtra("premium_status", false);

        if (isPremiumEnabled) {
            textViewStatus.setText("Ustawienia premium: Włączone");
        } else {
            textViewStatus.setText("Ustawienia premium: Wyłączone");
        }
    }
}
