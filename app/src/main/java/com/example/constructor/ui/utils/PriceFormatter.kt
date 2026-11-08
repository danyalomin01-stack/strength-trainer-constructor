package com.example.constructor.ui.utils

import java.text.NumberFormat
import java.util.Locale

fun formatPrice(price: Number): String{
    return NumberFormat.getNumberInstance().format(price)
}