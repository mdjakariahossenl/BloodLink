package com.bloodlink.app.activities;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bloodlink.app.network.RetrofitClient;

import java.util.Map;
import com.bloodlink.app.network.RetrofitClient;

import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import com.bloodlink.app.R;
import com.bloodlink.app.database.DatabaseHelper;
import com.bloodlink.app.session.SessionManager;

public class DonorDashboardActivity extends AppCompatActivity {

    LinearLayout btnProfile, btnBlood, btnLocation, btnRequests, btnSettings, btnLogout;

    TextView txtWelcome;
    TextView txtTotalDonor;
    TextView txtPending;
    TextView txtAccepted;
    TextView txtRejected;

    SessionManager sessionManager;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_dashboard);


        sessionManager = new SessionManager(this);


        txtWelcome = findViewById(R.id.txtWelcome);
        txtTotalDonor = findViewById(R.id.txtTotalDonor);
        txtPending = findViewById(R.id.txtPending);
        txtAccepted = findViewById(R.id.txtAccepted);
        txtRejected = findViewById(R.id.txtRejected);

        btnProfile = findViewById(R.id.btnProfile);
        btnBlood = findViewById(R.id.btnBlood);
        btnLocation = findViewById(R.id.btnLocation);
        btnRequests = findViewById(R.id.btnRequests);
        btnSettings = findViewById(R.id.btnSettings);
        btnLogout = findViewById(R.id.btnLogout);

        loadDashboard();
        loadPendingCount();


        // Profile
        btnProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));

        // Blood Information
        btnBlood.setOnClickListener(v ->
                startActivity(new Intent(this, BloodInfoActivity.class)));

        // Update Location
        btnLocation.setOnClickListener(v ->
                startActivity(new Intent(this, MapsActivity.class)));

        // Incoming Requests
        btnRequests.setOnClickListener(v ->
                startActivity(new Intent(this, DonorRequestActivity.class)));

        // Settings
        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));

        // Logout
        btnLogout.setOnClickListener(v -> {

            sessionManager.logout();

            Intent intent = new Intent(
                    DonorDashboardActivity.this,
                    LoginActivity.class);

            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                    Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
            finish();

        });
        findViewById(R.id.txtTotalDonor).setAlpha(0f);
        findViewById(R.id.txtPending).setAlpha(0f);
        findViewById(R.id.txtAccepted).setAlpha(0f);
        findViewById(R.id.txtRejected).setAlpha(0f);

        findViewById(R.id.txtTotalDonor).animate().alpha(1).setDuration(500);
        findViewById(R.id.txtPending).animate().alpha(1).setDuration(700);
        findViewById(R.id.txtAccepted).animate().alpha(1).setDuration(900);
        findViewById(R.id.txtRejected).animate().alpha(1).setDuration(1100);

    }

    private void loadDashboard() {

        RetrofitClient.getApi()
                .getDonorDashboard(sessionManager.getUserId())
                .enqueue(new Callback<Map<String, Object>>() {

                    @Override
                    public void onResponse(Call<Map<String, Object>> call,
                                           Response<Map<String, Object>> response) {

                        if(response.isSuccessful() && response.body()!=null){

                            Map<String,Object> body = response.body();

                            if(!Boolean.TRUE.equals(body.get("success")))
                                return;

                            txtWelcome.setText(
                                    "Welcome, " + body.get("name") + " ❤️"
                            );

                            txtTotalDonor.setText(
                                    String.valueOf(
                                            ((Number) body.get("totalDonor")).intValue()
                                    )
                            );

                            txtPending.setText(
                                    String.valueOf(
                                            ((Number) body.get("pending")).intValue()
                                    )
                            );

                            txtAccepted.setText(
                                    String.valueOf(
                                            ((Number) body.get("accepted")).intValue()
                                    )
                            );

                            txtRejected.setText(
                                    String.valueOf(
                                            ((Number) body.get("rejected")).intValue()
                                    )
                            );

                        }

                    }

                    @Override
                    public void onFailure(Call<Map<String, Object>> call,
                                          Throwable t) {

                        Toast.makeText(
                                DonorDashboardActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

    @Override
    protected void onResume() {
        super.onResume();

        loadDashboard();

        loadPendingCount();
    }
    private void loadPendingCount() {

        RetrofitClient.getApi()

                .getPendingCount(sessionManager.getUserId())

                .enqueue(new Callback<Map<String, Object>>() {

                    @Override
                    public void onResponse(Call<Map<String, Object>> call,
                                           Response<Map<String, Object>> response) {

                        if (response.isSuccessful()
                                && response.body() != null) {

                            Boolean success =
                                    (Boolean) response.body().get("success");

                            if (Boolean.TRUE.equals(success)) {

                                int count =
                                        ((Number) response.body().get("count")).intValue();

                                txtPending.setText(String.valueOf(count));

                            }

                        }

                    }

                    @Override
                    public void onFailure(Call<Map<String, Object>> call,
                                          Throwable t) {

                    }

                });

    }

}