package com.bloodlink.app.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bloodlink.app.R;
import com.bloodlink.app.activities.DonorDetailsActivity;
import com.bloodlink.app.model.DonorModel;

import java.util.List;

public class DonorAdapter extends RecyclerView.Adapter<DonorAdapter.ViewHolder> {

    private final List<DonorModel> donorList;

    public DonorAdapter(List<DonorModel> donorList) {
        this.donorList = donorList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_donor, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        DonorModel donor = donorList.get(position);

        holder.txtName.setText("Name : " + donor.getName());
        holder.txtBlood.setText(donor.getBloodGroup());
        holder.txtPhone.setText("📞 " + donor.getPhone());
        holder.txtDistrict.setText("📍 " + donor.getDistrict());
        holder.txtAddress.setText("🏠 " + donor.getAddress());

        holder.btnViewDetails.setOnClickListener(v -> {


            Intent intent = new Intent(
                    v.getContext(),
                    DonorDetailsActivity.class
            );

            intent.putExtra("name", donor.getName());
            intent.putExtra("blood", donor.getBloodGroup());
            intent.putExtra("phone", donor.getPhone());
            intent.putExtra("district", donor.getDistrict());
            intent.putExtra("address", donor.getAddress());
            intent.putExtra("userId", donor.getUserId());

            v.getContext().startActivity(intent);

        });

    }

    @Override
    public int getItemCount() {
        return donorList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtName, txtBlood, txtPhone, txtDistrict, txtAddress;
        Button btnViewDetails;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtName = itemView.findViewById(R.id.txtName);
            txtBlood = itemView.findViewById(R.id.txtBlood);
            txtPhone = itemView.findViewById(R.id.txtPhone);
            txtDistrict = itemView.findViewById(R.id.txtDistrict);
            txtAddress = itemView.findViewById(R.id.txtAddress);

            btnViewDetails = itemView.findViewById(R.id.btnViewDetails);
        }
    }
}