package com.example.myapplicationgue

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity(),AdapterView.OnItemSelectedListener {
    val satuanBarang = arrayOf(
        "Sachet", "Kodi", "KG",
        "Lusin", "Buah", "gram",
        "Bungkus")
    lateinit var nama:EditText
    lateinit var harga:EditText
    lateinit var jumlah:EditText
    lateinit var satuan:Spinner
    lateinit var btnBayar:Button
    lateinit var transaksi:TextView
    lateinit var setrika:CheckBox
    lateinit var kulkas:CheckBox
    lateinit var ac:CheckBox
    lateinit var magic:CheckBox
    lateinit var dispenser:CheckBox
    lateinit var rgBayar:RadioGroup
    lateinit var rbBayar:RadioButton
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        nama = findViewById(R.id.editBarang)
        harga = findViewById(R.id.editHarga)
        jumlah = findViewById(R.id.editJumlah)
        btnBayar = findViewById(R.id.btnBayar)
        satuan = findViewById(R.id.spinSatuan)
        satuan.onItemSelectedListener=this
        val pilSatuan:ArrayAdapter<*> = ArrayAdapter<Any?>(
            this@MainActivity,R.layout.spinner_style,satuanBarang
        )
        satuan.adapter = pilSatuan
        setrika = findViewById(R.id.chkSetrika)
        kulkas = findViewById(R.id.chkKulkas)
        ac = findViewById(R.id.chkAC)
        magic = findViewById(R.id.chkMagic)
        dispenser = findViewById(R.id.chkDispenser)
        transaksi = findViewById(R.id.txtTransaksi)
        rgBayar = findViewById(R.id.rgBayar)
        btnBayar.setOnClickListener {

            val radioDipilih:Int = rgBayar.checkedRadioButtonId
            rbBayar = findViewById(radioDipilih)
            var totBrgDiskon: Double = 0.0
            val brgDiskon = StringBuilder()
            if (setrika.isChecked){
                brgDiskon.append("\nSetrika Rp. 200000")
                totBrgDiskon += 200000
            }
            if (kulkas.isChecked){
                brgDiskon.append("\nKulkas LG Rp. 1200000")
                totBrgDiskon += 1200000
            }
            if (ac.isChecked){
                brgDiskon.append("\nAC LG 1 PK Rp. 3500000")
                totBrgDiskon += 3500000
            }
            if (magic.isChecked){
                brgDiskon.append("\nMagic Com Miyako PK Rp. 650000")
                totBrgDiskon += 650000
            }
            if (dispenser.isChecked){
                brgDiskon.append("\nDispenser Miyako Rp. 50000")
                totBrgDiskon += 50000
            }

            val namaBrg = nama.text.toString()
            val hargaBrg =harga.text.toString().toDouble()
            val satuanBrg = satuan.selectedItem.toString()
            val radioBayar = rbBayar.text.toString()
            val jumlahBrg = jumlah.text.toString().toInt()
            val brgDis = brgDiskon.toString()
            val totBrgDis = totBrgDiskon.toInt()
            val bayar = hargaBrg * jumlahBrg

            var diskon : Double = 0.0
            var totalAkhir : Double = 0.0
            if (bayar >= 1000000) {
                diskon = 0.10 * bayar
            }
            else {
                diskon = 0.0
            }
            totalAkhir = (bayar - diskon) + totBrgDis
            var transaksiText =
                    "\n\tNama Barang : $namaBrg\n" +
                    "Harga Barang: $hargaBrg\n" +
                    "Jumlah Barang: $jumlahBrg $satuanBrg\n" +
                    "Diskon: $diskon\n" +
                    "Barang Diskon yang dibeli: $brgDis\n" +
                    "Harga yang harus dibayar: $totalAkhir\n" +
                    "Cara Bayar: $radioBayar"

            val bundle = Bundle()
            bundle.putString("transaksitext", transaksiText)
            val intent  = Intent(this@MainActivity, TigaActivity::class.java)

            intent.putExtras(bundle)

            startActivity(intent)


        }
    }

    override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
    val pilSatuanBarang : String = parent?.getItemAtPosition(position).toString()
        Toast.makeText(this@MainActivity, "Satuan Barang dipilih : $pilSatuanBarang", Toast.LENGTH_LONG).show()
    }

    override fun onNothingSelected(parent: AdapterView<*>?) {

    }
}