package com.example.animals

data class Animal(val name: String, val sound: String, val imageRes: Int, val fact: String, val silhouetteRes: Int)

val animals = listOf(
    Animal("Лиса", "Тяв-тяв", R.drawable.fox, "Лисы очень хитрые!", R.drawable.fox_silhouette),
    Animal("Собака", "Гав-гав", R.drawable.dog, "Собаки — лучшие друзья человека!", R.drawable.dog_silhouette),
    Animal("Кот", "Мяу-мяу", R.drawable.cat, "Коты любят спать!", R.drawable.cat_silhouette),
    Animal("Корова", "Муу-муу", R.drawable.cow, "Коровы дают молоко!", R.drawable.cow_silhouette),
    Animal("Свинка", "Хрю-хрю", R.drawable.pig, "Свинки любят грязь!", R.drawable.pig_silhouette),
    Animal("Петух", "Ку-ка-ре-ку", R.drawable.rooster, "Петухи будят утром!", R.drawable.rooster_silhouette),
    Animal("Курица", "Ко-ко-ко", R.drawable.chicken, "Курицы несут яйца!", R.drawable.chicken_silhouette),
    Animal("Утка", "Кря-кря", R.drawable.duck, "Утки плавают!", R.drawable.duck_silhouette),
    Animal("Лошадь", "И-го-го", R.drawable.horse, "Лошади быстрые!", R.drawable.horse_silhouette)
)