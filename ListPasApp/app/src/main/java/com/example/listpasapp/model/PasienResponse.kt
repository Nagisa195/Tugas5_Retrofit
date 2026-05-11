package com.example.listpasapp.model

import com.google.gson.annotations.SerializedName

data class PasienResponse(
    val success: Boolean,
    val message: String,
    val data: List<Pasien>
)

data class Pasien(
    val id: Int,

    @SerializedName("nama_pasien")
    val nama: String,

    @SerializedName("tgl_lahir")
    val tanggalLahir: String,

    @SerializedName("jk")
    val jenisKelamin: String,

    val alamat: String,

    @SerializedName("telp")
    val noTelepon: String
)