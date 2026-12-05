package com.bloodlink.app.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bloodlink.app.R;
import com.bloodlink.app.network.RetrofitClient;

import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText etEmail, etNewPassword, etConfirmPassword;
    Button btnResetPassword;
    Button btnBackLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        etEmail = findViewById(R.id.etEmail);
        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnResetPassword = findViewById(R.id.btnResetPassword);
        btnBackLogin = findViewById(R.id.btnBackLogin);

        btnBackLogin.setOnClickListener(v -> finish());

        btnResetPassword.setOnClickListener(v -> {

            String email = etEmail.getText().toString().trim();
            String pass = etNewPassword.getText().toString().trim();
            String confirm = etConfirmPassword.getText().toString().trim();

            if (email.isEmpty()) {
                etEmail.setError("Enter Email");
                return;
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Invalid Email");
                return;
            }

            if (pass.isEmpty()) {
                etNewPassword.setError("Enter New Password");
                return;
            }

            if (pass.length() < 6) {
                etNewPassword.setError("Password must be at least 6 characters");
                return;
            }

            if (!pass.equals(confirm)) {
                Toast.makeText(
                        ForgotPasswordActivity.this,
                        "Password doesn't match",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            RetrofitClient.getApi()

                    .forgotPassword(email, pass)

                    .enqueue(new Callback<Map<String, Object>>() {

                        @Override
                        public void onResponse(Call<Map<String, Object>> call,
                                               Response<Map<String, Object>> response) {

                            if (response.isSuccessful() && response.body() != null) {

                                Boolean success =
                                        (Boolean) response.body().get("success");

                                Toast.makeText(
                                        ForgotPasswordActivity.this,
                                        response.body().get("message").toString(),
                                        Toast.LENGTH_SHORT
                                ).show();

                                if (Boolean.TRUE.equals(success)) {

                                    finish();

                                }

                            } else {

                                Toast.makeText(
                                        ForgotPasswordActivity.this,
                                        "Server Error",
                                        Toast.LENGTH_SHORT
                                ).show();

                            }

                        }

                        @Override
                        public void onFailure(Call<Map<String, Object>> call,
                                              Throwable t) {

                            Toast.makeText(
                                    ForgotPasswordActivity.this,
                                    t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();

                        }

                    });

        });

    }

}