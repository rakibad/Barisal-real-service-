package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CitizenDao {
    // News Articles
    @Query("SELECT * FROM news_articles ORDER BY isPinned DESC, id DESC")
    fun getAllNewsArticles(): Flow<List<NewsArticle>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNewsArticle(article: NewsArticle)

    @Delete
    suspend fun deleteNewsArticle(article: NewsArticle)

    // Citizen Reports
    @Query("SELECT * FROM citizen_reports ORDER BY id DESC")
    fun getAllCitizenReports(): Flow<List<CitizenReport>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCitizenReport(report: CitizenReport)

    @Update
    suspend fun updateCitizenReport(report: CitizenReport)

    @Delete
    suspend fun deleteCitizenReport(report: CitizenReport)

    // Blood Donors
    @Query("SELECT * FROM blood_donors ORDER BY name ASC")
    fun getAllBloodDonors(): Flow<List<BloodDonor>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBloodDonor(donor: BloodDonor)

    @Delete
    suspend fun deleteBloodDonor(donor: BloodDonor)

    // Pinned Alerts
    @Query("SELECT * FROM pinned_alerts WHERE isActive = 1 ORDER BY timestamp DESC")
    fun getAllActiveAlerts(): Flow<List<PinnedAlert>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPinnedAlert(alert: PinnedAlert)

    @Update
    suspend fun updatePinnedAlert(alert: PinnedAlert)

    @Delete
    suspend fun deletePinnedAlert(alert: PinnedAlert)
}
