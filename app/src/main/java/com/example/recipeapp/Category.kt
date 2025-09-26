package com.example.recipeapp

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Category(
    val idCategory: String,
    var strCategory:String,
    var strCategoryThumb: String,
    val strCategoryDescription: String
): Parcelable

data class CategoriesResponse(val categories: List<Category>)
