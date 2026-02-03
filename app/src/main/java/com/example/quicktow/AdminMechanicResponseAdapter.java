package com.example.quicktow;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdminMechanicResponseAdapter extends RecyclerView.Adapter<AdminMechanicResponseAdapter.AdminMechanicResponseViewHolder> {

    private Context mCtx;
    private List<MechanicResponse> responseList;

    public AdminMechanicResponseAdapter(Context mCtx, List<MechanicResponse> responseList) {
        this.mCtx = mCtx;
        this.responseList = responseList;
    }

    @NonNull
    @Override
    public AdminMechanicResponseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mCtx).inflate(R.layout.admin_mechanic_response_item, parent, false);
        return new AdminMechanicResponseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdminMechanicResponseViewHolder holder, int position) {
        MechanicResponse response = responseList.get(position);

        holder.userNameTextView.setText("User Name: " + "Hardcoded Name"); // Replace with actual data
        holder.complaintTitleTextView.setText("Complaint Title: " + response.getComplaintTitle());
        holder.complaintDetailsTextView.setText("Complaint Details: " + response.getComplaintDescription());
        holder.contactNumberTextView.setText("Contact Number: " + "Hardcoded Number"); // Replace with actual data
        holder.locationTextView.setText("Location: " + "Hardcoded Location"); // Replace with actual data
        holder.estimatedCostTextView.setText("Estimated Cost: " + response.getEstimatedCost());
        holder.additionalNotesTextView.setText("Additional Notes: " + "Hardcoded Notes"); // Replace with actual data
        holder.statusTextView.setText("Status: " + response.getStatus());
    }

    @Override
    public int getItemCount() {
        return responseList.size();
    }

    class AdminMechanicResponseViewHolder extends RecyclerView.ViewHolder {
        TextView userNameTextView, complaintTitleTextView, complaintDetailsTextView, contactNumberTextView, locationTextView, estimatedCostTextView, additionalNotesTextView, statusTextView;

        public AdminMechanicResponseViewHolder(@NonNull View itemView) {
            super(itemView);
            userNameTextView = itemView.findViewById(R.id.user_name_textview);
            complaintTitleTextView = itemView.findViewById(R.id.complaint_title_textview);
            complaintDetailsTextView = itemView.findViewById(R.id.complaint_details_textview);
            contactNumberTextView = itemView.findViewById(R.id.contact_number_textview);
            locationTextView = itemView.findViewById(R.id.location_textview);
            estimatedCostTextView = itemView.findViewById(R.id.estimated_cost_textview);
            additionalNotesTextView = itemView.findViewById(R.id.additional_notes_textview);
            statusTextView = itemView.findViewById(R.id.status_textview);
        }
    }
}
