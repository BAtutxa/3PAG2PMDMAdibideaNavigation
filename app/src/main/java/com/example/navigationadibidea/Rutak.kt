package com.example.navigationadibidea

import kotlinx.serialization.Serializable

@Serializable
object HomeRoute
@Serializable
data class DetailRoute (
    val moduleName: String,
    val hours: Int
)