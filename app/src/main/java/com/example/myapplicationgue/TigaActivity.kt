package com.example.myapplicationgue

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class TigaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tiga)

        val outTrans = findViewById<TextView>(R.id.txtTrans)
        val bundle = intent.extras
        if (bundle != null) {
            outTrans.text = "Data Transaksi : ${bundle.getString("transaksi")}"
        }

    }
}