package com.bloodlink.app.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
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

public class DonorDetailsActivity extends AppCompatActivity {

    TextView txtName, txtBlood, txtPhone, txtDistrict, txtAddress;

    Button btnCall, btnViewLocation, btnRequest;

    String phone;
    int userId;

    SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_details);

        sessionManager = new SessionManager(this);

        txtName = findViewById(R.id.txtName);
        txtBlood = findViewById(R.id.txtBlood);
        txtPhone = findViewById(R.id.txtPhone);
        txtDistrict = findViewById(R.id.txtDistrict);
        txtAddress = findViewById(R.id.txtAddress);

        btnCall = findViewById(R.id.btnCall);
        btnViewLocation = findViewById(R.id.btnViewLocation);
        btnRequest = findViewById(R.id.btnRequest);

        Intent intent = getIntent();

        String name = intent.getStringExtra("name");
        String blood = intent.getStringExtra("blood");
        phone = intent.getStringExtra("phone");
        String district = intent.getStringExtra("district");
        String address = intent.getStringExtra("address");

        userId = intent.getIntExtra("userId", -1);

        txtName.setText(name);
        txtBlood.setText(blood);
        txtPhone.setText("📞 " + phone);
        txtDistrict.setText("📍 " + district);
        txtAddress.setText("🏠 " + address);

        // Call Donor
        btnCall.setOnClickListener(v -> {

            Intent callIntent = new Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:" + phone));

            startActivity(callIntent);

        });

        // View Location
        btnViewLocation.setOnClickListener(v -> {

            Intent locationIntent = new Intent(
                    DonorDetailsActivity.this,
                    ViewLocationActivity.class);

            locationIntent.putExtra("userId", userId);

            startActivity(locationIntent);

        });

        // Send Blood Request
        // Send Blood Request
        btnRequest.setOnClickListener(v -> {

            int receiverId = sessionManager.getUserId();

            if (receiverId == -1) {
                Toast.makeText(
                        DonorDetailsActivity.this,
                        "Please Login Again",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            if (receiverId == userId) {
                Toast.makeText(
                        DonorDetailsActivity.this,
                        "You cannot send request to yourself",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            btnRequest.setEnabled(false);
            btnRequest.setText("Sending Request...");

            RetrofitClient.getApi()
                    .sendRequest(receiverId, userId)
                    .enqueue(new Callback<Map<String, Object>>() {

                        @Override
                        public void onResponse(Call<Map<String, Object>> call,
                                               Response<Map<String, Object>> response) {

                            btnRequest.setEnabled(true);
                            btnRequest.setText("🩸 Send Blood Request");

                            if (!response.isSuccessful()) {

                                Toast.makeText(
                                        DonorDetailsActivity.this,
                                        "Server Error : " + response.code(),
                                        Toast.LENGTH_LONG
                                ).show();

                                return;
                            }

                            Map<String, Object> body = response.body();

                            if (body == null) {

                                Toast.makeText(
                                        DonorDetailsActivity.this,
                                        "Empty response from server",
                                        Toast.LENGTH_LONG
                                ).show();

                                return;
                            }

                            boolean success = false;

                            if (body.containsKey("success") && body.get("success") != null) {
                                success = Boolean.parseBoolean(body.get("success").toString());
                            }

                            String message = "Request processed.";

                            if (body.containsKey("message") && body.get("message") != null) {
                                message = body.get("message").toString();
                            }

                            if (success) {

                                Toast.makeText(
                                        DonorDetailsActivity.this,
                                        "✅ Blood Request Sent Successfully",
                                        Toast.LENGTH_LONG
                                ).show();

                                Intent intent = new Intent(
                                        DonorDetailsActivity.this,
                                        SearchActivity.class
                                );

                                intent.addFlags(
                                        Intent.FLAG_ACTIVITY_CLEAR_TOP |
                                                Intent.FLAG_ACTIVITY_SINGLE_TOP
                                );

                                startActivity(intent);
                                finish();

                            } else {

                                Toast.makeText(
                                        DonorDetailsActivity.this,
                                        message,
                                        Toast.LENGTH_LONG
                                ).show();
                            }

                        }

                        @Override
                        public void onFailure(Call<Map<String, Object>> call,
                                              Throwable t) {

                            btnRequest.setEnabled(true);
                            btnRequest.setText("🩸 Send Blood Request");

                            Toast.makeText(
                                    DonorDetailsActivity.this,
                                    "Network Error : " + t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    });

        });

    }
}