package com.example.questioni;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText etNum1, etNum2, etNum3;
    Button btnCalculate;
    TextView tvMin, tvMax;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        etNum3 = findViewById(R.id.etNum3);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvMin = findViewById(R.id.tvMin);
        tvMax = findViewById(R.id.tvMax);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<Integer> list = new ArrayList<>();

                String str1 = etNum1.getText().toString().trim();
                String str2 = etNum2.getText().toString().trim();
                String str3 = etNum3.getText().toString().trim();

                if (!TextUtils.isEmpty(str1)) {
                    try { list.add(Integer.parseInt(str1)); } catch (NumberFormatException ignored) {}
                }
                if (!TextUtils.isEmpty(str2)) {
                    try { list.add(Integer.parseInt(str2)); } catch (NumberFormatException ignored) {}
                }
                if (!TextUtils.isEmpty(str3)) {
                    try { list.add(Integer.parseInt(str3)); } catch (NumberFormatException ignored) {}
                }

                if (list.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter at least one number", Toast.LENGTH_SHORT).show();
                    return;
                }

                int minVal = Collections.min(list);
                int maxVal = Collections.max(list);

                tvMin.setText("Minimum: " + minVal);
                tvMax.setText("Maximum: " + maxVal);

                Intent intent = new Intent(MainActivity.this, second.class);
                intent.putExtra("min", minVal);
                intent.putExtra("max", maxVal);
                startActivity(intent);
            }
        });
    }
}