package com.example.perpustakaanbarr

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PengembalianActivity : AppCompatActivity() {

    private lateinit var spinnerTransaksi: Spinner
    private lateinit var btnKembalikan: Button

    private val dataPeminjaman = arrayListOf(
        "ID 1 - Andi (Laskar Pelangi)",
        "ID 2 - Budi (Naruto)",
        "ID 3 - Siti (Matematika Dasar)"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pengembalian)

        spinnerTransaksi = findViewById(R.id.spinnerTransaksi)
        btnKembalikan = findViewById(R.id.btnKembalikan)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            dataPeminjaman
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerTransaksi.adapter = adapter

        btnKembalikan.setOnClickListener {
            val selected = spinnerTransaksi.selectedItem.toString()
            Toast.makeText(this, "$selected dikembalikan", Toast.LENGTH_SHORT).show()
        }
    }
}
