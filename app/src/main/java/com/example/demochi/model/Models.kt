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
    val imageUrl: String,
    val videoUrl: String? = null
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
            Moment(1, "3:25 PM", "High-five, Laughing", 
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/badminton1.png",
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/4031B995-25E6-449D-B415-44F285A584EB.mp4"),
            Moment(2, "3:28 PM", "Waving Hand", 
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/badminton2.png",
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/IMG_4307.mov")
        ),
        "party" to listOf(
            Moment(3, "7:15 PM", "Cheers", 
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/party1.png",
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/4031B995-25E6-449D-B415-44F285A584EB.mp4"),
            Moment(4, "7:40 PM", "Big Laugh", 
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/party2.png",
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/IMG_4307.mov")
        ),
        "workout" to listOf(
            Moment(5, "6:30 AM", "Intense Training", 
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/workout1.png",
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/4031B995-25E6-449D-B415-44F285A584EB.mp4"),
            Moment(6, "6:45 AM", "Achievement Moment", 
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/workout2.png",
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/IMG_4307.mov")
        ),
        "food" to listOf(
            Moment(7, "12:30 PM", "Delicious Meal", 
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/foodie1.png",
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/4031B995-25E6-449D-B415-44F285A584EB.mp4"),
            Moment(8, "1:15 PM", "Food Appreciation", 
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/foodie2.png",
                   "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/IMG_4307.mov")
        ),
        "default" to listOf(
            Moment(9, "10:05 AM", "Surprised Look", "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/badminton1.png"),
            Moment(10, "10:12 AM", "Focused Look", "https://zrh-personal.oss-cn-shanghai.aliyuncs.com/EmbodiedRecallDemo/party1.png")
        )
    )
}
