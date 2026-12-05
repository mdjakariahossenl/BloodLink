package com.bloodlink.app.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.bloodlink.app.R;
import com.bloodlink.app.database.DatabaseHelper;
import com.bloodlink.app.session.SessionManager;

public class SettingsActivity extends AppCompatActivity {

    Button btnEditProfile;
    Button btnLocation;
    Button btnAvailability;
    Button btnPassword;
    Button btnDeveloper;
    Button btnAbout;
    Button btnLogout;

    SessionManager sessionManager;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // Initialize
        sessionManager = new SessionManager(this);
        databaseHelper = new DatabaseHelper(this);

        btnEditProfile = findViewById(R.id.btnEditProfile);
        btnLocation = findViewById(R.id.btnLocation);
        btnAvailability = findViewById(R.id.btnAvailability);
        btnPassword = findViewById(R.id.btnPassword);
        btnDeveloper = findViewById(R.id.btnDeveloper);
        btnAbout = findViewById(R.id.btnAbout);
        btnLogout = findViewById(R.id.btnLogout);

        if(sessionManager.getRole().equalsIgnoreCase("Receiver")){

            btnLocation.setVisibility(View.GONE);
            btnAvailability.setVisibility(View.GONE);

        }

        // ==========================
        // Edit Profile
        // ==========================
        btnEditProfile.setOnClickListener(v ->
                startActivity(new Intent(
                        SettingsActivity.this,
                        ProfileActivity.class)));

        // ==========================
        // Update Location
        // ==========================
        btnLocation.setOnClickListener(v ->
                startActivity(new Intent(
                        SettingsActivity.this,
                        MapsActivity.class)));

        // ==========================
        // Blood Availability
        // ==========================
        btnAvailability.setOnClickListener(v -> {

            int userId = sessionManager.getUserId();

            // Blood Info Exists?
            if (!databaseHelper.isBloodInfoExists(userId)) {

                Toast.makeText(
                        this,
                        "Please complete Blood Information first.",
                        Toast.LENGTH_SHORT
                ).show();

                startActivity(new Intent(
                        SettingsActivity.this,
                        BloodInfoActivity.class));

                return;
            }

            int current = databaseHelper.getAvailability(userId);

            String message;
            int newStatus;

            if (current == 1) {

                message = "Do you want to make yourself NOT AVAILABLE for donation?";
                newStatus = 0;

            } else {

                message = "Do you want to make yourself AVAILABLE for donation?";
                newStatus = 1;

            }

            new AlertDialog.Builder(this)

                    .setTitle("Blood Availability")

                    .setMessage(message)

                    .setPositiveButton("YES", (dialog, which) -> {

                        boolean success = databaseHelper.updateAvailability(
                                userId,
                                newStatus
                        );

                        if (success) {

                            Toast.makeText(
                                    this,
                                    newStatus == 1 ?
                                            "You are now AVAILABLE for donation." :
                                            "You are now NOT AVAILABLE for donation.",
                                    Toast.LENGTH_SHORT
                            ).show();

                        } else {

                            Toast.makeText(
                                    this,
                                    "Failed to Update.",
                                    Toast.LENGTH_SHORT
                            ).show();

                        }

                    })

                    .setNegativeButton("Cancel", null)

                    .show();

        });

        // ==========================
        // Change Password
        // ==========================
        btnPassword.setOnClickListener(v ->

                startActivity(
                        new Intent(
                                SettingsActivity.this,
                                ChangePasswordActivity.class
                        )
                )

        );

        // ==========================
        // Contact Developer
        // ==========================
        btnDeveloper.setOnClickListener(v -> {

            Intent email = new Intent(Intent.ACTION_SENDTO);

            email.setData(Uri.parse("mailto:bloodlink@gmail.com"));

            email.putExtra(Intent.EXTRA_SUBJECT,
                    "Blood Link Support");

            email.putExtra(Intent.EXTRA_TEXT,
                    "Hello,\n\nI need support regarding Blood Link App.\n\n");

            try {

                startActivity(Intent.createChooser(
                        email,
                        "Contact Developer"));

            } catch (Exception e) {

                Toast.makeText(
                        this,
                        "No Email App Installed",
                        Toast.LENGTH_SHORT
                ).show();

            }

        });

        // ==========================
        // About App
        // ==========================
        btnAbout.setOnClickListener(v -> {

            new AlertDialog.Builder(this)

                    .setTitle("🩸 About Blood Link")

                    .setMessage(
                            "Blood Link\n\n" +
                                    "Version : 1.0\n\n" +
                                    "Developer : BloodLink\n\n" +
                                    "Department : Computer Science & Engineering\n\n" +
                                    "University : Daffodil International University\n\n" +
                                    "Project : Android Based Blood Donation Management System\n\n" +
                                    "Framework : Spring Boot Backend server\n\n" +
                                    "Database : SQLite\n\n" +
                                    "© 2026 All Rights Reserved."
                    )

                    .setPositiveButton("OK", null)

                    .show();

        });

        // ==========================
        // Logout
        // ==========================
        btnLogout.setOnClickListener(v -> {

            sessionManager.logout();

            Intent intent = new Intent(
                    SettingsActivity.this,
                    LoginActivity.class);

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);

            finish();

        });
        btnAvailability.setOnClickListener(v ->

                startActivity(
                        new Intent(
                                SettingsActivity.this,
                                AvailabilityActivity.class
                        )
                )

        );

    }

}