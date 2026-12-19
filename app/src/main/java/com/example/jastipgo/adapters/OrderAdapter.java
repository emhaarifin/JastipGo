package com.example.jastipgo.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.jastipgo.R;
import com.example.jastipgo.fragments.OrderFragment;
import com.example.jastipgo.models.Order;
import com.example.jastipgo.models.OrderData;
import com.example.jastipgo.utils.SessionManager;

import java.util.ArrayList;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private final ArrayList<Order> orders;
    private final LayoutInflater inflater;
    private final OrderFragment fragment;

    public OrderAdapter(Context context, ArrayList<Order> orders, OrderFragment fragment) {
        this.inflater = LayoutInflater.from(context);
        this.orders = orders;
        this.fragment = fragment;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = inflater.inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(itemView, this);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orders.get(position);
        Context context = holder.itemView.getContext();

        holder.textItemName.setText(order.getItemName());
        holder.textBuyerName.setText(context.getString(R.string.label_buyer_prefix)
                + order.getBuyerName());
        holder.textPrice.setText("Rp " + order.getPrice());
        showStatus(holder.textOrderStatus, order.getStatus());

        if (SessionManager.isAdmin()) {
            holder.layoutActions.setVisibility(View.VISIBLE);
            String nextStatus = OrderData.getNextStatus(order.getStatus());
            if (nextStatus == null) {
                holder.buttonNextStatus.setVisibility(View.GONE);
            } else {
                holder.buttonNextStatus.setVisibility(View.VISIBLE);
                holder.buttonNextStatus.setText("Tandai " + nextStatus);
            }
        } else {
            holder.layoutActions.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return orders.size();
    }

    private void showStatus(TextView textStatus, String status) {
        int background;
        int textColor;
        if (status.equals(OrderData.BOUGHT)) {
            background = R.drawable.bg_chip_bought;
            textColor = R.color.chip_bought_fg;
        } else if (status.equals(OrderData.SENT)) {
            background = R.drawable.bg_chip_sent;
            textColor = R.color.chip_sent_fg;
        } else if (status.equals(OrderData.DONE)) {
            background = R.drawable.bg_chip_done;
            textColor = R.color.chip_done_fg;
        } else {
            background = R.drawable.bg_chip_wait;
            textColor = R.color.chip_wait_fg;
        }
        textStatus.setText(status);
        textStatus.setBackgroundResource(background);
        textStatus.setTextColor(textStatus.getContext().getColor(textColor));
    }

    class OrderViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        final TextView textItemName;
        final TextView textBuyerName;
        final TextView textPrice;
        final TextView textOrderStatus;
        final View layoutActions;
        final Button buttonNextStatus;
        final Button buttonDelete;
        final OrderAdapter adapter;

        OrderViewHolder(View itemView, OrderAdapter adapter) {
            super(itemView);
            textItemName = itemView.findViewById(R.id.textItemName);
            textBuyerName = itemView.findViewById(R.id.textBuyerName);
            textPrice = itemView.findViewById(R.id.textPrice);
            textOrderStatus = itemView.findViewById(R.id.textOrderStatus);
            layoutActions = itemView.findViewById(R.id.layoutActions);
            buttonNextStatus = itemView.findViewById(R.id.buttonNextStatus);
            buttonDelete = itemView.findViewById(R.id.buttonDelete);
            this.adapter = adapter;

            buttonNextStatus.setOnClickListener(this);
            buttonDelete.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            int position = getLayoutPosition();
            if (view.getId() == R.id.buttonNextStatus) {
                adapter.fragment.advanceStatus(position);
            } else if (view.getId() == R.id.buttonDelete) {
                adapter.fragment.confirmDelete(position);
            }
        }
    }
}
