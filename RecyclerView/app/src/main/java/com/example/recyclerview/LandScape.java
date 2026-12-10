package com.example.recyclerview;

public class LandScape{
    private int hinhAnh;
    private String tenSentai;

    public LandScape(int hinhAnh, String tenSentai) {
        this.hinhAnh = hinhAnh;
        this.tenSentai = tenSentai;
    }

    public int getHinhAnh() {
        return hinhAnh;
    }

    public String getTenSentai() {
        return tenSentai;
    }
}