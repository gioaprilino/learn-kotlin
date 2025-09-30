package com.example.myapplicationgue

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class EmpatActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_empat)

        val outTrans = findViewById<TextView>(R.id.txtTransMain)
        val bundle = intent.extras
        if (bundle != null) {
            outTrans.text = "Data Transaksi : ${bundle.getString("transaksitext")}"
        }
    }
}