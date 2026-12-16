package com.example.gudangku;

public class StockItem {

    private final String name;
    private final String code;
    private final int stock;
    private final String status;

    public StockItem(String name, String code, int stock, String status) {
        this.name = name;
        this.code = code;
        this.stock = stock;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public int getStock() {
        return stock;
    }

    public String getStatus() {
        return status;
    }
}
