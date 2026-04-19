package com.example.supermarket.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.supermarket.R;
import com.example.supermarket.models.Product;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class AdminProductAdapter extends RecyclerView.Adapter<AdminProductAdapter.VH> {
    public interface ProductActionListener {
        void onAction(Product product);
    }

    private final Context context;
    private final List<Product> products;
    private final ProductActionListener editListener;
    private final ProductActionListener deleteListener;

    public AdminProductAdapter(Context context, List<Product> products, ProductActionListener editListener, ProductActionListener deleteListener) {
        this.context = context;
        this.products = products;
        this.editListener = editListener;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(context).inflate(R.layout.item_admin_product, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Product product = products.get(position);
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        holder.tvTitle.setText(product.getName());
        holder.tvSubtitle.setText(product.getCategory() + " • Tồn: " + product.getStock());
        holder.tvPrice.setText(nf.format(product.getPrice()) + "đ/" + product.getUnit());
        holder.btnEdit.setOnClickListener(v -> editListener.onAction(product));
        holder.btnDelete.setOnClickListener(v -> deleteListener.onAction(product));
    }

    @Override
    public int getItemCount() { return products.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvTitle, tvSubtitle, tvPrice;
        Button btnEdit, btnDelete;
        VH(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_admin_title);
            tvSubtitle = itemView.findViewById(R.id.tv_admin_subtitle);
            tvPrice = itemView.findViewById(R.id.tv_admin_right);
            btnEdit = itemView.findViewById(R.id.btn_admin_edit);
            btnDelete = itemView.findViewById(R.id.btn_admin_delete);
        }
    }
}
