package com.example.kalavidara_balaga.model

data class Troupe(
    val id: String = "",
    val name: String = "",
    val artForm: String = "",
    val district: String = "",
    val leadContact: String = "",
    val groupPhotoUrl: String = "",
    val portfolioUrls: List<String> = emptyList(),
    val equipment: String = "",
    val description: String = "",
    val videoLinks: List<String> = emptyList()
)
