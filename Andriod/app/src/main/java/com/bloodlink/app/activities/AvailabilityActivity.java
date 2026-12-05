package com.bloodlink.app.activities;

import android.os.Bundle;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bloodlink.app.R;
import com.bloodlink.app.network.RetrofitClient;
import com.bloodlink.app.session.SessionManager;

import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AvailabilityActivity extends AppCompatActivity {

    Switch switchAvailability;



    SessionManager sessionManager;
    private boolean firstLoad = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_availability);

        switchAvailability = findViewById(R.id.switchAvailability);

        sessionManager = new SessionManager(this);


        loadAvailability();

        switchAvailability.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if(firstLoad){
                return;
            }

            int available = isChecked ? 1 : 0;

            RetrofitClient.getApi()

                    .updateAvailability(
                            sessionManager.getUserId(),
                            available
                    )

                    .enqueue(new Callback<Map<String, Object>>() {

                        @Override
                        public void onResponse(Call<Map<String, Object>> call,
                                               Response<Map<String, Object>> response) {

                            Toast.makeText(
                                    AvailabilityActivity.this,
                                    "Availability Updated",
                                    Toast.LENGTH_SHORT
                            ).show();

                        }

                        @Override
                        public void onFailure(Call<Map<String, Object>> call,
                                              Throwable t) {

                            Toast.makeText(
                                    AvailabilityActivity.this,
                                    t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();

                        }

                    });

        });

    }

    private void loadAvailability() {

        RetrofitClient.getApi()

                .getBlood(sessionManager.getUserId())

                .enqueue(new Callback<Map<String, Object>>() {

                    @Override
                    public void onResponse(Call<Map<String, Object>> call,
                                           Response<Map<String, Object>> response) {

                        if(response.isSuccessful() && response.body()!=null){

                            Object value = response.body().get("available");

                            if(value!=null){

                                int available =
                                        ((Number)value).intValue();

                                switchAvailability.setChecked(
                                        available==1
                                );
                                firstLoad = false;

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