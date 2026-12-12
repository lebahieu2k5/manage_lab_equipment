package com.example.manage_lab_equipment.data.model;

public record ThietBi(long id, String ma, String ten, long danhMucId, String danhMuc,
                     long phongId, String phong, String donVi, int soLuongTong,
                     int soLuongKhaDung, String trangThai, String hang, String model,
                     String ngayMua, Long giaMua, String baoHanh) {
}
