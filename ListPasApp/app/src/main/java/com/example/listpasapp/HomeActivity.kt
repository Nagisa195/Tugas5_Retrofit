package com.example.listpasapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.listpasapp.adapter.PasienAdapter
import com.example.listpasapp.network.RetrofitClient
import kotlinx.coroutines.launch

class HomeActivity : AppCompatActivity() {

    private lateinit var rvPasien: RecyclerView

    companion object {
        const val EXTRA_TOKEN = "extra_token"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // 1. Inisialisasi RecyclerView
        rvPasien = findViewById(R.id.rvPasien)

        // 2. Set LayoutManager agar RecyclerView tahu cara menyusun item (vertikal)
        rvPasien.layoutManager = LinearLayoutManager(this)

        // 3. Ambil token dari intent
        val token = intent.getStringExtra(EXTRA_TOKEN).orEmpty()

        if (token.isNotEmpty()) {
            // 4. Jalankan fungsi ambil data
            fetchDataPasien(token)
        } else {
            Toast.makeText(this, "Token tidak valid, silakan login ulang", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun fetchDataPasien(token: String) {
        // Menggunakan lifecycleScope agar request berhenti jika activity ditutup
        lifecycleScope.launch {
            try {
                // Menambahkan prefix "Bearer " sesuai standar otentikasi API
                val response = RetrofitClient.apiService.getPasien("Bearer $token")

                if (response.isSuccessful) {
                    val pasienResponse = response.body()
                    val listPasien = pasienResponse?.data ?: emptyList()

                    if (listPasien.isNotEmpty()) {
                        // 5. Pasang data ke Adapter
                        val adapter = PasienAdapter(listPasien)
                        rvPasien.adapter = adapter

                        Log.d("HomeActivity", "Berhasil memuat ${listPasien.size} pasien")
                    } else {
                        Toast.makeText(this@HomeActivity, "Daftar pasien kosong", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    // Log error jika response code bukan 2xx (misal 401 atau 500)
                    Log.e("HomeActivity", "Error: ${response.code()} - ${response.message()}")
                    Toast.makeText(this@HomeActivity, "Gagal mengambil data dari server", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                // Log error jika terjadi masalah koneksi atau parsing JSON
                Log.e("HomeActivity", "Failure: ${e.message}")
                Toast.makeText(this@HomeActivity, "Terjadi kesalahan koneksi", Toast.LENGTH_SHORT).show()
            }
        }
    }
}