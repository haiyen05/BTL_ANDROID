package com.example.supermarket.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.supermarket.R;
import com.example.supermarket.models.CartManager;
import com.example.supermarket.models.Product;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private Context context;
    private List<Product> productList;
    private OnCartChangedListener cartListener;

    public interface OnCartChangedListener {
        void onCartChanged();
    }

    public interface OnProductClickListener {
        void onProductClick(Product product);
    }

    private OnProductClickListener productClickListener;

    public ProductAdapter(Context context, List<Product> productList,
                          OnCartChangedListener cartListener,
                          OnProductClickListener productClickListener) {
        this.context = context;
        this.productList = productList;
        this.cartListener = cartListener;
        this.productClickListener = productClickListener;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.tvName.setText(product.getName());
        holder.tvCategory.setText(product.getCategory() + " • Tồn " + product.getStock());

        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        holder.tvPrice.setText(nf.format(product.getPrice()) + "đ/" + product.getUnit());
        holder.ivProduct.setImageResource(product.getImageResId());

        int qty = CartManager.getInstance().getQuantityInCart(product);
        if (qty > 0) {
            holder.tvQtyBadge.setVisibility(View.VISIBLE);
            holder.tvQtyBadge.setText(String.valueOf(qty));
        } else {
            holder.tvQtyBadge.setVisibility(View.GONE);
        }

        holder.btnAdd.setEnabled(product.getStock() > 0);
        holder.btnAdd.setAlpha(product.getStock() > 0 ? 1f : 0.4f);

        holder.btnAdd.setOnClickListener(v -> {
            if (product.getStock() <= 0) {
                Toast.makeText(context, "Sản phẩm đã hết hàng", Toast.LENGTH_SHORT).show();
                return;
            }
            CartManager.getInstance().addProduct(product);
            notifyItemChanged(position);
            if (cartListener != null) cartListener.onCartChanged();
            Toast.makeText(context, "Đã thêm " + product.getName(), Toast.LENGTH_SHORT).show();
        });

        holder.itemView.setOnClickListener(v -> {
            if (productClickListener != null) productClickListener.onProductClick(product);
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        ImageView ivProduct;
        TextView tvName, tvCategory, tvPrice, tvQtyBadge;
        ImageButton btnAdd;

        ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            ivProduct = itemView.findViewById(R.id.iv_product_image);
            tvName = itemView.findViewById(R.id.tv_product_name);
            tvCategory = itemView.findViewById(R.id.tv_product_category);
            tvPrice = itemView.findViewById(R.id.tv_product_price);
            tvQtyBadge = itemView.findViewById(R.id.tv_qty_badge);
            btnAdd = itemView.findViewById(R.id.btn_add_to_cart);
        }
    }
}
