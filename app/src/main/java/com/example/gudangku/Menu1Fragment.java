package com.example.gudangku;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.gudangku.databinding.FragmentMenu1Binding;

import java.util.Arrays;
import java.util.List;

public class Menu1Fragment extends Fragment {

    private static final String ARG_USERNAME = "arg_username";
    private static final String ARG_STATUS = "arg_status";

    private FragmentMenu1Binding binding;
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
        binding = FragmentMenu1Binding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        renderUserInfo();
        renderAccessInfo();
        renderFeatureGrid();
        renderFooterNotice();
    }

    private boolean isAdmin() {
        return "Admin".equalsIgnoreCase(status);
    }

    private void renderUserInfo() {
        binding.tvLoggedUsername.setText(username);
        if (isAdmin()) {
            binding.ivRoleIcon.setImageResource(R.drawable.ic_shield);
            binding.tvRoleName.setText(getString(R.string.role_admin));
            binding.tvAccessBadge.setText(getString(R.string.badge_admin));
            binding.tvAccessBadge.setBackgroundResource(R.drawable.bg_badge_success);
            binding.tvAccessBadge.setTextColor(
                    ContextCompat.getColor(requireContext(), R.color.status_success_text));
        } else {
            binding.ivRoleIcon.setImageResource(R.drawable.ic_group);
            binding.tvRoleName.setText(getString(R.string.role_user));
            binding.tvAccessBadge.setText(getString(R.string.badge_user));
            binding.tvAccessBadge.setBackgroundResource(R.drawable.bg_badge_warning);
            binding.tvAccessBadge.setTextColor(
                    ContextCompat.getColor(requireContext(), R.color.status_warning_text));
        }
    }

    private void renderAccessInfo() {
        binding.tvAccessInfoBody.setText(isAdmin()
                ? getString(R.string.access_info_admin)
                : getString(R.string.access_info_user));
    }

    private void renderFeatureGrid() {
        GridLayout grid = binding.gridFeatures;
        grid.removeAllViews();

        List<Feature> features = isAdmin() ? adminFeatures() : userFeatures();
        int margin = (int) (4 * getResources().getDisplayMetrics().density);

        for (Feature feature : features) {
            View itemView = getLayoutInflater().inflate(R.layout.item_feature, grid, false);

            ImageView icon = itemView.findViewById(R.id.ivFeatureIcon);
            TextView title = itemView.findViewById(R.id.tvFeatureTitle);
            TextView sub = itemView.findViewById(R.id.tvFeatureSub);

            icon.setImageResource(feature.iconRes);
            title.setText(feature.title);
            if (feature.sub != null) {
                sub.setVisibility(View.VISIBLE);
                sub.setText(feature.sub);
            } else {
                sub.setVisibility(View.GONE);
            }
            itemView.setOnClickListener(v -> Toast.makeText(
                    requireContext(),
                    getString(R.string.toast_open_feature, feature.title),
                    Toast.LENGTH_SHORT).show());

            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = 0;
            params.height = GridLayout.LayoutParams.WRAP_CONTENT;
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1, 1f);
            params.setMargins(margin, margin, margin, margin);
            grid.addView(itemView, params);
        }
    }

    private void renderFooterNotice() {
        if (isAdmin()) {
            binding.tvFooterTitle.setText(getString(R.string.footer_admin_title));
            binding.tvFooterDesc.setText(getString(R.string.footer_admin_desc));
        } else {
            binding.tvFooterTitle.setText(getString(R.string.footer_user_title));
            binding.tvFooterDesc.setText(getString(R.string.footer_user_desc));
        }
    }

    private List<Feature> adminFeatures() {
        return Arrays.asList(
                new Feature(R.drawable.ic_box, "Kelola Barang", null),
                new Feature(R.drawable.ic_truck, "Data Supplier", null),
                new Feature(R.drawable.ic_chart, "Laporan Stok", null),
                new Feature(R.drawable.ic_settings, "Pengaturan", null),
                new Feature(R.drawable.ic_bell, "Notifikasi", null),
                new Feature(R.drawable.ic_help, "Bantuan", null));
    }

    private List<Feature> userFeatures() {
        return Arrays.asList(
                new Feature(R.drawable.ic_search, "Cek Katalog", "Lihat stok tersedia"),
                new Feature(R.drawable.ic_clipboard, "Minta Barang", "Ajukan permintaan"),
                new Feature(R.drawable.ic_person, "Profil", "Lihat profil Anda"));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    private static class Feature {
        final int iconRes;
        final String title;
        final String sub;

        Feature(int iconRes, String title, String sub) {
            this.iconRes = iconRes;
            this.title = title;
            this.sub = sub;
        }
    }

    public static Menu1Fragment newInstance(String username, String status) {
        Menu1Fragment fragment = new Menu1Fragment();
        Bundle args = new Bundle();
        args.putString(ARG_USERNAME, username);
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }
}
