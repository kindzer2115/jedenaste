package com.example.a11kalkulator2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class ResultActivity extends AppCompatActivity {

    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvResult = findViewById(R.id.tvResult);


        int num1 = getIntent().getIntExtra("number1", 0);
        int num2 = getIntent().getIntExtra("number2", 0);
        int sum = num1 + num2;

        tvResult.setText("Wynik dodawania: " + sum);
    }
}
