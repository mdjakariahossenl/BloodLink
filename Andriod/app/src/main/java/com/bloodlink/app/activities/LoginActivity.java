package com.bloodlink.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bloodlink.app.R;
import com.bloodlink.app.model.LoginRequest;
import com.bloodlink.app.network.RetrofitClient;
import com.bloodlink.app.session.SessionManager;

import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin;
    Button btnRegister;
    TextView txtForgotPassword;

    SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        sessionManager = new SessionManager(this);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        txtForgotPassword = findViewById(R.id.txtForgotPassword);

        btnLogin.setOnClickListener(v -> login());

        btnRegister.setOnClickListener(v ->
                startActivity(new Intent(
                        LoginActivity.this,
                        RegisterActivity.class)));

        txtForgotPassword.setOnClickListener(v ->
                startActivity(new Intent(this, ForgotPasswordActivity.class)));
    }

    private void login() {

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty()) {
            etEmail.setError("Enter Email");
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Invalid Email");
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("Enter Password");
            return;
        }

        LoginRequest request = new LoginRequest(email, password);

        RetrofitClient.getApi().loginUser(request)
                .enqueue(new Callback<Map<String, Object>>() {

                    @Override
                    public void onResponse(Call<Map<String, Object>> call,
                                           Response<Map<String, Object>> response) {

                        if (!response.isSuccessful() || response.body() == null) {

                            Toast.makeText(LoginActivity.this,
                                    "Server Error",
                                    Toast.LENGTH_SHORT).show();
                            return;
                        }

                        Map<String, Object> body = response.body();

                        Boolean success = (Boolean) body.get("success");

                        if (Boolean.TRUE.equals(success)) {

                            int userId =
                                    ((Number) body.get("userId")).intValue();

                            String role =
                                    body.get("role").toString();

                            sessionManager.saveLoginSession(
                                    userId,
                                    email,
                                    role
                            );

                            Toast.makeText(
                                    LoginActivity.this,
                                    "Login Successful",
                                    Toast.LENGTH_SHORT
                            ).show();

                            startActivity(new Intent(
                                    LoginActivity.this,
                                    ChooseRoleActivity.class));

                            finish();

                        } else {

                            Toast.makeText(
                                    LoginActivity.this,
                                    String.valueOf(body.get("message")),
                                    Toast.LENGTH_SHORT
                            ).show();

                        }

                    }

                    @Override
                    public void onFailure(Call<Map<String, Object>> call,
                                          Throwable t) {

                        Toast.makeText(
                                LoginActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }
                });
    }
}