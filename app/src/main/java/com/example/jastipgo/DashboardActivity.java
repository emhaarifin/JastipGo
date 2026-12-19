package com.example.jastipgo;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.jastipgo.fragments.HomeFragment;
import com.example.jastipgo.fragments.OrderFragment;
import com.example.jastipgo.fragments.ProfileFragment;
import com.example.jastipgo.utils.SessionManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (!SessionManager.isLoggedIn()) {
            openLogin();
            return;
        }

        setContentView(R.layout.activity_dashboard);

        Intent intent = getIntent();
        String username = intent.getStringExtra(LoginActivity.EXTRA_USERNAME);
        String status = intent.getStringExtra(LoginActivity.EXTRA_STATUS);

        TextView textAvatar = findViewById(R.id.textAvatar);
        TextView textUsername = findViewById(R.id.textUsername);
        TextView textStatus = findViewById(R.id.textStatus);
        Button buttonLogout = findViewById(R.id.buttonLogout);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        textAvatar.setText(String.valueOf(Character.toUpperCase(username.charAt(0))));
        textUsername.setText(username);
        showStatus(textStatus, status);

        buttonLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SessionManager.logout();
                openLogin();
            }
        });

        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.nav_orders) {
                    replaceFragment(new OrderFragment());
                } else if (id == R.id.nav_profile) {
                    replaceFragment(new ProfileFragment());
                } else {
                    replaceFragment(new HomeFragment());
                }
                return true;
            }
        });

        if (savedInstanceState == null) {
            replaceFragment(new HomeFragment());
        }
    }

    public static void showStatus(TextView textStatus, String status) {
        textStatus.setText(status);
        if (SessionManager.STATUS_ADMIN.equals(status)) {
            textStatus.setBackgroundResource(R.drawable.bg_chip_done);
            textStatus.setTextColor(textStatus.getContext().getColor(R.color.chip_done_fg));
        } else {
            textStatus.setBackgroundResource(R.drawable.bg_chip_wait);
            textStatus.setTextColor(textStatus.getContext().getColor(R.color.chip_wait_fg));
        }
    }

    private void replaceFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }

    private void openLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
