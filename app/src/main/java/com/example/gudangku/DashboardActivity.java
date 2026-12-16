package com.example.gudangku;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.gudangku.databinding.ActivityDashboardBinding;

public class DashboardActivity extends AppCompatActivity {

    public static final String EXTRA_USERNAME = "extra_username";
    public static final String EXTRA_STATUS = "extra_status";

    private static final String DEFAULT_USERNAME = "Guest";
    private static final String DEFAULT_STATUS = "User";

    private ActivityDashboardBinding binding;
    private String username = DEFAULT_USERNAME;
    private String status = DEFAULT_STATUS;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Intent intent = getIntent();
        if (intent != null) {
            String u = intent.getStringExtra(EXTRA_USERNAME);
            String s = intent.getStringExtra(EXTRA_STATUS);
            if (u != null) username = u;
            if (s != null) status = s;
        }

        binding.btnLogout.setOnClickListener(v ->
                finish());

        binding.bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_menu1) {
                switchFragment(Menu1Fragment.newInstance(username, status));
            } else if (id == R.id.nav_menu2) {
                switchFragment(Menu2Fragment.newInstance(username, status));
            } else if (id == R.id.nav_menu3) {
                switchFragment(Menu3Fragment.newInstance(username, status));
            }
            return true;
        });

        if (savedInstanceState == null) {
            switchFragment(Menu1Fragment.newInstance(username, status));
        }
    }

    private void switchFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}
