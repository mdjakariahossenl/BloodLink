package com.bloodlink.app.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bloodlink.app.R;
import com.bloodlink.app.model.ChangePasswordRequest;
import com.bloodlink.app.network.RetrofitClient;
import com.bloodlink.app.session.SessionManager;

import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ChangePasswordActivity extends AppCompatActivity {

    EditText etOldPassword, etNewPassword, etConfirmPassword;
    Button btnChangePassword;

    SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);

        sessionManager = new SessionManager(this);

        etOldPassword = findViewById(R.id.etOldPassword);
        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        btnChangePassword = findViewById(R.id.btnChangePassword);

        btnChangePassword.setOnClickListener(v -> changePassword());
    }

    private void changePassword() {

        String oldPassword = etOldPassword.getText().toString().trim();
        String newPassword = etNewPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        if(oldPassword.isEmpty()){

            etOldPassword.setError("Enter Old Password");
            return;

        }

        if(newPassword.isEmpty()){

            etNewPassword.setError("Enter New Password");
            return;

        }

        if(confirmPassword.isEmpty()){

            etConfirmPassword.setError("Confirm Password");
            return;

        }

        if(!newPassword.equals(confirmPassword)){

            Toast.makeText(
                    this,
                    "Password Doesn't Match",
                    Toast.LENGTH_SHORT
            ).show();

            return;

        }

        ChangePasswordRequest request =
                new ChangePasswordRequest(

                        sessionManager.getUserId(),
                        oldPassword,
                        newPassword

                );

        RetrofitClient.getApi()

                .changePassword(request)

                .enqueue(new Callback<Map<String, Object>>() {

                    @Override
                    public void onResponse(Call<Map<String, Object>> call,
                                           Response<Map<String, Object>> response) {

                        if(response.isSuccessful()
                                && response.body()!=null){

                            Toast.makeText(
                                    ChangePasswordActivity.this,
                                    response.body().get("message").toString(),
                                    Toast.LENGTH_SHORT
                            ).show();

                            if(Boolean.TRUE.equals(response.body().get("success"))){

                                finish();

                            }

                        }

                    }

                    @Override
                    public void onFailure(Call<Map<String, Object>> call,
                                          Throwable t) {

                        Toast.makeText(
                                ChangePasswordActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

}