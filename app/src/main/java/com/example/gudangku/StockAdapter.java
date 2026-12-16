package com.example.gudangku;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gudangku.databinding.ItemStockBinding;

import java.util.List;

public class StockAdapter extends RecyclerView.Adapter<StockAdapter.StockViewHolder> {

    private final List<StockItem> items;

    public StockAdapter(List<StockItem> items) {
        this.items = items;
    }

    public static class StockViewHolder extends RecyclerView.ViewHolder {

        final ItemStockBinding binding;

        public StockViewHolder(@NonNull ItemStockBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    @NonNull
    @Override
    public StockViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemStockBinding binding = ItemStockBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new StockViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull StockViewHolder holder, int position) {
        StockItem item = items.get(position);
        Context context = holder.binding.getRoot().getContext();

        holder.binding.tvStockName.setText(item.getName());
        holder.binding.tvStockCode.setText(item.getCode());
        holder.binding.tvStockCount.setText(
                context.getString(R.string.stock_unit_format, item.getStock()));

        TextView tvStatus = holder.binding.tvStockStatus;
        if (Menu2Fragment.STATUS_AMAN.equals(item.getStatus())) {
            tvStatus.setText(context.getString(R.string.stock_status_aman));
            tvStatus.setBackgroundResource(R.drawable.bg_stok_aman);
            tvStatus.setTextColor(context.getColor(R.color.status_success_text));
        } else if (Menu2Fragment.STATUS_MENIPIS.equals(item.getStatus())) {
            tvStatus.setText(context.getString(R.string.stock_status_menipis));
            tvStatus.setBackgroundResource(R.drawable.bg_stok_menipis);
            tvStatus.setTextColor(context.getColor(R.color.status_warning_text));
        } else {
            tvStatus.setText(context.getString(R.string.stock_status_habis));
            tvStatus.setBackgroundResource(R.drawable.bg_stok_habis);
            tvStatus.setTextColor(context.getColor(R.color.status_danger_text));
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
