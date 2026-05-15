package com.namma.kathey.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.namma.kathey.data.dao.BadgeDao
import com.namma.kathey.data.dao.DistrictDao
import com.namma.kathey.data.dao.HeroDao
import com.namma.kathey.data.model.Badge
import com.namma.kathey.data.model.District
import com.namma.kathey.data.model.Hero

@Database(
    entities = [Hero::class, District::class, Badge::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun heroDao(): HeroDao
    abstract fun districtDao(): DistrictDao
    abstract fun badgeDao(): BadgeDao

    companion object {
        const val DATABASE_NAME = "namma_kathey.db"
    }
}
