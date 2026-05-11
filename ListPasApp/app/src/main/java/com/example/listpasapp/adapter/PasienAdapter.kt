package com.example.listpasapp.adapter // Tambahkan .adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.listpasapp.R // Import R dari package utama
import com.example.listpasapp.model.Pasien

class PasienAdapter(private val listPasien: List<Pasien>) :
    RecyclerView.Adapter<PasienAdapter.PasienViewHolder>() {

    class PasienViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNama: TextView = view.findViewById(R.id.tvNamaPasien)
        val tvAlamat: TextView = view.findViewById(R.id.tvAlamatPasien)
        val tvJK: TextView = view.findViewById(R.id.tvJenisKelamin)
        val tvTglLahir: TextView = view.findViewById(R.id.tvTglLahir)
        val tvNoTelp: TextView = view.findViewById(R.id.tvNoTelp)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PasienViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pasien, parent, false)
        return PasienViewHolder(view)
    }

    override fun onBindViewHolder(holder: PasienViewHolder, position: Int) {
        val pasien = listPasien[position]
        holder.tvNama.text = pasien.nama
        holder.tvAlamat.text = "Alamat: ${pasien.alamat}"
        holder.tvTglLahir.text = "Tgl Lahir: ${pasien.tanggalLahir}"
        holder.tvNoTelp.text = "Telp: ${pasien.noTelepon}"

        val genderDisplay = if (pasien.jenisKelamin.equals("L", ignoreCase = true)) {
            "Laki-laki"
        } else {
            "Perempuan"
        }
        holder.tvJK.text = "JK: $genderDisplay"
    }

    override fun getItemCount(): Int = listPasien.size
}