package com.example.mywaterintake;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferenceManager {

    private static final String PREF_NAME = "MyWaterIntakePrefs";
    private static final String KEY_DAILY_GOAL = "daily_goal";
    private static final String KEY_UNITS = "units";

    private final SharedPreferences sharedPreferences;

    public PreferenceManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void setDailyGoal(int goal) {
        sharedPreferences.edit().putInt(KEY_DAILY_GOAL, goal).apply();
    }

    public int getDailyGoal() {
        return sharedPreferences.getInt(KEY_DAILY_GOAL, 2000); // Default goal is 2000ml
    }

    public void setUnits(String units) {
        sharedPreferences.edit().putString(KEY_UNITS, units).apply();
    }

    public String getUnits() {
        return sharedPreferences.getString(KEY_UNITS, "ml"); // Default unit is ml
    }
}
