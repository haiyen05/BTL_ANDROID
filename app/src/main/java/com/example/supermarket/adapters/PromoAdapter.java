package com.example.supermarket.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.supermarket.R;
import com.example.supermarket.models.PromoCode;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class PromoAdapter extends RecyclerView.Adapter<PromoAdapter.PromoViewHolder> {
    public interface OnPromoClickListener {
        void onPromoClick(PromoCode promoCode);
    }

    private final Context context;
    private final List<PromoCode> promos;
    private final double subtotal;
    private final OnPromoClickListener listener;

    public PromoAdapter(Context context, List<PromoCode> promos, double subtotal, OnPromoClickListener listener) {
        this.context = context;
        this.promos = promos;
        this.subtotal = subtotal;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PromoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new PromoViewHolder(LayoutInflater.from(context).inflate(R.layout.item_promo, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull PromoViewHolder holder, int position) {
        PromoCode promo = promos.get(position);
        boolean enabled = promo.isActive() && subtotal >= promo.getMinOrderAmount();
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        holder.tvCode.setText(promo.getCode());
        holder.tvDesc.setText(promo.getDescription());
        holder.tvRule.setText("Đơn tối thiểu " + nf.format(promo.getMinOrderAmount()) + "đ");
        holder.itemView.setAlpha(enabled ? 1f : 0.45f);
        holder.tvStatus.setText(enabled ? "Áp dụng được" : "Không đủ điều kiện");
        holder.itemView.setOnClickListener(v -> {
            if (enabled && listener != null) listener.onPromoClick(promo);
        });
    }

    @Override
    public int getItemCount() { return promos.size(); }

    static class PromoViewHolder extends RecyclerView.ViewHolder {
        TextView tvCode, tvDesc, tvRule, tvStatus;
        PromoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCode = itemView.findViewById(R.id.tv_promo_code);
            tvDesc = itemView.findViewById(R.id.tv_promo_desc);
            tvRule = itemView.findViewById(R.id.tv_promo_rule);
            tvStatus = itemView.findViewById(R.id.tv_promo_status);
        }
    }
}
