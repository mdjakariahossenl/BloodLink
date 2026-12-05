package com.bloodlink.app.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bloodlink.app.R;
import com.bloodlink.app.model.RequestHistoryModel;

import java.util.List;

public class RequestHistoryAdapter extends RecyclerView.Adapter<RequestHistoryAdapter.ViewHolder> {

    private final List<RequestHistoryModel> list;


    public RequestHistoryAdapter(List<RequestHistoryModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_request_history, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        RequestHistoryModel model = list.get(position);

        holder.txtName.setText("👤 Donor : " + model.getName());
        holder.txtBlood.setText("🩸 Blood Group : " + model.getBloodGroup());
        holder.txtPhone.setText("📞 Phone : " + model.getPhone());
        holder.txtDistrict.setText("📍 District : " + model.getDistrict());
        holder.btnCall.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:" + model.getPhone())
            );

            v.getContext().startActivity(intent);

        });

        String status = model.getStatus();

        holder.txtStatus.setText("Status : " + status);

        if (status.equalsIgnoreCase("Pending")) {

            holder.txtStatus.setTextColor(Color.parseColor("#FF9800"));

        } else if (status.equalsIgnoreCase("Accepted")) {

            holder.txtStatus.setTextColor(Color.parseColor("#4CAF50"));

        } else {

            holder.txtStatus.setTextColor(Color.parseColor("#F44336"));

        }
        holder.btnCall.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:" + model.getPhone())
            );

            v.getContext().startActivity(intent);

        });

        if(status.equalsIgnoreCase("Accepted")){

            holder.btnCall.setVisibility(View.VISIBLE);

        }else{

            holder.btnCall.setVisibility(View.GONE);

        }

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtName, txtBlood, txtPhone, txtDistrict, txtStatus;

        Button btnCall;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtName = itemView.findViewById(R.id.txtName);
            txtBlood = itemView.findViewById(R.id.txtBlood);
            txtPhone = itemView.findViewById(R.id.txtPhone);
            txtDistrict = itemView.findViewById(R.id.txtDistrict);
            txtStatus = itemView.findViewById(R.id.txtStatus);
            btnCall = itemView.findViewById(R.id.btnCall);
        }
    }
}