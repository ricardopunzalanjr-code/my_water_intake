package com.example.mywaterintake;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class Dashboard extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView tvWaterAmount;
    private int currentWaterAmount = 1200;
    private final int totalWaterAmount = 2000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        progressBar = findViewById(R.id.progressBar);
        tvWaterAmount = findViewById(R.id.tvWaterAmount);

        updateWaterIntakeUI();

        TextView navSettings = findViewById(R.id.navSettings);
        navSettings.setOnClickListener(v -> startActivity(new Intent(Dashboard.this, SettingsActivity.class)));

        MaterialCardView btnAdd200ml = findViewById(R.id.btnAdd200ml);
        btnAdd200ml.setOnClickListener(v -> addWater(200));

        MaterialCardView btnAdd100ml = findViewById(R.id.btnAdd100ml);
        btnAdd100ml.setOnClickListener(v -> addWater(100));

        MaterialCardView btnSubtract100ml = findViewById(R.id.btnSubtract100ml);
        btnSubtract100ml.setOnClickListener(v -> addWater(-100));

        MaterialCardView btnCustom = findViewById(R.id.btnCustom);
        btnCustom.setOnClickListener(v -> showCustomAmountDialog());

        MaterialCardView btnAddWater = findViewById(R.id.btnAddWater);
        btnAddWater.setOnClickListener(v -> addWater(250)); // Default amount
    }

    private void addWater(int amount) {
        currentWaterAmount += amount;
        if (currentWaterAmount < 0) {
            currentWaterAmount = 0;
        }
        updateWaterIntakeUI();
    }

    private void updateWaterIntakeUI() {
        progressBar.setMax(totalWaterAmount);
        progressBar.setProgress(currentWaterAmount);
        tvWaterAmount.setText(String.format("%d ml\nof %d ml", currentWaterAmount, totalWaterAmount));
    }

    private void showCustomAmountDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.custom_amount_title);

        final EditText input = new EditText(this);
        input.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        builder.setView(input);

        builder.setPositiveButton(R.string.add, (dialog, which) -> {
            String amountString = input.getText().toString();
            if (!amountString.isEmpty()) {
                int amount = Integer.parseInt(amountString);
                addWater(amount);
            }
        });
        builder.setNegativeButton(R.string.cancel, (dialog, which) -> dialog.cancel());

        builder.show();
    }
}