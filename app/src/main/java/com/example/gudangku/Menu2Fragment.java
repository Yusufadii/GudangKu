package com.example.gudangku;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.gudangku.databinding.FragmentMenu2Binding;

import java.util.Arrays;
import java.util.List;

public class Menu2Fragment extends Fragment {

    public static final String STATUS_AMAN = "AMAN";
    public static final String STATUS_MENIPIS = "MENIPIS";
    public static final String STATUS_HABIS = "HABIS";

    private static final String ARG_USERNAME = "arg_username";
    private static final String ARG_STATUS = "arg_status";

    private FragmentMenu2Binding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentMenu2Binding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.rvStock.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvStock.setAdapter(new StockAdapter(sampleStockItems()));
    }

    private List<StockItem> sampleStockItems() {
        return Arrays.asList(
                new StockItem("Beras Premium 5kg", "BRG-001", 120, STATUS_AMAN),
                new StockItem("Minyak Goreng 2L", "BRG-002", 45, STATUS_AMAN),
                new StockItem("Gula Pasir 1kg", "BRG-003", 18, STATUS_MENIPIS),
                new StockItem("Tepung Terigu 1kg", "BRG-004", 8, STATUS_MENIPIS),
                new StockItem("Kopi Sachet Box", "BRG-005", 0, STATUS_HABIS),
                new StockItem("Mie Instan (Dus)", "BRG-006", 200, STATUS_AMAN),
                new StockItem("Sabun Mandi Cair", "BRG-007", 15, STATUS_MENIPIS),
                new StockItem("Air Mineral 600ml", "BRG-008", 350, STATUS_AMAN));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    public static Menu2Fragment newInstance(String username, String status) {
        Menu2Fragment fragment = new Menu2Fragment();
        Bundle args = new Bundle();
        args.putString(ARG_USERNAME, username);
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }
}
