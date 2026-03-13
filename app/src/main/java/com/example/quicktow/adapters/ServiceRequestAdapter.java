package com.example.quicktow.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quicktow.R;
import com.example.quicktow.models.ServiceRequest;

import java.util.List;

public class ServiceRequestAdapter extends RecyclerView.Adapter<ServiceRequestAdapter.ServiceRequestViewHolder> {

    private List<ServiceRequest> requestList;
    private OnRequestInteractionListener listener;

    public interface OnRequestInteractionListener {
        void onAccept(ServiceRequest request);
        void onDecline(ServiceRequest request);
    }

    public ServiceRequestAdapter(List<ServiceRequest> requestList, OnRequestInteractionListener listener) {
        this.requestList = requestList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ServiceRequestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.request_item, parent, false);
        return new ServiceRequestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServiceRequestViewHolder holder, int position) {
        ServiceRequest request = requestList.get(position);
        holder.locationTextView.setText(request.location);
        holder.vehicleTypeTextView.setText(request.vehicleType);
        holder.issueTextView.setText(request.issue);

        holder.acceptButton.setOnClickListener(v -> listener.onAccept(request));
        holder.declineButton.setOnClickListener(v -> listener.onDecline(request));
    }

    @Override
    public int getItemCount() {
        return requestList.size();
    }

    public static class ServiceRequestViewHolder extends RecyclerView.ViewHolder {
        TextView locationTextView, vehicleTypeTextView, issueTextView;
        Button acceptButton, declineButton;

        public ServiceRequestViewHolder(@NonNull View itemView) {
            super(itemView);
            locationTextView = itemView.findViewById(R.id.location);
            vehicleTypeTextView = itemView.findViewById(R.id.vehicle_type);
            issueTextView = itemView.findViewById(R.id.issue);
            acceptButton = itemView.findViewById(R.id.accept_button);
            declineButton = itemView.findViewById(R.id.decline_button);
        }
    }
}
