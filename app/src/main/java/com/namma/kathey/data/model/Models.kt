package com.namma.kathey.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "heroes")
data class Hero(
    @PrimaryKey val id: Int,
    val nameEn: String,
    val nameKn: String,
    val districtId: Int,
    val categoryEn: String,
    val categoryKn: String,
    val birthYear: String,
    val deathYear: String,
    val shortBioEn: String,
    val shortBioKn: String,
    val storyPagesEn: String,
    val storyPagesKn: String,
    val quizQuestionsJson: String,
    val statueLocation: String,
    val statueDescEn: String,
    val statueDescKn: String,
    val colorHex: String,
    val emojiIcon: String
)

@Entity(tableName = "districts")
data class District(
    @PrimaryKey val id: Int,
    val nameEn: String,
    val nameKn: String,
    val regionEn: String,
    val colorHex: String
)

@Entity(tableName = "badges")
data class Badge(
    @PrimaryKey val heroId: Int,
    val heroNameEn: String,
    val heroNameKn: String,
    val earnedAt: Long,
    val score: Int
)

data class QuizQuestion(
    val questionEn: String,
    val questionKn: String,
    val optionsEn: List<String>,
    val optionsKn: List<String>,
    val correctIndex: Int
)
