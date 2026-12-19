package com.example.jastipgo.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.jastipgo.R;
import com.example.jastipgo.utils.SessionManager;

public class ProfileFragment extends Fragment {

    private LayoutInflater inflater;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        this.inflater = inflater;
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        LinearLayout layoutAccount = view.findViewById(R.id.layoutAccount);
        LinearLayout layoutAccess = view.findViewById(R.id.layoutAccess);

        addRow(layoutAccount, getString(R.string.label_username),
                SessionManager.getUsername(), R.color.text_primary);
        addRow(layoutAccount, getString(R.string.label_status_short),
                SessionManager.getStatus(), R.color.text_primary);

        boolean admin = SessionManager.isAdmin();
        addAccessRow(layoutAccess, R.string.access_view, true);
        addAccessRow(layoutAccess, R.string.access_add, admin);
        addAccessRow(layoutAccess, R.string.access_status, admin);
        addAccessRow(layoutAccess, R.string.access_delete, admin);
        return view;
    }

    private void addAccessRow(LinearLayout parent, int accessName, boolean allowed) {
        if (allowed) {
            addRow(parent, getString(accessName), getString(R.string.access_yes), R.color.ink);
        } else {
            addRow(parent, getString(accessName), getString(R.string.access_no), R.color.error);
        }
    }

    private void addRow(LinearLayout parent, String label, String value, int valueColor) {
        View row = inflater.inflate(R.layout.item_info_row, parent, false);
        TextView textLabel = row.findViewById(R.id.textRowLabel);
        TextView textValue = row.findViewById(R.id.textRowValue);

        textLabel.setText(label);
        textValue.setText(value);
        textValue.setTextColor(requireContext().getColor(valueColor));
        parent.addView(row);
    }
}
