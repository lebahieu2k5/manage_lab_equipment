package com.example.manage_lab_equipment.data.model;

public record LuaChon(long id, String ten) {
    @Override
    public String toString() {
        return ten;
    }
}
