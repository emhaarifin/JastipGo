package com.example.jastipgo.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.jastipgo.R;
import com.example.jastipgo.models.OrderData;
import com.example.jastipgo.utils.SessionManager;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TextView textGreeting = view.findViewById(R.id.textGreeting);
        TextView textActiveCount = view.findViewById(R.id.textActiveCount);
        TextView textCountWait = view.findViewById(R.id.textCountWait);
        TextView textCountBought = view.findViewById(R.id.textCountBought);
        TextView textCountSent = view.findViewById(R.id.textCountSent);
        TextView textCountDone = view.findViewById(R.id.textCountDone);
        TextView textTotalPrice = view.findViewById(R.id.textTotalPrice);
        TextView textAccess = view.findViewById(R.id.textAccess);

        textGreeting.setText("Halo, " + SessionManager.getUsername());

        int waiting = OrderData.countByStatus(OrderData.WAITING);
        int bought = OrderData.countByStatus(OrderData.BOUGHT);
        int sent = OrderData.countByStatus(OrderData.SENT);
        int done = OrderData.countByStatus(OrderData.DONE);

        textActiveCount.setText(String.valueOf(waiting + bought + sent));
        textCountWait.setText(String.valueOf(waiting));
        textCountBought.setText(String.valueOf(bought));
        textCountSent.setText(String.valueOf(sent));
        textCountDone.setText(String.valueOf(done));
        textTotalPrice.setText("Rp " + OrderData.getTotalPrice());

        if (SessionManager.isAdmin()) {
            textAccess.setText(R.string.home_access_admin);
        } else {
            textAccess.setText(R.string.home_access_user);
        }
        return view;
    }
}
