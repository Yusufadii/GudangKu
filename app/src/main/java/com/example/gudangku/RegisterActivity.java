package com.example.gudangku;

import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.widget.ArrayAdapter;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.gudangku.databinding.ActivityRegisterBinding;

public class RegisterActivity extends AppCompatActivity {

    private ActivityRegisterBinding binding;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupSpinner();
        setupPasswordToggle();

        binding.btnRegReset.setOnClickListener(v -> resetForm());
        binding.tvToLogin.setOnClickListener(v -> finish());
    }

    private void setupSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.status_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spRegStatus.setAdapter(adapter);
    }

    private void setupPasswordToggle() {
        binding.ivRegTogglePassword.setOnClickListener(v -> {
            if (binding.etRegPassword.getTransformationMethod() == null) {
                binding.etRegPassword.setTransformationMethod(
                        PasswordTransformationMethod.getInstance());
            } else {
                binding.etRegPassword.setTransformationMethod(null);
            }
            binding.etRegPassword.setSelection(binding.etRegPassword.getText().length());
        });
    }

    private void resetForm() {
        binding.etRegUsername.setText("");
        binding.etRegPassword.setText("");
        binding.spRegStatus.setSelection(0);
        binding.etRegUsername.setError(null);
        binding.etRegPassword.setError(null);
    }
}
