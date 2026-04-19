package com.example.supermarket.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.supermarket.R;
import com.example.supermarket.activities.OrderDetailActivity;
import com.example.supermarket.models.Order;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private Context context;
    private List<Order> orders;

    public OrderAdapter(Context context, List<Order> orders) {
        this.context = context;
        this.orders = orders;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orders.get(position);
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());

        holder.tvOrderId.setText("Đơn hàng #" + order.getId());
        holder.tvOrderDate.setText(sdf.format(order.getOrderDate()));
        holder.tvOrderTotal.setText(nf.format(order.getTotalAmount()) + "đ");
        holder.tvOrderStatus.setText(order.getStatus());
        holder.tvItemCount.setText(order.getItemCount() + " sản phẩm • KM: " + (order.getAppliedPromoCode().isEmpty() ? "Không có" : order.getAppliedPromoCode()));
        holder.tvCustomerName.setText(order.getCustomerName());

        switch (order.getStatus()) {
            case "Chờ xác nhận":
                holder.tvOrderStatus.setTextColor(context.getResources().getColor(R.color.status_processing));
                break;
            case "Đang giao":
                holder.tvOrderStatus.setTextColor(context.getResources().getColor(R.color.status_delivering));
                break;
            case "Đã giao":
                holder.tvOrderStatus.setTextColor(context.getResources().getColor(R.color.status_delivered));
                break;
            default:
                holder.tvOrderStatus.setTextColor(context.getResources().getColor(R.color.status_cancelled));
                break;
        }

        holder.cardOrder.setOnClickListener(v -> {
            Intent intent = new Intent(context, OrderDetailActivity.class);
            intent.putExtra("ORDER_INDEX", position);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return orders.size();
    }

    static class OrderViewHolder extends RecyclerView.ViewHolder {
        CardView cardOrder;
        TextView tvOrderId, tvOrderDate, tvOrderTotal, tvOrderStatus, tvItemCount, tvCustomerName;

        OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            cardOrder = itemView.findViewById(R.id.card_order);
            tvOrderId = itemView.findViewById(R.id.tv_order_id);
            tvOrderDate = itemView.findViewById(R.id.tv_order_date);
            tvOrderTotal = itemView.findViewById(R.id.tv_order_total);
            tvOrderStatus = itemView.findViewById(R.id.tv_order_status);
            tvItemCount = itemView.findViewById(R.id.tv_item_count);
            tvCustomerName = itemView.findViewById(R.id.tv_customer_name);
        }
    }
}
