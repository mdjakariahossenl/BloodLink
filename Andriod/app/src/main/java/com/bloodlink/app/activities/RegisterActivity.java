package com.bloodlink.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bloodlink.app.R;
import com.bloodlink.app.database.DatabaseHelper;

public class RegisterActivity extends AppCompatActivity {

    EditText etName, etEmail, etPhone, etPassword, etConfirmPassword;
    Button btnRegister;
    Button btnLogin;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        databaseHelper = new DatabaseHelper(this);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        btnRegister = findViewById(R.id.btnRegister);
        btnLogin = findViewById(R.id.btnLogin);


        btnRegister.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            if (name.isEmpty()) {
                etName.setError("Enter Full Name");
                return;
            }

            if (!name.matches("[a-zA-Z ]+")) {
                etName.setError("Only letters are allowed");
                return;
            }

            if (email.isEmpty()) {
                etEmail.setError("Enter Email");
                return;
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Invalid Email Address");
                return;
            }

            if (phone.isEmpty()) {
                etPhone.setError("Enter Phone Number");
                return;
            }

            if (!phone.matches("^01[3-9]\\d{8}$")) {
                etPhone.setError("Invalid Phone Number");
                return;
            }

            if (password.isEmpty()) {
                etPassword.setError("Enter Password");
                return;
            }

            if (!password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$")) {
                etPassword.setError("Example: Abc@123");
                return;
            }

            if (confirmPassword.isEmpty()) {
                etConfirmPassword.setError("Confirm Password");
                return;
            }

            if (!password.equals(confirmPassword)) {
                Toast.makeText(this,
                        "Password doesn't match",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (databaseHelper.isEmailExists(email)) {
                Toast.makeText(this,
                        "Email already exists",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(RegisterActivity.this, ChooseRoleActivity.class);

            intent.putExtra("name", name);
            intent.putExtra("email", email);
            intent.putExtra("phone", phone);
            intent.putExtra("password", password);

            startActivity(intent);

        });


        btnLogin.setOnClickListener(v -> {

            startActivity(new Intent(
                    RegisterActivity.this,
                    LoginActivity.class));

            finish();

        });

    }
}