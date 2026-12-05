package com.bloodlink.app.activities;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bloodlink.app.R;
import com.bloodlink.app.adapter.RequestAdapter;
import com.bloodlink.app.model.RequestModel;
import com.bloodlink.app.network.RetrofitClient;
import com.bloodlink.app.session.SessionManager;

import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DonorRequestActivity extends AppCompatActivity
        implements RequestAdapter.OnStatusClickListener {

    RecyclerView recyclerView;

    RequestAdapter adapter;

    SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donor_request);

        recyclerView = findViewById(R.id.recyclerRequests);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        sessionManager = new SessionManager(this);

        loadRequests();
    }

    private void loadRequests() {


        RetrofitClient.getApi()

                .getDonorRequests(sessionManager.getUserId())

                .enqueue(new Callback<List<RequestModel>>() {

                    @Override
                    public void onResponse(Call<List<RequestModel>> call,
                                           Response<List<RequestModel>> response) {

                        if(response.isSuccessful() && response.body()!=null){
                            Toast.makeText(
                                    DonorRequestActivity.this,
                                    "Total Request = " + response.body().size(),
                                    Toast.LENGTH_LONG
                            ).show();

                            adapter = new RequestAdapter(
                                    DonorRequestActivity.this,
                                    response.body(),
                                    DonorRequestActivity.this
                            );

                            recyclerView.setAdapter(adapter);

                            if(response.body().isEmpty()){

                                Toast.makeText(
                                        DonorRequestActivity.this,
                                        "No Request Found",
                                        Toast.LENGTH_SHORT
                                ).show();

                            }

                        }else{

                            Toast.makeText(
                                    DonorRequestActivity.this,
                                    "Failed to Load Requests",
                                    Toast.LENGTH_SHORT
                            ).show();

                        }


                    }

                    @Override
                    public void onFailure(Call<List<RequestModel>> call,
                                          Throwable t) {

                        Toast.makeText(
                                DonorRequestActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

    @Override
    public void onAccept(int requestId) {

        RetrofitClient.getApi()

                .acceptRequest(requestId)

                .enqueue(new Callback<Map<String,Object>>() {

                    @Override
                    public void onResponse(Call<Map<String,Object>> call,
                                           Response<Map<String,Object>> response) {

                        if(response.isSuccessful()
                                && response.body()!=null
                                && Boolean.TRUE.equals(response.body().get("success"))){

                            Toast.makeText(
                                    DonorRequestActivity.this,
                                    "Request Accepted",
                                    Toast.LENGTH_SHORT
                            ).show();

                            loadRequests();

                        }

                    }

                    @Override
                    public void onFailure(Call<Map<String,Object>> call,
                                          Throwable t) {

                        Toast.makeText(
                                DonorRequestActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

    @Override
    public void onReject(int requestId) {

        RetrofitClient.getApi()

                .rejectRequest(requestId)

                .enqueue(new Callback<Map<String,Object>>() {

                    @Override
                    public void onResponse(Call<Map<String,Object>> call,
                                           Response<Map<String,Object>> response) {

                        if(response.isSuccessful()
                                && response.body()!=null
                                && Boolean.TRUE.equals(response.body().get("success"))){

                            Toast.makeText(
                                    DonorRequestActivity.this,
                                    "Request Rejected",
                                    Toast.LENGTH_SHORT
                            ).show();

                            loadRequests();

                        }

                    }

                    @Override
                    public void onFailure(Call<Map<String,Object>> call,
                                          Throwable t) {

                        Toast.makeText(
                                DonorRequestActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

}