package com.example.myapplicationgue

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.view.View
import android.widget.*


class DuaActivity : AppCompatActivity(), AdapterView.OnItemSelectedListener {
    val pilsatuan = arrayOf("sachet","bungkus","kg","gram","kodi","Box")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dua)
        val nmBrg = findViewById<EditText>(R.id.editNamaBrg)
        val hrgBrg = findViewById<EditText>(R.id.editHargaBrg)
        val jmlBrg = findViewById<EditText>(R.id.editJumlahBrg)
        val satuanBrg = findViewById<Spinner>(R.id.spinSatBrg)
        satuanBrg.onItemSelectedListener=this
        val spinAdapter : ArrayAdapter<*> =
            ArrayAdapter<Any?>(this@DuaActivity, R.layout.spinner_style,
                pilsatuan)
        satuanBrg.adapter = spinAdapter
        val btnIntent = findViewById<Button>(R.id.btnIntent)
        btnIntent.setOnClickListener {
            val nb = nmBrg.text.toString()
            val hb = hrgBrg.text.toString().toDouble()
            val jb = jmlBrg.text.toString().toInt()
            var bayar = hb * jb


            val sb =  satuanBrg.selectedItem.toString()
            var dataTransaksi =
                    "\n\t Nama barang : $nb " +
                    "\n\t Harga satuan : $hb " +
                    "\n\t Jumlah Beli : $jb " +
                    "\n\t Satuan Barang : $sb " +
                    "\n\t Total Bayar : $bayar"

//            Objek Bundle
            val bundle = Bundle()
            bundle.putString("transaksi", dataTransaksi)
            val intent  = Intent(this@DuaActivity, TigaActivity::class.java)

            intent.putExtras(bundle)

            startActivity(intent)
        }
    }

    override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {

    }

    override fun onNothingSelected(parent: AdapterView<*>?) {

    }
}