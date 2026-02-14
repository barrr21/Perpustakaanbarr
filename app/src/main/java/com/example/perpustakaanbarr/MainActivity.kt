package com.example.perpustakaanbarr

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnBuku = findViewById<Button>(R.id.btnBuku)
        val btnPeminjam = findViewById<Button>(R.id.btnPeminjam)
        val btnPeminjaman = findViewById<Button>(R.id.btnPeminjaman)
        val btnPengembalian = findViewById<Button>(R.id.btnPengembalian)
        val btnAbout = findViewById<Button>(R.id.btnAbout)

        btnBuku.setOnClickListener {
            startActivity(Intent(this, BukuActivity::class.java))
        }

        btnPeminjam.setOnClickListener {
            startActivity(Intent(this, PeminjamActivity::class.java))
        }

        btnPeminjaman.setOnClickListener {
            startActivity(Intent(this, PeminjamanActivity::class.java))
        }

        btnPengembalian.setOnClickListener {
            startActivity(Intent(this, PengembalianActivity::class.java))
        }

        btnAbout.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }
    }
}
