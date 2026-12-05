package com.bloodlink.app.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bloodlink.app.R;
import com.bloodlink.app.model.RequestModel;

import java.util.List;

public class RequestAdapter extends RecyclerView.Adapter<RequestAdapter.ViewHolder> {

    public interface OnStatusClickListener {

        void onAccept(int requestId);

        void onReject(int requestId);

    }

    private final Context context;
    private final List<RequestModel> requestList;
    private final OnStatusClickListener listener;

    public RequestAdapter(Context context,
                          List<RequestModel> requestList,
                          OnStatusClickListener listener) {

        this.context = context;
        this.requestList = requestList;
        this.listener = listener;

    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent,
                                         int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_request, parent, false);

        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,
                                 int position) {

        RequestModel model = requestList.get(position);

        holder.txtName.setText("👤 " + model.getName());
        holder.txtPhone.setText("📞 " + model.getPhone());
        holder.txtStatus.setText(model.getStatus());

        // Status Color
        if (model.getStatus().equalsIgnoreCase("Accepted")) {

            holder.txtStatus.setTextColor(Color.parseColor("#2E7D32"));

        } else if (model.getStatus().equalsIgnoreCase("Rejected")) {

            holder.txtStatus.setTextColor(Color.parseColor("#D32F2F"));

        } else {

            holder.txtStatus.setTextColor(Color.parseColor("#F9A825"));

        }

        // Pending হলে Accept/Reject দেখাবে
        if (model.getStatus().equalsIgnoreCase("Pending")) {

            holder.btnAccept.setVisibility(View.VISIBLE);
            holder.btnReject.setVisibility(View.VISIBLE);

        } else {

            holder.btnAccept.setVisibility(View.GONE);
            holder.btnReject.setVisibility(View.GONE);

        }

        // Call Button
        holder.btnCall.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + model.getPhone()));
            context.startActivity(intent);

        });

        holder.btnAccept.setOnClickListener(v ->
                listener.onAccept(model.getRequestId()));

        holder.btnReject.setOnClickListener(v ->
                listener.onReject(model.getRequestId()));

    }

    @Override
    public int getItemCount() {
        return requestList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtName, txtPhone, txtStatus;

        Button btnCall;
        Button btnAccept;
        Button btnReject;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtName = itemView.findViewById(R.id.txtName);
            txtPhone = itemView.findViewById(R.id.txtPhone);
            txtStatus = itemView.findViewById(R.id.txtStatus);

            btnCall = itemView.findViewById(R.id.btnCall);
            btnAccept = itemView.findViewById(R.id.btnAccept);
            btnReject = itemView.findViewById(R.id.btnReject);
        }
    }
}