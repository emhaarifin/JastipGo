package com.example.jastipgo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.jastipgo.utils.SessionManager;

public class LoginActivity extends AppCompatActivity {

    public static final String EXTRA_USERNAME = "com.example.jastipgo.extra.USERNAME";
    public static final String EXTRA_STATUS = "com.example.jastipgo.extra.STATUS";

    private EditText editUsername;
    private EditText editPassword;
    private Spinner spinnerStatus;
    private TextView textError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editUsername = findViewById(R.id.editUsername);
        editPassword = findViewById(R.id.editPassword);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        textError = findViewById(R.id.textError);
        Button buttonLogin = findViewById(R.id.buttonLogin);
        Button buttonReset = findViewById(R.id.buttonReset);
        Button buttonToRegister = findViewById(R.id.buttonToRegister);

        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                login();
            }
        });

        buttonReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reset();
            }
        });

        buttonToRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            }
        });
    }

    private void login() {
        String username = editUsername.getText().toString().trim();
        String password = editPassword.getText().toString();
        String status = spinnerStatus.getSelectedItem().toString();
        textError.setVisibility(View.GONE);

        if (username.isEmpty()) {
            editUsername.setError(getString(R.string.error_username_empty));
            editUsername.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            editPassword.setError(getString(R.string.error_password_empty));
            editPassword.requestFocus();
            return;
        }

        if (isAccountValid(username, password, status)) {
            SessionManager.login(username, status);

            Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
            intent.putExtra(EXTRA_USERNAME, username);
            intent.putExtra(EXTRA_STATUS, status);
            startActivity(intent);
            finish();
        } else {
            textError.setVisibility(View.VISIBLE);
        }
    }

    private boolean isAccountValid(String username, String password, String status) {
        boolean admin = username.equals("admin") && password.equals("admin123")
                && status.equals("Admin");
        boolean user = username.equals("user") && password.equals("user123")
                && status.equals("User");
        return admin || user;
    }

    private void reset() {
        editUsername.setText("");
        editPassword.setText("");
        editUsername.setError(null);
        editPassword.setError(null);
        spinnerStatus.setSelection(0);
        textError.setVisibility(View.GONE);
        editUsername.requestFocus();
    }
}
