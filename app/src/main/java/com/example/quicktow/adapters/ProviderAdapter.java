package com.example.quicktow.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quicktow.R;
import com.example.quicktow.models.ServiceProvider;

import java.util.List;

public class ProviderAdapter extends RecyclerView.Adapter<ProviderAdapter.ProviderViewHolder> {

    private List<ServiceProvider> providerList;

    public ProviderAdapter(List<ServiceProvider> providerList) {
        this.providerList = providerList;
    }

    @NonNull
    @Override
    public ProviderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.provider_item, parent, false);
        return new ProviderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProviderViewHolder holder, int position) {
        ServiceProvider provider = providerList.get(position);
        holder.providerNameTextView.setText(provider.name);
        holder.providerEmailTextView.setText(provider.email);
        holder.providerPhoneTextView.setText(provider.phone);
    }

    @Override
    public int getItemCount() {
        return providerList.size();
    }

    public static class ProviderViewHolder extends RecyclerView.ViewHolder {
        TextView providerNameTextView, providerEmailTextView, providerPhoneTextView;

        public ProviderViewHolder(@NonNull View itemView) {
            super(itemView);
            providerNameTextView = itemView.findViewById(R.id.provider_name);
            providerEmailTextView = itemView.findViewById(R.id.provider_email);
            providerPhoneTextView = itemView.findViewById(R.id.provider_phone);
        }
    }
}
