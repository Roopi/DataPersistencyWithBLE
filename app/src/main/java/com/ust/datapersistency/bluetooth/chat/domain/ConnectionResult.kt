package com.ust.datapersistency.bluetooth.chat.domain

sealed interface ConnectionResult {
    object ConnectionEstablished: ConnectionResult
    data class Failure(val message: String) : ConnectionResult
}