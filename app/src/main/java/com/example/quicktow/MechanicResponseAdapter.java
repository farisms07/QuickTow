package com.example.quicktow;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MechanicResponseAdapter extends RecyclerView.Adapter<MechanicResponseAdapter.MechanicResponseViewHolder> {

    private Context mCtx;
    private List<MechanicResponse> responseList;
    private SQLiteDatabase mDatabase;

    public MechanicResponseAdapter(Context mCtx, List<MechanicResponse> responseList, SQLiteDatabase mDatabase) {
        this.mCtx = mCtx;
        this.responseList = responseList;
        this.mDatabase = mDatabase;
    }

    @NonNull
    @Override
    public MechanicResponseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mCtx).inflate(R.layout.mechanic_response_item, parent, false);
        return new MechanicResponseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MechanicResponseViewHolder holder, int position) {
        MechanicResponse response = responseList.get(position);

        holder.mechanicNameTextView.setText("Mechanic Name: " + response.getMechanicName());
        holder.complaintTitleTextView.setText("Complaint Title: " + response.getComplaintTitle());
        holder.complaintDescriptionTextView.setText("Complaint Description: " + response.getComplaintDescription());
        holder.estimatedCostTextView.setText("Estimated Cost: " + response.getEstimatedCost());

        holder.approveButton.setOnClickListener(v -> {
            updateStatus(response.getId(), "Approved");
            removeItem(position);
        });

        holder.declineButton.setOnClickListener(v -> {
            updateStatus(response.getId(), "Declined");
            removeItem(position);
        });
    }

    @Override
    public int getItemCount() {
        return responseList.size();
    }

    class MechanicResponseViewHolder extends RecyclerView.ViewHolder {
        TextView mechanicNameTextView, complaintTitleTextView, complaintDescriptionTextView, estimatedCostTextView;
        Button approveButton, declineButton;

        public MechanicResponseViewHolder(@NonNull View itemView) {
            super(itemView);
            mechanicNameTextView = itemView.findViewById(R.id.mechanic_name_textview);
            complaintTitleTextView = itemView.findViewById(R.id.complaint_title_textview);
            complaintDescriptionTextView = itemView.findViewById(R.id.complaint_description_textview);
            estimatedCostTextView = itemView.findViewById(R.id.estimated_cost_textview);
            approveButton = itemView.findViewById(R.id.approve_button);
            declineButton = itemView.findViewById(R.id.decline_button);
        }
    }

    private void updateStatus(int id, String status) {
        String sql = "UPDATE UserRequestDB SET status = ? WHERE id = ?;";
        mDatabase.execSQL(sql, new String[]{status, String.valueOf(id)});
        Toast.makeText(mCtx, "Response " + status, Toast.LENGTH_SHORT).show();
    }

    private void removeItem(int position) {
        responseList.remove(position);
        notifyItemRemoved(position);
        notifyItemRangeChanged(position, responseList.size());
    }
}
