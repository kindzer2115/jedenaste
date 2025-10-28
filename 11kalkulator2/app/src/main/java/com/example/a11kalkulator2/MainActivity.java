package com.example.a11kalkulator2;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    EditText etNumber1, etNumber2;
    Button btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNumber1 = findViewById(R.id.etNumber1);
        etNumber2 = findViewById(R.id.etNumber2);
        btnAdd = findViewById(R.id.btnAdd);

        btnAdd.setOnClickListener(v -> {
            int num1 = Integer.parseInt(etNumber1.getText().toString());
            int num2 = Integer.parseInt(etNumber2.getText().toString());

            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("number1", num1);
            intent.putExtra("number2", num2);
            startActivity(intent);
        });
    }
}
