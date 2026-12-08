package com.example.questioni;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class second extends AppCompatActivity {

    TextView tvMin, tvMax;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.second);

        tvMin = findViewById(R.id.tvMin);
        tvMax = findViewById(R.id.tvMax);

        int minVal = getIntent().getIntExtra("min", 0);
        int maxVal = getIntent().getIntExtra("max", 0);

        tvMin.setText("Minimum: " + minVal);
        tvMax.setText("Maximum: " + maxVal);
    }
}