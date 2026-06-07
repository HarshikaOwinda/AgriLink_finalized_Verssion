package com.s23010260.agrilink2;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdminPostAdapter extends RecyclerView.Adapter<AdminPostAdapter.ViewHolder> {

    Context context;
    ArrayList<Product> list;
    DatabaseHelper db;

    public AdminPostAdapter(Context context, ArrayList<Product> list) {
        this.context = context;
        this.list = list;
        this.db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_admin_post, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {

        Product p = list.get(position);

        h.name.setText(p.getName());
        h.price.setText("Rs. " + p.getPrice());

        if (p.getImage() != null && !p.getImage().isEmpty()) {
            h.image.setImageURI(Uri.parse(p.getImage()));
        } else {
            h.image.setImageResource(R.drawable.logo);
        }

        // ONLY DELETE (NO APPROVE SYSTEM)
        h.deleteBtn.setOnClickListener(v -> {

            boolean deleted = db.deletePost(p.getId());

            if (deleted) {
                list.remove(position);
                notifyItemRemoved(position);
                Toast.makeText(context, "Post deleted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context, "Delete failed", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView image;
        TextView name, price;
        Button deleteBtn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            image = itemView.findViewById(R.id.postImage);
            name = itemView.findViewById(R.id.postName);
            price = itemView.findViewById(R.id.postPrice);

            deleteBtn = itemView.findViewById(R.id.btnDelete);
        }
    }
}