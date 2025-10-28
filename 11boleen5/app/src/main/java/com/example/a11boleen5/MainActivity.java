package com.example.a11boleen5;


import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;

public class MainActivity extends AppCompatActivity {

    private Switch switchPremium;
    private Button buttonZapisz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        switchPremium = findViewById(R.id.switchPremium);
        buttonZapisz = findViewById(R.id.buttonZapisz);

        buttonZapisz.setOnClickListener(v -> {
            boolean isPremiumEnabled = switchPremium.isChecked();

            
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("premium_status", isPremiumEnabled);

            startActivity(intent);
        });
    }
}
