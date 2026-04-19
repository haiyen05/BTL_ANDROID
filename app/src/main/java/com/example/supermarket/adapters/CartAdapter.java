package com.example.supermarket.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.supermarket.R;
import com.example.supermarket.models.CartItem;
import com.example.supermarket.models.CartManager;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private Context context;
    private List<CartItem> cartItems;
    private OnCartUpdatedListener listener;

    public interface OnCartUpdatedListener {
        void onCartUpdated();
    }

    public CartAdapter(Context context, List<CartItem> cartItems, OnCartUpdatedListener listener) {
        this.context = context;
        this.cartItems = cartItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartItem item = cartItems.get(position);
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));

        holder.tvName.setText(item.getProduct().getName());
        holder.tvUnitPrice.setText(nf.format(item.getProduct().getPrice()) + "đ/" + item.getProduct().getUnit());
        holder.tvQuantity.setText(String.valueOf(item.getQuantity()));
        holder.tvSubtotal.setText(nf.format(item.getTotalPrice()) + "đ");
        holder.ivProduct.setImageResource(item.getProduct().getImageResId());

        holder.btnIncrease.setOnClickListener(v -> {
            CartManager.getInstance().updateQuantity(item.getProduct(), item.getQuantity() + 1);
            notifyItemChanged(position);
            if (listener != null) listener.onCartUpdated();
        });

        holder.btnDecrease.setOnClickListener(v -> {
            int newQty = item.getQuantity() - 1;
            CartManager.getInstance().updateQuantity(item.getProduct(), newQty);
            if (newQty <= 0) {
                cartItems.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, cartItems.size());
            } else {
                notifyItemChanged(position);
            }
            if (listener != null) listener.onCartUpdated();
        });

        holder.btnDelete.setOnClickListener(v -> {
            CartManager.getInstance().removeProduct(item.getProduct());
            cartItems.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, cartItems.size());
            if (listener != null) listener.onCartUpdated();
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    static class CartViewHolder extends RecyclerView.ViewHolder {
        ImageView ivProduct;
        TextView tvName, tvUnitPrice, tvQuantity, tvSubtotal;
        ImageButton btnIncrease, btnDecrease, btnDelete;

        CartViewHolder(@NonNull View itemView) {
            super(itemView);
            ivProduct = itemView.findViewById(R.id.iv_cart_product);
            tvName = itemView.findViewById(R.id.tv_cart_name);
            tvUnitPrice = itemView.findViewById(R.id.tv_cart_unit_price);
            tvQuantity = itemView.findViewById(R.id.tv_cart_quantity);
            tvSubtotal = itemView.findViewById(R.id.tv_cart_subtotal);
            btnIncrease = itemView.findViewById(R.id.btn_increase);
            btnDecrease = itemView.findViewById(R.id.btn_decrease);
            btnDelete = itemView.findViewById(R.id.btn_delete_item);
        }
    }
}
