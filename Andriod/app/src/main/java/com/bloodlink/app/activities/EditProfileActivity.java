package com.bloodlink.app.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bloodlink.app.R;
import com.bloodlink.app.model.ProfileRequest;
import com.bloodlink.app.network.RetrofitClient;
import com.bloodlink.app.session.SessionManager;

import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EditProfileActivity extends AppCompatActivity {

    EditText etName, etEmail, etPhone;
    EditText etBlood, etDistrict, etAddress;

    Button btnSave, btnCancel;

    SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        sessionManager = new SessionManager(this);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etBlood = findViewById(R.id.etBlood);
        etDistrict = findViewById(R.id.etDistrict);
        etAddress = findViewById(R.id.etAddress);

        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        loadProfile();

        btnCancel.setOnClickListener(v -> finish());

        btnSave.setOnClickListener(v -> updateProfile());
    }

    private void loadProfile() {

        RetrofitClient.getApi()

                .getProfile(sessionManager.getUserId())

                .enqueue(new Callback<Map<String, Object>>() {

                    @Override
                    public void onResponse(Call<Map<String, Object>> call,
                                           Response<Map<String, Object>> response) {

                        if (response.isSuccessful() && response.body() != null) {

                            Map<String, Object> body = response.body();

                            Boolean success =
                                    (Boolean) body.get("success");

                            if (!Boolean.TRUE.equals(success))
                                return;

                            etName.setText(String.valueOf(body.get("name")));
                            etEmail.setText(String.valueOf(body.get("email")));
                            etPhone.setText(String.valueOf(body.get("phone")));

                            Object blood = body.get("bloodGroup");
                            Object district = body.get("district");
                            Object address = body.get("address");

                            etBlood.setText(
                                    blood == null ? "" : blood.toString());

                            etDistrict.setText(
                                    district == null ? "" : district.toString());

                            etAddress.setText(
                                    address == null ? "" : address.toString());

                        }

                    }

                    @Override
                    public void onFailure(Call<Map<String, Object>> call,
                                          Throwable t) {

                        Toast.makeText(
                                EditProfileActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

    private void updateProfile() {

        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();

        if (name.isEmpty()) {

            etName.setError("Enter Full Name");
            return;

        }

        if (!name.matches("[a-zA-Z ]+")) {

            etName.setError("Only letters allowed");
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

        ProfileRequest request = new ProfileRequest(

                sessionManager.getUserId(),
                name,
                phone

        );

        RetrofitClient.getApi()

                .updateProfile(request)

                .enqueue(new Callback<Map<String, Object>>() {

                    @Override
                    public void onResponse(Call<Map<String, Object>> call,
                                           Response<Map<String, Object>> response) {

                        if (response.isSuccessful() && response.body() != null) {

                            Boolean success =
                                    (Boolean) response.body().get("success");

                            if (Boolean.TRUE.equals(success)) {

                                Toast.makeText(
                                        EditProfileActivity.this,
                                        "Profile Updated Successfully",
                                        Toast.LENGTH_SHORT
                                ).show();

                                finish();

                            } else {

                                Toast.makeText(
                                        EditProfileActivity.this,
                                        "Update Failed",
                                        Toast.LENGTH_SHORT
                                ).show();

                            }

                        } else {

                            Toast.makeText(
                                    EditProfileActivity.this,
                                    "Server Error",
                                    Toast.LENGTH_SHORT
                            ).show();

                        }

                    }

                    @Override
                    public void onFailure(Call<Map<String, Object>> call,
                                          Throwable t) {

                        Toast.makeText(
                                EditProfileActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

}