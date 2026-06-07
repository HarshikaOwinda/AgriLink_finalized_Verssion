package com.s23010260.agrilink2;

import android.content.Context;
import android.content.Intent;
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

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    Context context;
    ArrayList<Product> productList;
    ArrayList<Product> fullList;

    public ProductAdapter(Context context, ArrayList<Product> productList) {
        this.context = context;
        this.productList = productList;
        this.fullList = new ArrayList<>(productList);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_product, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Product p = productList.get(position);

        holder.name.setText(p.getName());
        holder.price.setText("Rs. " + p.getPrice());
        holder.location.setText(p.getLocation());

        // SAFE IMAGE LOAD
        try {
            if (p.getImage() != null && !p.getImage().isEmpty()) {
                holder.image.setImageURI(Uri.parse(p.getImage()));
            } else {
                holder.image.setImageResource(R.drawable.logo);
            }
        } catch (Exception e) {
            holder.image.setImageResource(R.drawable.logo);
        }

        // BUY = CALL FARMER
        holder.buyBtn.setOnClickListener(v -> {

            String phone = p.getPhone();

            if (phone == null || phone.isEmpty()) {
                Toast.makeText(context,
                        "Farmer phone not available",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + phone));
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public void filter(String text) {

        productList.clear();

        if (text.isEmpty()) {
            productList.addAll(fullList);
        } else {
            for (Product p : fullList) {
                if (p.getName().toLowerCase().contains(text.toLowerCase())) {
                    productList.add(p);
                }
            }
        }

        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView image;
        TextView name, price, location;
        Button buyBtn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            image = itemView.findViewById(R.id.productImage);
            name = itemView.findViewById(R.id.productName);
            price = itemView.findViewById(R.id.productPrice);
            location = itemView.findViewById(R.id.productLocation);

            // FIXED ID (IMPORTANT)
            buyBtn = itemView.findViewById(R.id.viewBtn);
        }
    }
}