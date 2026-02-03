package com.example.quicktow;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

public class MechanicListAdapter extends ArrayAdapter<Mechanic> {

    public MechanicListAdapter(Context context, ArrayList<Mechanic> mechanicList) {
        super(context, 0, mechanicList);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.mechanic_list_item, parent, false);
        }

        Mechanic mechanic = getItem(position);

        TextView mechanicName = convertView.findViewById(R.id.mechanic_name);
        TextView shopName = convertView.findViewById(R.id.shop_name);
        TextView phoneNumber = convertView.findViewById(R.id.phone_number);
        TextView address = convertView.findViewById(R.id.address);
        LinearLayout phoneContainer = convertView.findViewById(R.id.phone_container);

        if (mechanic != null) {
            mechanicName.setText(mechanic.getName());
            shopName.setText(mechanic.getShopName());
            phoneNumber.setText(mechanic.getPhoneNumber());
            address.setText(mechanic.getAddress());

            phoneContainer.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + mechanic.getPhoneNumber()));
                getContext().startActivity(intent);
            });
        }

        return convertView;
    }
}
