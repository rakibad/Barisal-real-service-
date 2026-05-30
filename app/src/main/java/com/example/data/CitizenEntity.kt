package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "news_articles")
data class NewsArticle(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val content: String,
    val category: String, // বরিশাল, ভোলা, পটুয়াখালী, পিরোজপুর, ঝালকাঠি, বরগুনা, সরকারি নোটিশ
    val dateStr: String,
    val imageUrlName: String = "", // for icons/placeholders
    val isPinned: Boolean = false
) : Serializable

@Entity(tableName = "citizen_reports")
data class CitizenReport(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val reporterName: String,
    val reporterPhone: String,
    val category: String, // সড়ক সংস্কার, ড্রেনেজ ও আবর্জনা, বিদ্যুৎ সমস্যা, অবৈধ দখল, স্বাস্থ্য সেবা, অন্যান্য
    val description: String,
    val location: String, // উপজেলা/এলাকা
    val photoUri: String = "",
    val status: String = "Pending", // Pending, Solved, Rejected
    val dateStr: String
) : Serializable

@Entity(tableName = "blood_donors")
data class BloodDonor(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val bloodGroup: String, // A+, A-, B+, B-, AB+, AB-, O+, O-
    val area: String, // বরিশাল সদর, নলছিটি, পটুয়াখালী ইত্যাদি
    val phone: String,
    val whatsapp: String = "",
    val isAvailable: Boolean = true
) : Serializable

@Entity(tableName = "pinned_alerts")
data class PinnedAlert(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val alertType: String, // Storm, Flood, River, School
    val title: String,
    val message: String,
    val severity: String, // লাল সতর্কবার্তা, হলুদ সতর্কবার্তা, সাধারণ
    val isActive: Boolean = true,
    val timestamp: Long = System.currentTimeMillis()
) : Serializable
