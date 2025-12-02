package com.example.mywaterintake;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class SettingsActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private TextView tvDailyGoalValue;
    private TextView tvUnitsValue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        mAuth = FirebaseAuth.getInstance();

        tvDailyGoalValue = findViewById(R.id.tvDailyGoalValue);
        tvUnitsValue = findViewById(R.id.tvUnitsValue);

        ImageView backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());

        LinearLayout dailyGoalRow = findViewById(R.id.rowDailyGoal);
        dailyGoalRow.setOnClickListener(v -> showDailyGoalDialog());

        LinearLayout unitsRow = findViewById(R.id.rowUnits);
        unitsRow.setOnClickListener(v -> showUnitsDialog());

        LinearLayout reminderRow = findViewById(R.id.rowReminder);
        reminderRow.setOnClickListener(v -> startActivity(new Intent(SettingsActivity.this, ReminderActivity.class)));

        LinearLayout logoutButton = findViewById(R.id.rowLogout);
        logoutButton.setOnClickListener(v -> logoutUser());
    }

    private void showDailyGoalDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.set_daily_goal);

        final EditText input = new EditText(this);
        input.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        builder.setView(input);

        builder.setPositiveButton(R.string.add, (dialog, which) -> {
            String amountString = input.getText().toString();
            if (!amountString.isEmpty()) {
                tvDailyGoalValue.setText(amountString + " ml");
            }
        });
        builder.setNegativeButton(R.string.cancel, (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void showUnitsDialog() {
        final String[] units = {"ml", "oz"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Units");
        builder.setSingleChoiceItems(units, -1, (dialog, which) -> {
            tvUnitsValue.setText(units[which]);
            dialog.dismiss();
        });
        builder.create().show();
    }

    private void logoutUser() {
        mAuth.signOut();
        Toast.makeText(this, "Logged Out", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(SettingsActivity.this, Login.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}