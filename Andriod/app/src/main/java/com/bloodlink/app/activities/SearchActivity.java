package com.bloodlink.app.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bloodlink.app.R;
import com.bloodlink.app.adapter.DonorAdapter;
import com.bloodlink.app.model.DonorModel;
import com.bloodlink.app.network.RetrofitClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SearchActivity extends AppCompatActivity {

    Spinner spBloodGroup, spDistrict;
    Button btnSearch;
    RecyclerView recyclerView;

    String[] blood = {
            "Select Blood Group",
            "A+","A-","B+","B-",
            "AB+","AB-","O+","O-"
    };

    String[] district = {
            "Select District",
            "Dhaka",
            "Chattogram",
            "Khulna",
            "Rajshahi",
            "Sylhet",
            "Barishal",
            "Rangpur",
            "Mymensingh"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        spBloodGroup = findViewById(R.id.spBloodGroup);
        spDistrict = findViewById(R.id.spDistrict);
        btnSearch = findViewById(R.id.btnSearch);
        recyclerView = findViewById(R.id.recyclerDonor);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        ArrayAdapter<String> bloodAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                blood);

        spBloodGroup.setAdapter(bloodAdapter);

        ArrayAdapter<String> districtAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                district);

        spDistrict.setAdapter(districtAdapter);

        btnSearch.setOnClickListener(v -> {

            if (spBloodGroup.getSelectedItemPosition() == 0) {

                Toast.makeText(this,
                        "Select Blood Group",
                        Toast.LENGTH_SHORT).show();

                return;
            }

            if (spDistrict.getSelectedItemPosition() == 0) {

                Toast.makeText(this,
                        "Select District",
                        Toast.LENGTH_SHORT).show();

                return;
            }

            searchDonor();

        });

    }

    private void searchDonor() {

        RetrofitClient.getApi()

                .searchDonor(

                        spBloodGroup.getSelectedItem().toString(),

                        spDistrict.getSelectedItem().toString()

                )

                .enqueue(new Callback<List<DonorModel>>() {

                    @Override
                    public void onResponse(Call<List<DonorModel>> call,
                                           Response<List<DonorModel>> response) {

                        if(response.isSuccessful()
                                && response.body()!=null){

                            List<DonorModel> donorList = response.body();

                            recyclerView.setAdapter(
                                    new DonorAdapter(donorList)
                            );

                            if(donorList.isEmpty()){

                                Toast.makeText(
                                        SearchActivity.this,
                                        "No Donor Found",
                                        Toast.LENGTH_SHORT
                                ).show();

                            }

                        }

                    }

                    @Override
                    public void onFailure(Call<List<DonorModel>> call,
                                          Throwable t) {

                        Toast.makeText(
                                SearchActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

}