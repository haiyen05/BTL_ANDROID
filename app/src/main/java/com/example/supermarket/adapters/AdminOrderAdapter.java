package com.example.supermarket.adapters;

import android.content.Context;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.supermarket.R;
import com.example.supermarket.data.AppDbHelper;
import com.example.supermarket.models.Order;

import java.text.NumberFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class AdminOrderAdapter extends RecyclerView.Adapter<AdminOrderAdapter.VH> {
    private final Context context;
    private final List<Order> orders;
    private final List<String> statuses = Arrays.asList("Chờ xác nhận", "Đang giao", "Đã giao", "Đã hủy");

    public AdminOrderAdapter(Context context, List<Order> orders) {
        this.context = context;
        this.orders = orders;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(context).inflate(R.layout.item_admin_order, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Order order = orders.get(position);
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        holder.tvTitle.setText("Đơn #" + order.getId() + " - " + order.getCustomerName());
        holder.tvSubtitle.setText(order.getCustomerPhone() + " • KM: " + (order.getAppliedPromoCode().isEmpty() ? "Không có" : order.getAppliedPromoCode()));
        holder.tvTotal.setText(nf.format(order.getTotalAmount()) + "đ");
        holder.spinner.setAdapter(new ArrayAdapter<String>(context, android.R.layout.simple_spinner_dropdown_item, statuses));
        holder.spinner.setSelection(statuses.indexOf(order.getStatus()));
        holder.btnSave.setOnClickListener(v -> {
            String status = holder.spinner.getSelectedItem().toString();
            order.setStatus(status);
            AppDbHelper.getInstance(context).updateOrderStatus(order.getId(), status);
            Toast.makeText(context, "Đã cập nhật trạng thái", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() { return orders.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvTitle, tvSubtitle, tvTotal;
        Spinner spinner;
        android.widget.Button btnSave;
        VH(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_admin_title);
            tvSubtitle = itemView.findViewById(R.id.tv_admin_subtitle);
            tvTotal = itemView.findViewById(R.id.tv_admin_right);
            spinner = itemView.findViewById(R.id.spinner_order_status);
            btnSave = itemView.findViewById(R.id.btn_save_status);
        }
    }
}
