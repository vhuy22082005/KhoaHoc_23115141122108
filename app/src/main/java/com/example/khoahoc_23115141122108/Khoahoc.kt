package com.example.khoahoc_23115141122108

import java.io.Serializable

data class Khoahoc_2108(
    val maKhoa: String,
    val tenKhoa: String,
    val dsBuoihoc: List<String>,
    val hinhThuc_2108: String = "Trực tiếp"
) : Serializable