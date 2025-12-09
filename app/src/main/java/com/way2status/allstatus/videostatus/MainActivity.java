package com.way2status.allstatus.videostatus;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextSalary, editTextRaise;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textSalaryGrowResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextSalary = findViewById(R.id.editTextSalary);
        editTextRaise = findViewById(R.id.editTextRaise);
        btnCalc = findViewById(R.id.btnCalculateSalaryGrow);
        btnCopy = findViewById(R.id.btnCopySalaryGrow);
        btnShare = findViewById(R.id.btnShareSalaryGrow);
        btnReset = findViewById(R.id.btnResetSalaryGrow);
        resultCard = findViewById(R.id.resultCardSalaryGrow);
        textSalaryGrowResult = findViewById(R.id.textSalaryGrowResult);

        resultCard.setVisibility(View.VISIBLE);
        textSalaryGrowResult.setText("Next year salary will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateSalaryGrow();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateSalaryGrow() {
        String salaryStr = editTextSalary.getText().toString().trim();
        String raiseStr = editTextRaise.getText().toString().trim();

        if (salaryStr.isEmpty() || raiseStr.isEmpty()) {
            Toast.makeText(this, "Enter both salary and raise %.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double salary = Double.parseDouble(salaryStr);
            double raisePercent = Double.parseDouble(raiseStr);

            if (salary < 0 || raisePercent < 0) {
                Toast.makeText(this, "Values must be positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            double nextYearSalary = salary * (1.0 + (raisePercent / 100.0));
            resultText = "Next year salary: " + format.format(nextYearSalary);
            textSalaryGrowResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("SalaryGrow Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextSalary.setText("");
        editTextRaise.setText("");
        resultText = "";
        textSalaryGrowResult.setText("Next year salary will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}