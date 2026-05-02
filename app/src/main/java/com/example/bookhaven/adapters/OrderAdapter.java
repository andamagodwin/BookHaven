package com.example.bookhaven.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bookhaven.R;
import com.example.bookhaven.models.Order;

import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private List<Order> orders;
    private OnOrderStatusChangeListener listener;

    public interface OnOrderStatusChangeListener {
        void onStatusChange(Order order, String newStatus);
    }

    public OrderAdapter(List<Order> orders, OnOrderStatusChangeListener listener) {
        this.orders = orders;
        this.listener = listener;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orders.get(position);

        holder.tvOrderId.setText("Order #" + order.getId());
        holder.tvCustomerName.setText("Customer: " + (order.getCustomerName() != null ? order.getCustomerName() : "N/A"));
        holder.tvBookTitle.setText("Book: " + (order.getBookTitle() != null ? order.getBookTitle() : "N/A"));
        holder.tvQuantity.setText("Qty: " + order.getQuantity());
        holder.tvTotal.setText("Total: UGX " + String.format("%.0f", order.getTotalPrice()));
        holder.tvStatus.setText(order.getStatus());
        holder.tvDate.setText(order.getOrderDate());

        // Set status color
        switch (order.getStatus()) {
            case "Completed":
                holder.tvStatus.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.status_complete));
                holder.btnComplete.setVisibility(View.GONE);
                holder.btnCancel.setVisibility(View.GONE);
                break;
            case "Cancelled":
                holder.tvStatus.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.error));
                holder.btnComplete.setVisibility(View.GONE);
                holder.btnCancel.setVisibility(View.GONE);
                break;
            default:
                holder.tvStatus.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.status_pending));
                holder.btnComplete.setVisibility(View.VISIBLE);
                holder.btnCancel.setVisibility(View.VISIBLE);
                break;
        }

        holder.btnComplete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onStatusChange(order, "Completed");
            }
        });

        holder.btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onStatusChange(order, "Cancelled");
            }
        });
    }

    @Override
    public int getItemCount() {
        return orders.size();
    }

    static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tvOrderId, tvCustomerName, tvBookTitle, tvQuantity, tvTotal, tvStatus, tvDate;
        Button btnComplete, btnCancel;

        OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvOrderId = itemView.findViewById(R.id.tvOrderId);
            tvCustomerName = itemView.findViewById(R.id.tvCustomerName);
            tvBookTitle = itemView.findViewById(R.id.tvBookTitle);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
            tvTotal = itemView.findViewById(R.id.tvTotal);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvDate = itemView.findViewById(R.id.tvDate);
            btnComplete = itemView.findViewById(R.id.btnComplete);
            btnCancel = itemView.findViewById(R.id.btnCancel);
        }
    }
}
