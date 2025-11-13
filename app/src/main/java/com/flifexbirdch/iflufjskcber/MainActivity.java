package com.flifexbirdch.iflufjskcber;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText inputMonthlySalary;
    private AppCompatButton btnCalculateEarnDay, btnCopyEarnDay, btnShareEarnDay, btnResetEarnDay;
    private CardView resultCardEarnDay;
    private TextView textEarnDayResult;
    private String earnDayResultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputMonthlySalary = findViewById(R.id.inputMonthlySalary);
        btnCalculateEarnDay = findViewById(R.id.btnCalculateEarnDay);
        btnCopyEarnDay = findViewById(R.id.btnCopyEarnDay);
        btnShareEarnDay = findViewById(R.id.btnShareEarnDay);
        btnResetEarnDay = findViewById(R.id.btnResetEarnDay);
        resultCardEarnDay = findViewById(R.id.resultCardEarnDay);
        textEarnDayResult = findViewById(R.id.textEarnDayResult);

        btnCalculateEarnDay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateEarnDay();
            }
        });

        btnCopyEarnDay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyEarnDayResult();
            }
        });

        btnShareEarnDay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareEarnDayResult();
            }
        });

        btnResetEarnDay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });
    }

    private void calculateEarnDay() {
        String monthlySalaryStr = inputMonthlySalary.getText().toString().trim();

        if (TextUtils.isEmpty(monthlySalaryStr)) {
            Toast.makeText(this, "Please enter your monthly salary.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double monthlySalary = Double.parseDouble(monthlySalaryStr);
            // Assume 30 working days, 8 working hours per day
            double perDay = monthlySalary / 30.0;
            double perHour = perDay / 8.0;

            earnDayResultText = String.format("Salary per Day: ₹%.2f\nSalary per Hour: ₹%.2f", perDay, perHour);
            textEarnDayResult.setText(earnDayResultText);

            resultCardEarnDay.setVisibility(View.VISIBLE);
            btnCopyEarnDay.setVisibility(View.VISIBLE);
            btnShareEarnDay.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid salary value.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyEarnDayResult() {
        if (!TextUtils.isEmpty(earnDayResultText)) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("EarnDay Result", earnDayResultText);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Result copied to clipboard", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareEarnDayResult() {
        if (!TextUtils.isEmpty(earnDayResultText)) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, earnDayResultText);
            startActivity(Intent.createChooser(shareIntent, "Share Salary Info"));
        }
    }

    private void resetAll() {
        inputMonthlySalary.setText("");
        resultCardEarnDay.setVisibility(View.GONE);
        btnCopyEarnDay.setVisibility(View.GONE);
        btnShareEarnDay.setVisibility(View.GONE);
        earnDayResultText = "";
    }
}