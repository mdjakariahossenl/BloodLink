package com.bloodlink.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import com.bloodlink.app.model.RegisterRequest;
import com.bloodlink.app.network.RetrofitClient;

import java.util.Map;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.bloodlink.app.R;
import com.bloodlink.app.database.DatabaseHelper;
import com.bloodlink.app.session.SessionManager;

public class ChooseRoleActivity extends AppCompatActivity {

    CardView cardDonor, cardReceiver;


    SessionManager sessionManager;

    String name, email, phone, password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_role);

        cardDonor = findViewById(R.id.cardDonor);
        cardReceiver = findViewById(R.id.cardReceiver);


        sessionManager = new SessionManager(this);

        Intent intent = getIntent();

        name = intent.getStringExtra("name");
        email = intent.getStringExtra("email");
        phone = intent.getStringExtra("phone");
        password = intent.getStringExtra("password");

        cardDonor.setOnClickListener(v -> saveUser("Donor"));

        cardReceiver.setOnClickListener(v -> saveUser("Receiver"));

    }

    private void saveUser(String role) {

        // Login থেকে এলে
        if (name == null || email == null || password == null) {

            if (role.equals("Donor")) {

                startActivity(new Intent(
                        ChooseRoleActivity.this,
                        DonorDashboardActivity.class));

            } else {

                startActivity(new Intent(
                        ChooseRoleActivity.this,
                        ReceiverDashboardActivity.class));

            }

            finish();
            return;

        }

        RegisterRequest request = new RegisterRequest(

                name,
                email,
                phone,
                password,
                role

        );

        RetrofitClient.getApi()

                .registerUser(request)

                .enqueue(new retrofit2.Callback<Map<String, Object>>() {

                    @Override
                    public void onResponse(
                            retrofit2.Call<Map<String, Object>> call,
                            retrofit2.Response<Map<String, Object>> response) {

                        if (response.isSuccessful()) {

                            Map<String, Object> body = response.body();

                            boolean success =
                                    (Boolean) body.get("success");

                            if (success) {

                                Toast.makeText(
                                        ChooseRoleActivity.this,
                                        "Registration Successful. Please Login",
                                        Toast.LENGTH_SHORT
                                ).show();

                                Intent intent = new Intent(
                                        ChooseRoleActivity.this,
                                        LoginActivity.class
                                );

                                intent.setFlags(
                                        Intent.FLAG_ACTIVITY_NEW_TASK |
                                                Intent.FLAG_ACTIVITY_CLEAR_TASK
                                );

                                startActivity(intent);
                                finish();

                            }
                            else {

                                Toast.makeText(

                                        ChooseRoleActivity.this,

                                        body.get("message").toString(),

                                        Toast.LENGTH_LONG

                                ).show();

                            }

                        }

                    }

                    @Override
                    public void onFailure(
                            retrofit2.Call<Map<String, Object>> call,
                            Throwable t) {

                        Toast.makeText(

                                ChooseRoleActivity.this,

                                t.getMessage(),

                                Toast.LENGTH_LONG

                        ).show();

                    }

                });

    }

}