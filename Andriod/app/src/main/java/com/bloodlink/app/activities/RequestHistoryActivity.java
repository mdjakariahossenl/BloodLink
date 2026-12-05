package com.bloodlink.app.activities;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bloodlink.app.R;
import com.bloodlink.app.adapter.RequestHistoryAdapter;
import com.bloodlink.app.model.RequestHistoryModel;
import com.bloodlink.app.network.RetrofitClient;
import com.bloodlink.app.session.SessionManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RequestHistoryActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    SessionManager sessionManager;

    List<RequestHistoryModel> list = new ArrayList<>();

    RequestHistoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_history);

        recyclerView = findViewById(R.id.recyclerHistory);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        sessionManager = new SessionManager(this);

        adapter = new RequestHistoryAdapter(list);

        recyclerView.setAdapter(adapter);

        loadHistory();

    }

    private void loadHistory() {

        RetrofitClient.getApi()
                .getRequestHistory(sessionManager.getUserId())
                .enqueue(new Callback<List<RequestHistoryModel>>() {

                    @Override
                    public void onResponse(Call<List<RequestHistoryModel>> call,
                                           Response<List<RequestHistoryModel>> response) {

                        if (response.isSuccessful() && response.body() != null) {

                            list.clear();
                            list.addAll(response.body());

                            adapter.notifyDataSetChanged();

                            if (list.isEmpty()) {
                                Toast.makeText(
                                        RequestHistoryActivity.this,
                                        "No History Found",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }

                        } else {

                            Toast.makeText(
                                    RequestHistoryActivity.this,
                                    "Failed",
                                    Toast.LENGTH_SHORT
                            ).show();

                        }

                    }

                    @Override
                    public void onFailure(Call<List<RequestHistoryModel>> call,
                                          Throwable t) {

                        Toast.makeText(
                                RequestHistoryActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

}