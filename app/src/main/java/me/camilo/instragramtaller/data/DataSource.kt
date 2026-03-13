// data/DataSource.kt
package me.camilo.instragramtaller.data

import me.camilo.instragramtaller.model.Post
import me.camilo.instragramtaller.model.Story

object DataSource {

    fun getPosts(): List<Post> = listOf(
        Post(id = 1, username = "android_developer", profileImageUrl = "https://picsum.photos/seed/user1/200/200", imageUrl = "https://picsum.photos/seed/post1/800/800", likes = 1_204, caption = "Explorando Jetpack Compose 🚀 #Android #Kotlin"),
        Post(id = 2, username = "kotlin_ninja", profileImageUrl = "https://picsum.photos/seed/user2/200/200", imageUrl = "https://picsum.photos/seed/post2/800/800", likes = 847, caption = "Data classes son la mejor feature de Kotlin ❤️", isLiked = true),
        Post(id = 3, username = "compose_ui", profileImageUrl = "https://picsum.photos/seed/user3/200/200", imageUrl = "https://picsum.photos/seed/post3/800/800", likes = 3_456, caption = "Material3 + Compose = perfecta combinación 🎨"),
        Post(id = 4, username = "google_devs", profileImageUrl = "https://picsum.photos/seed/user4/200/200", imageUrl = "https://picsum.photos/seed/post4/800/800", likes = 12_891, caption = "Android 15 trae increíbles mejoras de performance! 🖥️"),
        Post(id = 5, username = "mobile_craft", profileImageUrl = "https://picsum.photos/seed/user5/200/200", imageUrl = "https://picsum.photos/seed/post5/800/800", likes = 629, caption = "LazyColumn vs RecyclerView: ¿cuál prefieres? 🤔"),
        Post(id = 6, username = "ux_android", profileImageUrl = "https://picsum.photos/seed/user6/200/200", imageUrl = "https://picsum.photos/seed/post6/800/800", likes = 2_103, caption = "Animaciones fluidas con animateAsState 🌊", isLiked = true),
        Post(id = 7, username = "dev_colombia", profileImageUrl = "https://picsum.photos/seed/user7/200/200", imageUrl = "https://picsum.photos/seed/post7/800/800", likes = 445, caption = "Coil hace super fácil cargar imágenes en Compose 🖼️"),
        // Posts 8, 9, 10 — el PDF pide tus propios usernames y captions
        Post(id = 8, username = "camilo_dev", profileImageUrl = "https://picsum.photos/seed/user8/200/200", imageUrl = "https://picsum.photos/seed/post8/800/800", likes = 980, caption = "Aprendiendo Jetpack Compose paso a paso 💪"),
        Post(id = 9, username = "kotlin_col", profileImageUrl = "https://picsum.photos/seed/user9/200/200", imageUrl = "https://picsum.photos/seed/post9/800/800", likes = 1_560, caption = "Coroutines + Flow = combo perfecto 🔥"),
        Post(id = 10, username = "android_co", profileImageUrl = "https://picsum.photos/seed/user10/200/200", imageUrl = "https://picsum.photos/seed/post10/800/800", likes = 3_201, caption = "Clean Architecture en Android 🏛️")
    )

    fun getStories(): List<Story> = listOf(
        Story(id = 1, username = "Tu historia", profileImageUrl = "", hasSeen = false),
        Story(id = 2, username = "android_dev", profileImageUrl = "https://picsum.photos/seed/s2/200/200"),
        Story(id = 3, username = "kotlin_fan", profileImageUrl = "https://picsum.photos/seed/s3/200/200"),
        Story(id = 4, username = "google_io", profileImageUrl = "https://picsum.photos/seed/s4/200/200", hasSeen = true),
        // Stories 5, 6, 7 — el PDF pide tus propios usernames
        Story(id = 5, username = "camilo_dev", profileImageUrl = "https://picsum.photos/seed/s5/200/200"),
        Story(id = 6, username = "compose_fan", profileImageUrl = "https://picsum.photos/seed/s6/200/200", hasSeen = true),
        Story(id = 7, username = "mobile_co", profileImageUrl = "https://picsum.photos/seed/s7/200/200")
    )
}