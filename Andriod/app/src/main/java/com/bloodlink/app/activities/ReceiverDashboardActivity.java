package com.bloodlink.app.activities;

import android.content.Intent;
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

public class ReceiverDashboardActivity extends AppCompatActivity {

    private Button btnProfile, btnSearch, btnHistory, btnLogout;

    private TextView txtWelcome;
    private TextView txtTotalDonor;
    private TextView txtRequest;
    private TextView txtPending;
    private TextView txtAccepted;
    private TextView txtRejected;

    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receiver_dashboard);

        sessionManager = new SessionManager(this);

        // TextViews
        txtWelcome = findViewById(R.id.txtWelcome);
        txtTotalDonor = findViewById(R.id.txtTotalDonor);
        txtRequest = findViewById(R.id.txtRequest);
        txtPending = findViewById(R.id.txtPending);
        txtAccepted = findViewById(R.id.txtAccepted);
        txtRejected = findViewById(R.id.txtRejected);

        // Buttons
        btnProfile = findViewById(R.id.btnProfile);
        btnSearch = findViewById(R.id.btnSearch);
        btnHistory = findViewById(R.id.btnMyRequests);

        btnLogout = findViewById(R.id.btnLogout);

        loadDashboard();

        btnProfile.setOnClickListener(v ->
                startActivity(new Intent(
                        ReceiverDashboardActivity.this,
                        ProfileActivity.class)));

        btnSearch.setOnClickListener(v ->
                startActivity(new Intent(
                        ReceiverDashboardActivity.this,
                        SearchActivity.class)));

        btnHistory.setOnClickListener(v ->
                startActivity(new Intent(
                        ReceiverDashboardActivity.this,
                        RequestHistoryActivity.class)));



        btnLogout.setOnClickListener(v -> {

            sessionManager.logout();

            Intent intent = new Intent(
                    ReceiverDashboardActivity.this,
                    LoginActivity.class);

            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                    Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
            finish();

        });

    }

    private void loadDashboard() {

        RetrofitClient.getApi()
                .getReceiverDashboard(sessionManager.getUserId())
                .enqueue(new Callback<Map<String, Object>>() {

                    @Override
                    public void onResponse(Call<Map<String, Object>> call,
                                           Response<Map<String, Object>> response) {

                        if (response.isSuccessful() && response.body() != null) {

                            Map<String, Object> body = response.body();

                            if (!Boolean.TRUE.equals(body.get("success")))
                                return;

                            txtWelcome.setText("Welcome, " + body.get("name") + " ❤️");

                            txtTotalDonor.setText(
                                    String.valueOf(((Number) body.get("totalDonor")).intValue()));

                            txtRequest.setText(
                                    String.valueOf(((Number) body.get("request")).intValue()));

                            txtPending.setText(
                                    String.valueOf(((Number) body.get("pending")).intValue()));

                            txtAccepted.setText(
                                    String.valueOf(((Number) body.get("accepted")).intValue()));

                            txtRejected.setText(
                                    String.valueOf(((Number) body.get("rejected")).intValue()));

                        }

                    }

                    @Override
                    public void onFailure(Call<Map<String, Object>> call,
                                          Throwable t) {

                        Toast.makeText(
                                ReceiverDashboardActivity.this,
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
    }
}