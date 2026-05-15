package com.namma.kathey.data.dao

import androidx.room.*
import com.namma.kathey.data.model.Badge
import com.namma.kathey.data.model.District
import com.namma.kathey.data.model.Hero
import kotlinx.coroutines.flow.Flow

@Dao
interface HeroDao {
    @Query("SELECT * FROM heroes ORDER BY nameEn ASC")
    fun getAllHeroes(): Flow<List<Hero>>

    @Query("SELECT * FROM heroes WHERE districtId = :districtId ORDER BY nameEn ASC")
    fun getHeroesByDistrict(districtId: Int): Flow<List<Hero>>

    @Query("SELECT * FROM heroes WHERE id = :id")
    suspend fun getHeroById(id: Int): Hero?

    @Query("SELECT * FROM heroes WHERE lower(nameEn) LIKE '%'||lower(:q)||'%' OR lower(nameKn) LIKE '%'||lower(:q)||'%'")
    suspend fun searchHeroes(q: String): List<Hero>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(heroes: List<Hero>)

    @Query("SELECT COUNT(*) FROM heroes")
    suspend fun count(): Int
}

@Dao
interface DistrictDao {
    @Query("SELECT * FROM districts ORDER BY nameEn ASC")
    fun getAllDistricts(): Flow<List<District>>

    @Query("SELECT * FROM districts WHERE id = :id")
    suspend fun getDistrictById(id: Int): District?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(districts: List<District>)

    @Query("SELECT COUNT(*) FROM districts")
    suspend fun count(): Int
}

@Dao
interface BadgeDao {
    @Query("SELECT * FROM badges ORDER BY earnedAt DESC")
    fun getAllBadges(): Flow<List<Badge>>

    @Query("SELECT * FROM badges WHERE heroId = :heroId")
    suspend fun getBadgeForHero(heroId: Int): Badge?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBadge(badge: Badge)

    @Query("SELECT COUNT(*) FROM badges")
    fun badgeCount(): Flow<Int>
}
