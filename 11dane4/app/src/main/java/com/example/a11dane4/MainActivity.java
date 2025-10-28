package com.example.a11dane4;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText editTextName, editTextAge;
    Button buttonSend;
    TextView textError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextName = findViewById(R.id.editTextName);
        editTextAge = findViewById(R.id.editTextAge);
        buttonSend = findViewById(R.id.buttonSend);
        textError = findViewById(R.id.textError);

        buttonSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = editTextName.getText().toString();
                String ageText = editTextAge.getText().toString();

                if (!name.isEmpty() && !ageText.isEmpty()) {
                    int age = Integer.parseInt(ageText);

                    Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                    intent.putExtra("name", name);
                    intent.putExtra("age", age);
                    startActivity(intent);
                } else {
                    textError.setText("Podaj imię i wiek!");
                }
            }
        });
    }
}


