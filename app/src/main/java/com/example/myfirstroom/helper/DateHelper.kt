package com.example.myfirstroom.helper

import java.sql.Date
import java.text.SimpleDateFormat
import java.util.Locale

object DateHelper {
    fun getCurrentDate(): String {
        val dateFormat = SimpleDateFormat(
            "yyyy/MM/dd HH:mm:ss", Locale.getDefault()
        )
        val date = Date()
        return dateFormat.format(date)
    }
}