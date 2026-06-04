package com.example.lab04;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lab04.dictionary.DictActivity;
import com.example.lab04.health.HealthActivity;
import com.example.lab04.tvapp.TvMainActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Nút chuyển sang TvMainActivity
        Button btnTvApp = findViewById(R.id.tvapp);
        btnTvApp.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TvMainActivity.class);
            startActivity(intent);
        });

        // Nút chuyển sang HealthActivity
        Button btnHealth = findViewById(R.id.health);
        btnHealth.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HealthActivity.class);
            startActivity(intent);
        });

        // Nút chuyển sang DictActivity
        Button btnDictionary = findViewById(R.id.btnDictionary);
        btnDictionary.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DictActivity.class);
            startActivity(intent);
        });
    }
}