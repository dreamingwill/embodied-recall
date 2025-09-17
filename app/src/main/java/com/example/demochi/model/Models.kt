package com.example.demochi.model

data class Scene(
    val id: String,
    val name: String,
    val emoji: String
)

data class Moment(
    val id: Int,
    val time: String,
    val action: String,
    val imageUrl: String
)

object MockData {
    val scenes = listOf(
        Scene("workout", "Workout", "💪"),
        Scene("party", "Party", "🎉"),
        Scene("badminton", "Badminton", "🏸"),
        Scene("family", "Family Time", "👨‍👩‍👧‍👦"),
        Scene("food", "Foodie", "🍽️"),
        Scene("travel", "Travel", "✈️")
    )

    val moments = mapOf(
        "badminton" to listOf(
            Moment(1, "3:25 PM", "High-five, Laughing", "https://placehold.co/600x400/a0c4ff/ffffff?text=Badminton+Moment+1"),
            Moment(2, "3:28 PM", "Waving Hand", "https://placehold.co/600x400/bde0fe/ffffff?text=Badminton+Moment+2"),
            Moment(3, "3:31 PM", "Jumping Smash", "https://placehold.co/600x400/caffbf/ffffff?text=Badminton+Moment+3")
        ),
        "party" to listOf(
            Moment(4, "7:15 PM", "Cheers", "https://placehold.co/600x400/ffc6ff/ffffff?text=Party+Moment+1"),
            Moment(5, "7:40 PM", "Big Laugh", "https://placehold.co/600x400/ffd6a5/ffffff?text=Party+Moment+2")
        ),
        "default" to listOf(
            Moment(6, "10:05 AM", "Surprised Look", "https://placehold.co/600x400/fdffb6/ffffff?text=Special+Moment"),
            Moment(7, "10:12 AM", "Focused Look", "https://placehold.co/600x400/ffadad/ffffff?text=Special+Moment")
        )
    )
}
