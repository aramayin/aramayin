package com.aramayin.app

import android.telecom.Call
import android.telecom.CallScreeningService

class EngellemeServisi : CallScreeningService() {
    override fun onScreenCall(callDetails: Call.Details) {
        val numara = callDetails.handle?.schemeSpecificPart ?: ""
        val son10 = numara.filter { it.isDigit() }.takeLast(10)
        val kara = getSharedPreferences("aramayin", MODE_PRIVATE)
            .getStringSet("kara", emptySet()) ?: emptySet()
        val engelle = son10.isNotEmpty() && kara.any {
            it.substringAfter("|").filter { c -> c.isDigit() }.takeLast(10) == son10
        }
        val cevap = CallResponse.Builder()
            .setDisallowCall(engelle)
            .setRejectCall(engelle)
            .setSkipCallLog(false)
            .setSkipNotification(engelle)
            .build()
        respondToCall(callDetails, cevap)
    }
}
