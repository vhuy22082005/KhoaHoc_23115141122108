package com.example.khoahoc_23115141122108

object KhoaHocHelper {
    fun kiemTra_23115141122108(ma: String, ten: String): Boolean {
        val m = ma.trim()
        val t= ten.trim()
        return m.length == 6 && m.startsWith("KH") && m.length in 5..30
    }
}