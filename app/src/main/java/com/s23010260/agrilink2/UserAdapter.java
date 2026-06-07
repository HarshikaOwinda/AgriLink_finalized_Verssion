package com.s23010260.agrilink2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.ViewHolder> {

    Context context;
    ArrayList<User> userList;

    public UserAdapter(Context context, ArrayList<User> userList) {
        this.context = context;
        this.userList = userList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 30, 40, 30);

        TextView roleText = new TextView(context);
        TextView emailText = new TextView(context);
        Button deleteBtn = new Button(context);

        deleteBtn.setText("Delete");
        deleteBtn.setBackgroundColor(0xFFE53935);
        deleteBtn.setTextColor(0xFFFFFFFF);

        layout.addView(roleText);
        layout.addView(emailText);
        layout.addView(deleteBtn);

        return new ViewHolder(layout, roleText, emailText, deleteBtn);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        User u = userList.get(position);

        String roleLabel;

        if (u.getRole().equalsIgnoreCase("farmer")) {
            roleLabel = "👨‍🌾 Farmer";
        } else if (u.getRole().equalsIgnoreCase("buyer")) {
            roleLabel = "🛒 Buyer";
        } else {
            roleLabel = "🛠 Admin";
        }

        holder.roleText.setText(roleLabel);
        holder.emailText.setText(u.getEmail());

        holder.deleteBtn.setOnClickListener(v -> {

            DatabaseHelper db = new DatabaseHelper(context);
            db.deleteUser(u.getId());

            userList.remove(position);
            notifyItemRemoved(position);

            Toast.makeText(context, "User deleted", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView roleText, emailText;
        Button deleteBtn;

        public ViewHolder(@NonNull View itemView,
                          TextView roleText,
                          TextView emailText,
                          Button deleteBtn) {
            super(itemView);

            this.roleText = roleText;
            this.emailText = emailText;
            this.deleteBtn = deleteBtn;
        }
    }
}