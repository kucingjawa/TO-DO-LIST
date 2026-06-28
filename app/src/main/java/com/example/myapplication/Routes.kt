package com.example.myapplication

import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    data object Login : Route

    @Serializable
    data object List : Route

    @Serializable
    data object Add : Route

    @Serializable
    data class Detail(val id: Int, val title: String) : Route
}
