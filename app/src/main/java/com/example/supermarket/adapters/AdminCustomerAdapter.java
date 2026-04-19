package com.example.supermarket.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.supermarket.R;
import com.example.supermarket.models.Customer;
import com.example.supermarket.repositories.StoreRepository;

import java.util.List;

public class AdminCustomerAdapter extends RecyclerView.Adapter<AdminCustomerAdapter.VH> {
    private final Context context;
    private final List<Customer> customers;

    public AdminCustomerAdapter(Context context, List<Customer> customers) {
        this.context = context;
        this.customers = customers;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(context).inflate(R.layout.item_admin_customer, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Customer customer = customers.get(position);
        holder.tvTitle.setText(customer.getFullName());
        holder.tvSubtitle.setText(customer.getPhone() + " • " + customer.getEmail());
        holder.tvState.setText(customer.isActive() ? "Đang hoạt động" : "Đã khóa");
        holder.btnToggle.setText(customer.isActive() ? "Khóa" : "Mở khóa");
        holder.btnToggle.setOnClickListener(v -> {
            boolean newActive = !customer.isActive();
            customer.setActive(newActive);
            StoreRepository.getInstance(context).setCustomerActive(customer.getId(), newActive);
            notifyItemChanged(position);
            Toast.makeText(context, newActive ? "Đã mở khóa tài khoản" : "Đã khóa tài khoản", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() { return customers.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvTitle, tvSubtitle, tvState;
        Button btnToggle;
        VH(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_admin_title);
            tvSubtitle = itemView.findViewById(R.id.tv_admin_subtitle);
            tvState = itemView.findViewById(R.id.tv_admin_right);
            btnToggle = itemView.findViewById(R.id.btn_toggle_customer);
        }
    }
}
