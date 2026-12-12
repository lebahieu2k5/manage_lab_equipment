package com.example.manage_lab_equipment.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class ThoiGian {
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss", Locale.ROOT);

    private ThoiGian() {
    }

    public static String hienTai() {
        return LocalDateTime.now().format(FORMAT);
    }
}
