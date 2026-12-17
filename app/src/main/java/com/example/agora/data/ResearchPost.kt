package com.example.agora.data

import androidx.annotation.DrawableRes
import com.example.agora.R

/**
 * Модель наукової публікації у стрічці Agora.
 */
data class ResearchPost(
    val title: String,
    val category: String,
    val description: String,
    val author: String,
    val publishedAt: String,
    @DrawableRes val imageRes: Int,
    val likes: Int,
    val comments: Int
)

/**
 * Демонстраційні публікації для головного екрана.
 */
val sampleResearchPosts = listOf(

    ResearchPost(
        title = "Нейронні мережі та механізми навчання",
        category = "Нейронаука",
        description = "Дослідження адаптивних механізмів навчання " +
                "та обробки інформації за допомогою нейронних мереж.",
        author = "Олена Коваль",
        publishedAt = "12 грудня 2026",
        imageRes = R.drawable.research_neuroscience,
        likes = 24,
        comments = 8
    ),

    ResearchPost(
        title = "Автоматизація аналізу програмних проєктів",
        category = "Комп'ютерні науки",
        description = "Дослідження підходів до автоматичного " +
                "аналізу структури програмного забезпечення.",
        author = "Максим Шевченко",
        publishedAt = "10 грудня 2026",
        imageRes = R.drawable.research_software,
        likes = 18,
        comments = 5
    ),

    ResearchPost(
        title = "Молекулярні механізми клітинної адаптації",
        category = "Біологія",
        description = "Огляд молекулярних процесів, які забезпечують " +
                "адаптацію клітин до змін навколишнього середовища.",
        author = "Андрій Мельник",
        publishedAt = "8 грудня 2026",
        imageRes = R.drawable.research_biology,
        likes = 31,
        comments = 11
    )
)
