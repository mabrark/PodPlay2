package com.raywenderlich.podplay.util

import java.text.SimpleDateFormat
import java.util.Locale
import java.util.Date

object DateUtils {
    private val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US)
    private val outputFormat = SimpleDateFormat("MMM dd, yyyy", Locale.US)

    fun jsonDateToShortDate(date: String): String {
        return try {
            val parsedDate = inputFormat.parse(date)
            outputFormat.format(parsedDate!!)
        } catch (e: Exception) {
            ""
        }
    }

    fun xmlDateToDate(dateString: String?): Date {
        val date = dateString ?: return Date()
        val inFormat = SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.getDefault())
        return inFormat.parse(date) ?: Date()
    }


}