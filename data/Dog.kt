package com.example.woof.data

data class Dog(
    val name: String,
    val age: Int,
    val hobby: String,
    val emoji: String
)

val dogs = listOf(
    Dog("Koda", 2, "Le gusta correr por el parque y perseguir hojas.", "🐕"),
    Dog("Lola", 4, "Su pasatiempo favorito es dormir al sol.", "🐶"),
    Dog("Frankie", 1, "Le encanta aprender trucos nuevos.", "🦮"),
    Dog("Nox", 8, "Disfruta de paseos tranquilos al atardecer.", "🐕‍🦺"),
    Dog("Faye", 3, "Le gusta jugar con pelotas y hacer amigos.", "🐩"),
    Dog("Bella", 5, "Adora las excursiones y los premios.", "🐾")
)
