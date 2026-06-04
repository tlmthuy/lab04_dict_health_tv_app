package com.example.lab04.health;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.Button;
import android.widget.Chronometer;
import androidx.appcompat.app.AppCompatActivity;
import com.example.lab04.R;

public class HealthActivity extends AppCompatActivity {

    private Chronometer chronometer;
    private Button btnStartEnd, btnPause;
    private boolean isRunning = false;
    private long pauseOffset = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Ẩn thanh tiêu đề cho giống đồng hồ
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        setContentView(R.layout.activity_health);

        chronometer = findViewById(R.id.chronometer);
        btnStartEnd = findViewById(R.id.btnStartEnd);
        btnPause = findViewById(R.id.btnPause);

        // Nút Bắt đầu / Kết thúc
        btnStartEnd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isRunning) {
                    // Start timer
                    chronometer.setBase(SystemClock.elapsedRealtime() - pauseOffset);
                    chronometer.start();
                    isRunning = true;
                    btnStartEnd.setText("END");
                } else {
                    // End timer (Reset về 0)
                    chronometer.stop();
                    chronometer.setBase(SystemClock.elapsedRealtime());
                    pauseOffset = 0;
                    isRunning = false;
                    btnStartEnd.setText("START");
                }
            }
        });

        // Nút Tạm dừng
        btnPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isRunning) {
                    chronometer.stop();
                    pauseOffset = SystemClock.elapsedRealtime() - chronometer.getBase();
                    isRunning = false;
                    btnStartEnd.setText("START");
                }
            }
        });
    }
}
