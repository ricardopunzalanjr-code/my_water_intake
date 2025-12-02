package com.example.mywaterintake;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser != null) {
            // User is signed in, redirect to Dashboard
            startActivity(new Intent(this, Dashboard.class));
        } else {
            // User is not signed in, redirect to Login
            startActivity(new Intent(this, Login.class));
        }
        // Finish this activity so the user can't navigate back to it
        finish();
    }
}
