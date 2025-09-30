package com.example.myapplicationgue

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class FoodAdapter(
    val context: Context,
    val foodArrayList: ArrayList<FoodModel>)
    : BaseAdapter() {
    override fun getItemViewType(position: Int): Int {
        return super.getItemViewType(position)
        return position
    }
    override fun getCount(): Int {
        return foodArrayList.size
    }

    override fun getItem(position: Int): Any {
        return position
    }

    override fun getItemId(position: Int): Long {
        return 0
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        var convertView = convertView
        val holder : ViewHolder
        if (convertView == null){
            holder = ViewHolder()
            var inplater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
            convertView = inplater.inflate(R.layout.food_item, null, true)
            holder.food_name = convertView.findViewById(R.id.nameFood)
            holder.food_image = convertView.findViewById(R.id.imageFood)
            holder.food_price = convertView.findViewById(R.id.priceFood)
            holder.food_desc = convertView.findViewById(R.id.descFood)
            holder.food_rating = convertView.findViewById(R.id.rateFood)
            convertView.tag = holder
        }else{
            holder = convertView.tag as ViewHolder
        }
        holder.food_name!!.setText(foodArrayList[position].getFoodName())
        holder.food_image!!.setImageResource(foodArrayList[position].getFoodImage()!!)
        holder.food_price!!.setText(foodArrayList[position].getFoodPrice())
        holder.food_desc!!.setText(foodArrayList[position].getFoodDesc())
        holder.food_rating!!.setImageResource(foodArrayList[position].getFoodRating()!!)

        return convertView!!
}




    private inner class ViewHolder{
        var food_name :TextView? = null
        var food_image :ImageView? = null
        var food_price :TextView? = null
        var food_desc :TextView? = null
        var food_rating :ImageView? = null
    }

}