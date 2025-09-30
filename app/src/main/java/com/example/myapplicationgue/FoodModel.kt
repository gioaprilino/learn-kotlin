package com.example.myapplicationgue

class FoodModel {
    var food_name : String ? = null
    var food_image : Int ? = 0
    var food_price : String ? = null
    var food_desc : String ? = null
    var food_rating : Int ? = 0

    fun getFoodName():String{
        return food_name.toString()
    }

    fun setFoodName(name: String){
        this.food_name = name
    }

    fun getFoodImage(): Int? {
        return food_image
    }

    fun setFoodImage(image: Int){
        this.food_image = image
    }

    fun getFoodPrice():String{
        return food_price.toString()
    }

    fun setFoodPrice(price: String){
        this.food_price = price
    }

    fun getFoodDesc():String{
        return food_desc.toString()
    }

    fun setFoodDesc(desc: String){
        this.food_desc = desc
    }

    fun getFoodRating(): Int? {
        return food_rating
    }

    fun setFoodRating(rating: Int){
        this.food_rating = rating
    }




}