package com.bloodlink.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bloodlink.app.R;
import com.bloodlink.app.network.RetrofitClient;
import com.bloodlink.app.session.SessionManager;

import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileActivity extends AppCompatActivity {

    TextView txtName;
    TextView txtEmail;
    TextView txtPhone;
    TextView txtBlood;
    TextView txtDistrict;
    TextView txtAddress;
    TextView txtAvailability;
    TextView lblAvailability;

    Button btnEdit;
    Button btnBack;

    SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        sessionManager = new SessionManager(this);

        txtName = findViewById(R.id.txtName);
        txtEmail = findViewById(R.id.txtEmail);
        txtPhone = findViewById(R.id.txtPhone);
        txtBlood = findViewById(R.id.txtBlood);
        txtDistrict = findViewById(R.id.txtDistrict);
        txtAddress = findViewById(R.id.txtAddress);
        txtAvailability = findViewById(R.id.txtAvailability);
        lblAvailability = findViewById(R.id.lblAvailability);

        btnEdit = findViewById(R.id.btnEdit);
        btnBack = findViewById(R.id.btnBack);

        loadProfile();

        // Donor না হলে Availability Hide
        if (!sessionManager.getRole().equalsIgnoreCase("Donor")) {

            txtAvailability.setVisibility(View.GONE);
            lblAvailability.setVisibility(View.GONE);

        }

        btnBack.setOnClickListener(v -> finish());

        btnEdit.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            ProfileActivity.this,
                            EditProfileActivity.class
                    )
            );

        });

    }

    private void loadProfile() {

        RetrofitClient.getApi()

                .getProfile(sessionManager.getUserId())

                .enqueue(new Callback<Map<String, Object>>() {

                    @Override
                    public void onResponse(Call<Map<String, Object>> call,
                                           Response<Map<String, Object>> response) {

                        if (response.isSuccessful()
                                && response.body() != null) {

                            Map<String, Object> body = response.body();

                            Boolean success =
                                    (Boolean) body.get("success");

                            if (!Boolean.TRUE.equals(success))
                                return;

                            txtName.setText(String.valueOf(body.get("name")));
                            txtEmail.setText(String.valueOf(body.get("email")));
                            txtPhone.setText(String.valueOf(body.get("phone")));

                            Object blood = body.get("bloodGroup");
                            Object district = body.get("district");
                            Object address = body.get("address");
                            Object available = body.get("available");

                            txtBlood.setText(
                                    blood == null ? "Not Added" : blood.toString());

                            txtDistrict.setText(
                                    district == null ? "Not Added" : district.toString());

                            txtAddress.setText(
                                    address == null ? "Not Added" : address.toString());

                            if (available != null) {

                                int status =
                                        ((Number) available).intValue();

                                if (status == 1) {

                                    txtAvailability.setText("🟢 Available");
                                    txtAvailability.setTextColor(
                                            getResources().getColor(android.R.color.holo_green_dark));

                                } else {

                                    txtAvailability.setText("🔴 Not Available");
                                    txtAvailability.setTextColor(
                                            getResources().getColor(android.R.color.holo_red_dark));

                                }

                            }

                        }

                    }

                    @Override
                    public void onFailure(Call<Map<String, Object>> call,
                                          Throwable t) {

                        Toast.makeText(
                                ProfileActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProfile();
    }

}