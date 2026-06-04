package com.example.lab04.tvapp;

import android.app.Activity;
import android.os.Bundle;

import com.example.lab04.R;

public class DetailsActivity extends Activity {
    public static final String MOVIE = "Movie";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);
    }
}
