package com.example.a11dane4;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        textViewResult = findViewById(R.id.textViewResult);

    
        String name = getIntent().getStringExtra("name");
        int age = getIntent().getIntExtra("age", 0);

      
        textViewResult.setText("Imię: " + name + ", Wiek: " + age);
    }
}
