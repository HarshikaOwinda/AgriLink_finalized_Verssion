package com.s23010260.agrilink2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CropTipAdapter extends RecyclerView.Adapter<CropTipAdapter.ViewHolder> {

    Context context;
    ArrayList<CropTip> cropTips;
    DatabaseHelper db;

    public CropTipAdapter(Context context, ArrayList<CropTip> cropTips) {
        this.context = context;
        this.cropTips = cropTips;
        db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_crop_tip, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        CropTip tip = cropTips.get(position);

        holder.title.setText(tip.getTitle());
        holder.description.setText(tip.getDescription());

        holder.btnDelete.setOnClickListener(v -> {

            db.deleteCropTip(tip.getId());

            cropTips.remove(position);

            notifyItemRemoved(position);
            notifyItemRangeChanged(position, cropTips.size());

            Toast.makeText(
                    context,
                    "Crop Tip Deleted",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    @Override
    public int getItemCount() {
        return cropTips.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView title, description;
        Button btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.tipTitle);
            description = itemView.findViewById(R.id.tipDescription);
            btnDelete = itemView.findViewById(R.id.btnDeleteTip);
        }
    }
}