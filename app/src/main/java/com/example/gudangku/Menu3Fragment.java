package com.example.gudangku;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.gudangku.databinding.FragmentMenu3Binding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Menu3Fragment extends Fragment {

    private static final String ARG_USERNAME = "arg_username";
    private static final String ARG_STATUS = "arg_status";

    private FragmentMenu3Binding binding;
    private String username = "Guest";
    private String status = "User";

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle args = getArguments();
        if (args != null) {
            username = args.getString(ARG_USERNAME, "Guest");
            status = args.getString(ARG_STATUS, "User");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentMenu3Binding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        renderProfile();
        renderPermissions();
    }

    private boolean isAdmin() {
        return "Admin".equalsIgnoreCase(status);
    }

    private void renderProfile() {
        binding.tvProfileUsername.setText(username);
        if (isAdmin()) {
            binding.tvProfileRole.setText(getString(R.string.role_admin));
            binding.tvProfileBadge.setText(getString(R.string.badge_admin));
            binding.tvProfileBadge.setBackgroundResource(R.drawable.bg_badge_success);
            binding.tvProfileBadge.setTextColor(
                    ContextCompat.getColor(requireContext(), R.color.status_success_text));
        } else {
            binding.tvProfileRole.setText(getString(R.string.role_user));
            binding.tvProfileBadge.setText(getString(R.string.badge_user));
            binding.tvProfileBadge.setBackgroundResource(R.drawable.bg_badge_warning);
            binding.tvProfileBadge.setTextColor(
                    ContextCompat.getColor(requireContext(), R.color.status_warning_text));
        }
    }

    private void renderPermissions() {
        ViewGroup container = binding.llPermissions;
        container.removeAllViews();

        List<String> available;
        List<String> restricted;

        if (isAdmin()) {
            available = Arrays.asList(
                    "Kelola Barang", "Data Supplier", "Laporan Stok",
                    "Pengaturan", "Notifikasi", "Bantuan");
            restricted = new ArrayList<>();
        } else {
            available = Arrays.asList(
                    "Cek Katalog", "Minta Barang", "Profil");
            restricted = Arrays.asList(
                    "Kelola Barang", "Data Supplier", "Laporan Stok",
                    "Pengaturan", "Notifikasi", "Bantuan");
        }

        for (String name : available) {
            addPermissionRow(container, name, getString(R.string.permission_available), true);
        }
        for (String name : restricted) {
            addPermissionRow(container, name, getString(R.string.permission_restricted), false);
        }
    }

    private void addPermissionRow(ViewGroup container, String name,
                                  String statusText, boolean available) {
        View row = getLayoutInflater().inflate(R.layout.item_permission, container, false);
        ((TextView) row.findViewById(R.id.tvPermName)).setText(name);

        TextView tvStatus = row.findViewById(R.id.tvPermStatus);
        tvStatus.setText(statusText);
        if (available) {
            tvStatus.setBackgroundResource(R.drawable.bg_badge_success);
            tvStatus.setTextColor(
                    ContextCompat.getColor(requireContext(), R.color.status_success_text));
        } else {
            tvStatus.setBackgroundResource(R.drawable.bg_badge_warning);
            tvStatus.setTextColor(
                    ContextCompat.getColor(requireContext(), R.color.status_warning_text));
        }

        container.addView(row);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    public static Menu3Fragment newInstance(String username, String status) {
        Menu3Fragment fragment = new Menu3Fragment();
        Bundle args = new Bundle();
        args.putString(ARG_USERNAME, username);
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }
}
