package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText etLabel;
    private TextView tvGeneratedPassword;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        etLabel = findViewById(R.id.etLabel);
        tvGeneratedPassword = findViewById(R.id.tvGeneratedPassword);
        Button btnGenerate = findViewById(R.id.btnGenerate);
        Button btnGoToHistory = findViewById(R.id.btnGoToHistory);

        btnGenerate.setOnClickListener(v -> {
            String label = etLabel.getText().toString().trim();
            if (label.isEmpty()) {
                Toast.makeText(this, "Lütfen bir etiket girin", Toast.LENGTH_SHORT).show();
                return;
            }

            String passwordValue = generateRandomPassword(12);
            tvGeneratedPassword.setText(passwordValue);

            Password newPassword = new Password(passwordValue, label);
            dbHelper.addPassword(newPassword);
            Toast.makeText(this, "Şifre kaydedildi", Toast.LENGTH_SHORT).show();
        });

        btnGoToHistory.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HistoryActivity.class);
            startActivity(intent);
        });
    }

    private String generateRandomPassword(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
}
