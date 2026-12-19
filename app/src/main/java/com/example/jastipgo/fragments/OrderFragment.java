package com.example.jastipgo.fragments;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.jastipgo.R;
import com.example.jastipgo.adapters.OrderAdapter;
import com.example.jastipgo.models.Order;
import com.example.jastipgo.models.OrderData;
import com.example.jastipgo.utils.SessionManager;

import java.util.ArrayList;

public class OrderFragment extends Fragment {

    private ArrayList<Order> orders;
    private OrderAdapter adapter;

    private View formOrder;
    private Button buttonOpenForm;
    private TextView textOrderCount;
    private TextView textEmpty;
    private EditText editItemName;
    private EditText editBuyerName;
    private EditText editPrice;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_order, container, false);

        textOrderCount = view.findViewById(R.id.textOrderCount);
        textEmpty = view.findViewById(R.id.textEmpty);
        editItemName = view.findViewById(R.id.editItemName);
        editBuyerName = view.findViewById(R.id.editBuyerName);
        editPrice = view.findViewById(R.id.editPrice);
        formOrder = view.findViewById(R.id.formOrder);
        buttonOpenForm = view.findViewById(R.id.buttonOpenForm);
        TextView textUserNote = view.findViewById(R.id.textUserNote);
        Button buttonSaveOrder = view.findViewById(R.id.buttonSaveOrder);
        Button buttonCancelForm = view.findViewById(R.id.buttonCancelForm);
        RecyclerView recyclerOrders = view.findViewById(R.id.recyclerOrders);

        if (SessionManager.isAdmin()) {
            buttonOpenForm.setVisibility(View.VISIBLE);
            textEmpty.setText(R.string.orders_empty_admin);
        } else {
            textUserNote.setVisibility(View.VISIBLE);
            textEmpty.setText(R.string.orders_empty_user);
        }

        buttonOpenForm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showForm(true);
            }
        });

        buttonCancelForm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearForm();
                showForm(false);
            }
        });

        buttonSaveOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addOrder();
            }
        });

        orders = OrderData.getOrders();
        adapter = new OrderAdapter(requireContext(), orders, this);
        recyclerOrders.setAdapter(adapter);
        recyclerOrders.setLayoutManager(new LinearLayoutManager(requireContext()));

        updateSummary();
        return view;
    }

    private void showForm(boolean show) {
        if (show && !canEdit()) {
            return;
        }
        if (show) {
            formOrder.setVisibility(View.VISIBLE);
            buttonOpenForm.setVisibility(View.GONE);
            editItemName.requestFocus();
        } else {
            formOrder.setVisibility(View.GONE);
            buttonOpenForm.setVisibility(View.VISIBLE);
        }
    }

    private void clearForm() {
        editItemName.setText("");
        editBuyerName.setText("");
        editPrice.setText("");
        editItemName.setError(null);
        editBuyerName.setError(null);
        editPrice.setError(null);
    }

    private boolean canEdit() {
        if (!SessionManager.isAdmin()) {
            Toast.makeText(requireContext(), R.string.orders_admin_only, Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void addOrder() {
        if (!canEdit()) {
            return;
        }

        String itemName = editItemName.getText().toString().trim();
        String buyerName = editBuyerName.getText().toString().trim();
        String priceText = editPrice.getText().toString().trim();

        boolean valid = true;
        if (itemName.isEmpty()) {
            editItemName.setError(getString(R.string.error_field_empty));
            valid = false;
        }
        if (buyerName.isEmpty()) {
            editBuyerName.setError(getString(R.string.error_field_empty));
            valid = false;
        }
        int price = priceText.isEmpty() ? 0 : Integer.parseInt(priceText);
        if (price <= 0) {
            editPrice.setError(getString(R.string.error_price_invalid));
            valid = false;
        }
        if (!valid) {
            return;
        }

        orders.add(0, new Order(itemName, buyerName, price, OrderData.WAITING));
        adapter.notifyDataSetChanged();
        updateSummary();

        clearForm();
        showForm(false);
        Toast.makeText(requireContext(), R.string.orders_saved, Toast.LENGTH_SHORT).show();
    }

    public void advanceStatus(int position) {
        if (!canEdit()) {
            return;
        }
        Order order = orders.get(position);
        String nextStatus = OrderData.getNextStatus(order.getStatus());
        if (nextStatus != null) {
            order.setStatus(nextStatus);
            adapter.notifyDataSetChanged();
        }
    }

    public void confirmDelete(final int position) {
        if (!canEdit()) {
            return;
        }
        Order order = orders.get(position);

        AlertDialog.Builder dialog = new AlertDialog.Builder(requireContext());
        dialog.setTitle(R.string.dialog_delete_title);
        dialog.setMessage(order.getItemName() + " milik " + order.getBuyerName()
                + " akan dihapus dari daftar.");
        dialog.setPositiveButton(R.string.btn_delete, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface d, int which) {
                orders.remove(position);
                adapter.notifyDataSetChanged();
                updateSummary();
            }
        });
        dialog.setNegativeButton(R.string.btn_cancel, null);
        dialog.show();
    }

    private void updateSummary() {
        textOrderCount.setText(orders.size() + " titipan tercatat");
        if (orders.isEmpty()) {
            textEmpty.setVisibility(View.VISIBLE);
        } else {
            textEmpty.setVisibility(View.GONE);
        }
    }
}
