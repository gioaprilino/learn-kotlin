package com.example.myapplicationgue

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ListView

class FoodActivity : AppCompatActivity() {
    private var foodAdapter: FoodAdapter? = null
    private var foodArrayList: ArrayList<FoodModel>?=null
    private val foodNameList = arrayOf(
        "ayambakar",
        "ayamgeprek",
        "ayamsaltedegg",
        "burger",
        "chickenmatah",
        "indomiegoreng",
        "kebab",
        "martabakmanis",
        "mieayam",
        "siomay"
    )

    private val foodImageList = intArrayOf(
        R.drawable.ayambakar,
        R.drawable.ayamgeprek,
        R.drawable.ayamsaltedegg,
        R.drawable.burger,
        R.drawable.chickenmatah,
        R.drawable.indomiegoreng,
        R.drawable.kebab,
        R.drawable.martabakmanis,
        R.drawable.mieayam,
        R.drawable.siomay
    )

    private val foodPriceList = arrayOf(
        "Rp.23.000",
        "Rp.15.000",
        "Rp.33.000",
        "Rp.30.000",
        "Rp.25.000",
        "Rp.15.000",
        "Rp.22.000",
        "Rp.26.000",
        "Rp.15.000",
        "Rp.10.000"
    )

    private val foodDescList = arrayOf(
        "Ayam dibumbui rempah khas, dipanggang hingga matang merata. Rasanya gurih, manis, dan harum, cocok disantap hangat dengan nasi putih, sambal, serta lalapan segar.",
        "Ayam goreng krispi dihancurkan kasar lalu disiram sambal mentah pedas. Tekstur renyah dan rasa pedasnya bikin ketagihan, biasanya disajikan dengan nasi hangat.",
        "Ayam goreng crispy disiram saus kental dari telur asin. Rasanya gurih, creamy, dan sedikit asin—perpaduan unik yang lezat dan populer di kalangan anak muda. ",
        "Roti lembut berisi daging sapi atau ayam, sayur segar, keju, dan saus istimewa. Praktis, mengenyangkan, dan jadi favorit di seluruh dunia. ",
        "Ayam goreng atau bakar disiram sambal matah khas Bali dari bawang, cabai, serai, dan jeruk nipis. Segar, pedas, dan aromanya menggugah selera. ",
        "Mi instan digoreng dengan bumbu, kecap, dan tambahan seperti telur atau sayur. Cepat saji, murah, dan jadi andalan saat lapar melanda. ",
        "Roti pita berisi daging cincang, sayuran segar, dan saus khas. Gurih, praktis, dan lezat, cocok jadi camilan atau makanan utama cepat saji. ",
        "Adonan tebal dipanggang, diberi isian cokelat, kacang, keju, atau meses. Manis, empuk, dan legit—camilan favorit di malam hari. ",
        "Mi kuning berkuah kaldu ayam, diberi topping ayam suwir, pangsit, dan daun bawang. Hangat, gurih, dan selalu mengenyangkan di segala waktu. ",
        "Pentol ikan atau ayam dikukus, disajikan dengan bumbu kacang pedas-manis dan pelengkap seperti kentang, tahu, dan kol. Kenyal, gurih, dan nikmat disantap bersama."
    )

    private val foodRatingList = intArrayOf(
        R.drawable.bintang5,
        R.drawable.bintang4,
        R.drawable.bintang5,
        R.drawable.bintang4,
        R.drawable.bintang5,
        R.drawable.bintang4,
        R.drawable.bintang4,
        R.drawable.bintang5,
        R.drawable.bintang4,
        R.drawable.bintang5
    )


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_food)
        val listFood = findViewById<ListView>(R.id.listFood)
        foodArrayList = getFoodData()
        foodAdapter = FoodAdapter(this, foodArrayList!!)
        listFood!!.adapter = foodAdapter
    }

    private fun getFoodData(): ArrayList<FoodModel>? {
        val list = ArrayList<FoodModel>()
        for (i in 0..9){
            val food = FoodModel()
            food.setFoodName(foodNameList[i])
            food.setFoodPrice(foodPriceList[i])
            food.setFoodImage(foodImageList[i])
            food.setFoodDesc(foodDescList[i])
            food.setFoodRating(foodRatingList[i])
            list.add(food)
        }
        return list
    }
}