package com.bloodlink.app.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bloodlink.app.R;
import com.bloodlink.app.model.BloodRequest;
import com.bloodlink.app.network.RetrofitClient;
import com.bloodlink.app.session.SessionManager;

import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BloodInfoActivity extends AppCompatActivity {

    Spinner spBloodGroup, spDistrict;
    EditText etPhone, etAddress;
    CheckBox chkAvailable;
    Button btnSaveBlood;

    SessionManager sessionManager;

    String[] bloodGroups = {
            "Select Blood Group",
            "A+","A-","B+","B-",
            "AB+","AB-","O+","O-"
    };

    String[] districts = {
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
        setContentView(R.layout.activity_blood_info);

        sessionManager = new SessionManager(this);

        spBloodGroup = findViewById(R.id.spBloodGroup);
        spDistrict = findViewById(R.id.spDistrict);
        etPhone = findViewById(R.id.etPhone);
        etAddress = findViewById(R.id.etAddress);
        chkAvailable = findViewById(R.id.chkAvailable);
        btnSaveBlood = findViewById(R.id.btnSaveBlood);

        ArrayAdapter<String> bloodAdapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_dropdown_item,
                        bloodGroups);

        spBloodGroup.setAdapter(bloodAdapter);

        ArrayAdapter<String> districtAdapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_dropdown_item,
                        districts);

        spDistrict.setAdapter(districtAdapter);

        loadBloodInfo();

        btnSaveBlood.setOnClickListener(v -> saveBloodInfo());
    }

    private void saveBloodInfo() {


        if (spBloodGroup.getSelectedItemPosition() == 0) {
            Toast.makeText(this,"Select Blood Group",Toast.LENGTH_SHORT).show();
            return;
        }

        if (spDistrict.getSelectedItemPosition() == 0) {
            Toast.makeText(this,"Select District",Toast.LENGTH_SHORT).show();
            return;
        }

        String phone = etPhone.getText().toString().trim();
        String address = etAddress.getText().toString().trim();

        if (phone.isEmpty()) {
            etPhone.setError("Enter Phone");
            return;
        }

        if (address.isEmpty()) {
            etAddress.setError("Enter Address");
            return;
        }

        BloodRequest request = new BloodRequest(

                sessionManager.getUserId(),

                spBloodGroup.getSelectedItem().toString(),

                phone,

                spDistrict.getSelectedItem().toString(),

                address,

                chkAvailable.isChecked() ? 1 : 0

        );

        RetrofitClient.getApi()
                .saveBlood(request)
                .enqueue(new Callback<Map<String,Object>>() {

                    @Override
                    public void onResponse(Call<Map<String,Object>> call,
                                           Response<Map<String,Object>> response) {

                        if(response.isSuccessful()
                                && response.body()!=null){

                            boolean success =
                                    Boolean.TRUE.equals(response.body().get("success"));

                            if(success){

                                Toast.makeText(
                                        BloodInfoActivity.this,
                                        "Saved Successfully",
                                        Toast.LENGTH_SHORT
                                ).show();
                                finish();

                            }else{

                                Toast.makeText(
                                        BloodInfoActivity.this,
                                        String.valueOf(response.body().get("message")),
                                        Toast.LENGTH_LONG
                                ).show();

                            }

                        }else{

                            Toast.makeText(
                                    BloodInfoActivity.this,
                                    "Server Error",
                                    Toast.LENGTH_SHORT
                            ).show();

                        }

                    }

                    @Override
                    public void onFailure(Call<Map<String,Object>> call,
                                          Throwable t) {

                        Toast.makeText(
                                BloodInfoActivity.this,
                                t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                });

    }

    private void loadBloodInfo() {

        RetrofitClient.getApi()
                .getBlood(sessionManager.getUserId())
                .enqueue(new Callback<Map<String,Object>>() {

                    @Override
                    public void onResponse(Call<Map<String,Object>> call,
                                           Response<Map<String,Object>> response) {

                        if(response.isSuccessful()
                                && response.body()!=null){

                            Map<String,Object> body=response.body();

                            if(!Boolean.TRUE.equals(body.get("success")))
                                return;

                            String bloodGroup=String.valueOf(body.get("bloodGroup"));
                            String phone=String.valueOf(body.get("phone"));
                            String district=String.valueOf(body.get("district"));
                            String address=String.valueOf(body.get("address"));

                            int available=((Number)body.get("available")).intValue();

                            for(int i=0;i<bloodGroups.length;i++){

                                if(bloodGroups[i].equals(bloodGroup)){
                                    spBloodGroup.setSelection(i);
                                    break;
                                }

                            }

                            for(int i=0;i<districts.length;i++){

                                if(districts[i].equals(district)){
                                    spDistrict.setSelection(i);
                                    break;
                                }

                            }

                            etPhone.setText(phone);
                            etAddress.setText(address);
                            chkAvailable.setChecked(available==1);

                        }

                    }

                    @Override
                    public void onFailure(Call<Map<String,Object>> call,
                                          Throwable t) {

                    }

                });

    }

}