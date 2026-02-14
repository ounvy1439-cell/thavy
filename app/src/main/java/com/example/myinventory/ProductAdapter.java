package com.example.myinventory;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private List<Product> productList;
    private OnItemClickListener listener;

    public ProductAdapter(List<Product> productList) {
    }

    // 1. បង្កើត Interface សម្រាប់ចាប់ព្រឹត្តិការណ៍ចុច (Click Event)
    public interface OnItemClickListener {
        void onSellClick(Product product);
    }

    // 2. Constructor (បញ្ចូលគ្នាឱ្យនៅតែមួយ)
    public ProductAdapter(List<Product> list, OnItemClickListener listener) {
        this.productList = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // ភ្ជាប់ជាមួយ layout item_product.xml
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = productList.get(position);

        // បង្ហាញឈ្មោះ និងចំនួនស្តុក
        holder.nameTxt.setText(product.getName());
        holder.stockTxt.setText("Stock: " + product.getQuantity());

        // 3. Logic សម្រាប់ Low Stock Alert (ពណ៌ក្រហម/បៃតង)
        if (product.isLowStock()) {
            holder.stockTxt.setTextColor(Color.RED);
            holder.alertTxt.setVisibility(View.VISIBLE); // បង្ហាញអក្សរ Low Stock
        } else {
            holder.stockTxt.setTextColor(Color.parseColor("#4CAF50")); // ពណ៌បៃតង
            holder.alertTxt.setVisibility(View.GONE); // លាក់អក្សរ
        }

        // 4. កំណត់សកម្មភាពពេលចុចប៊ូតុង "លក់"
        holder.btnSell.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSellClick(product);
            }
        });
    }

    @Override
    public int getItemCount() {
        return (productList != null) ? productList.size() : 0;
    }

    // 5. ViewHolder (បញ្ចូលគ្នាឱ្យនៅតែមួយ Class)
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView nameTxt, stockTxt, alertTxt;
        ImageButton btnSell; // ប៊ូតុងលក់

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // ភ្ជាប់ ID ពី item_product.xml
            nameTxt = itemView.findViewById(R.id.productName);
            stockTxt = itemView.findViewById(R.id.productStock);
            alertTxt = itemView.findViewById(R.id.lowStockAlert);
            btnSell = itemView.findViewById(R.id.btnSell);
        }
    }
}