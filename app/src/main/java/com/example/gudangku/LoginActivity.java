package com.example.gudangku;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.gudangku.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {

    private static final String VALID_USERNAME = "budi";
    private static final String VALID_PASSWORD = "12345";

    private ActivityLoginBinding binding;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupSpinner();
        setupPasswordToggle();

        binding.btnLogin.setOnClickListener(v -> attemptLogin());
        binding.btnReset.setOnClickListener(v -> resetForm());
        binding.tvToRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void setupSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.status_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spStatus.setAdapter(adapter);
    }

    private void setupPasswordToggle() {
        binding.ivTogglePassword.setOnClickListener(v -> {
            if (binding.etPassword.getTransformationMethod() == null) {
                binding.etPassword.setTransformationMethod(
                        PasswordTransformationMethod.getInstance());
            } else {
                binding.etPassword.setTransformationMethod(null);
            }
            binding.etPassword.setSelection(binding.etPassword.getText().length());
        });
    }

    private void attemptLogin() {
        String username = binding.etUsername.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();
        int statusPos = binding.spStatus.getSelectedItemPosition();

        boolean valid = true;
        if (username.isEmpty()) {
            binding.etUsername.setError(getString(R.string.error_username_empty));
            valid = false;
        }
        if (password.isEmpty()) {
            binding.etPassword.setError(getString(R.string.error_password_empty));
            valid = false;
        }
        if (statusPos == 0) {
            Toast.makeText(this, getString(R.string.error_status_empty), Toast.LENGTH_SHORT).show();
            valid = false;
        }
        if (!valid) {
            return;
        }

        if (username.equalsIgnoreCase(VALID_USERNAME) && password.equals(VALID_PASSWORD)) {
            String status = binding.spStatus.getSelectedItem().toString();
            Intent intent = new Intent(this, DashboardActivity.class);
            intent.putExtra(DashboardActivity.EXTRA_USERNAME, username);
            intent.putExtra(DashboardActivity.EXTRA_STATUS, status);
            startActivity(intent);
        } else {
            Toast.makeText(this, getString(R.string.error_credentials), Toast.LENGTH_SHORT).show();
        }
    }

    private void resetForm() {
        binding.etUsername.setText("");
        binding.etPassword.setText("");
        binding.spStatus.setSelection(0);
        binding.etUsername.setError(null);
        binding.etPassword.setError(null);
    }
}
