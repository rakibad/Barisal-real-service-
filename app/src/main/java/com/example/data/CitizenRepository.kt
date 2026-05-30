package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class CitizenRepository(private val citizenDao: CitizenDao) {

    val allNews: Flow<List<NewsArticle>> = citizenDao.getAllNewsArticles()
    val allReports: Flow<List<CitizenReport>> = citizenDao.getAllCitizenReports()
    val allDonors: Flow<List<BloodDonor>> = citizenDao.getAllBloodDonors()
    val activeAlerts: Flow<List<PinnedAlert>> = citizenDao.getAllActiveAlerts()

    suspend fun insertNews(article: NewsArticle) = withContext(Dispatchers.IO) {
        citizenDao.insertNewsArticle(article)
    }

    suspend fun deleteNews(article: NewsArticle) = withContext(Dispatchers.IO) {
        citizenDao.deleteNewsArticle(article)
    }

    suspend fun insertReport(report: CitizenReport) = withContext(Dispatchers.IO) {
        citizenDao.insertCitizenReport(report)
    }

    suspend fun updateReport(report: CitizenReport) = withContext(Dispatchers.IO) {
        citizenDao.updateCitizenReport(report)
    }

    suspend fun deleteReport(report: CitizenReport) = withContext(Dispatchers.IO) {
        citizenDao.deleteCitizenReport(report)
    }

    suspend fun insertDonor(donor: BloodDonor) = withContext(Dispatchers.IO) {
        citizenDao.insertBloodDonor(donor)
    }

    suspend fun deleteDonor(donor: BloodDonor) = withContext(Dispatchers.IO) {
        citizenDao.deleteBloodDonor(donor)
    }

    suspend fun insertAlert(alert: PinnedAlert) = withContext(Dispatchers.IO) {
        citizenDao.insertPinnedAlert(alert)
    }

    suspend fun updateAlert(alert: PinnedAlert) = withContext(Dispatchers.IO) {
        citizenDao.updatePinnedAlert(alert)
    }

    suspend fun deleteAlert(alert: PinnedAlert) = withContext(Dispatchers.IO) {
        citizenDao.deletePinnedAlert(alert)
    }

    suspend fun populateInitialDataIfEmpty() = withContext(Dispatchers.IO) {
        val newsList = allNews.first()
        if (newsList.isEmpty()) {
            // Seed News Articles
            val sampleNews = listOf(
                NewsArticle(
                    title = "বরিশাল নৌবন্দরে নতুন আধুনিক লঞ্চ টার্মিনাল উদ্বোধন",
                    content = "কীর্তনখোলা নদীর তীরে নতুন আধুনিক তিন তলা বিশিষ্ট নৌ টার্মিনাল উদ্বোধনের মাধ্যমে দক্ষিণবঙ্গবাসীর দীর্ঘদিনের স্বপ্ন পূরণ হতে যাচ্ছে। এটি ডিজিটাল ইনফরমেশন স্ক্রিন এবং ওয়াইফাই জোন সম্বলিত আধুনিক সেবা নিশ্চিত করবে।",
                    category = "বরিশাল",
                    dateStr = "৩০ মে, ২০২৬",
                    imageUrlName = "port"
                ),
                NewsArticle(
                    title = "ভোলা ইলিশা লঞ্চ ঘাটে নদী ভাঙন রোধে সিসি ব্লক স্থাপন শুরু",
                    content = "ভোলার ইলিশা ফেরি ঘাট ও তৎসংলগ্ন মেঘনা নদীর পানি বৃদ্ধির কারণে যে তীর ভাঙন দেখা দিয়েছিল, তা রোধে সরকারি দুর্যোগ বরাদ্দ থেকে বিশেষ সিসি ব্লক স্থাপন শুরু করার নির্দেশ দেয়া হয়েছে। স্থানীয় পানি উন্নয়ন বোর্ড কাজ তদারকি করছে।",
                    category = "ভোলা",
                    dateStr = "২৯ মে, ২০২৬",
                    imageUrlName = "river"
                ),
                NewsArticle(
                    title = "পটুয়াখালী বিজ্ঞান ও প্রযুক্তি বিশ্ববিদ্যালয়ে ভর্তি পরীক্ষা আগামী ৫ জুন শুরু",
                    content = "পবিপ্রবি-র ২০২৬ শিক্ষাবর্ষের স্নাতক প্রথম বর্ষ ভর্তি পরীক্ষার বিস্তারিত সূচী ও নির্দেশাবলী প্রকাশ করা হয়েছে। পরীক্ষা কেন্দ্রে যেকোনো ধরণের ইলেকট্রনিক ডিভাইস নিয়ে প্রবেশ নিষিদ্ধ করা হয়েছে। সংশ্লিষ্ট ওয়েবসাইটে ফলাফলসমূহ আপডেট দেয়া হবে।",
                    category = "সরকারি নোটিশ",
                    dateStr = "২৮ মে, ২০২৬",
                    imageUrlName = "university"
                ),
                NewsArticle(
                    title = "ঝালকাঠি পেয়ারা বাগান এলাকায় পর্যটকদের সার্বিক সুরক্ষায় পুলিশ মোতায়েন",
                    content = "ভীমরুলী ও সংলগ্ন এলাকায় ঝালকাঠির সনাতন ভাসমান পেয়ারা বাগান পরিদর্শনে আসা পর্যটকদের সুবিধার্থে ও সার্বিক নিরাপত্তার জন্য বরিশাল রিজিওনাল ট্যুরিস্ট পুলিশ দল নিয়োগ করা হয়েছে। ভাসমান বাজারে নিয়মিত পেট্রোল ডিউটি থাকবে।",
                    category = "ঝালকাঠি",
                    dateStr = "২৭ মে, ২০২৬",
                    imageUrlName = "tourism"
                ),
                NewsArticle(
                    title = "পিরোজপুরে কৃষকদের জন্য সার ও বীজ বিতরণ কর্মসূচির শুভ উদ্বোধন",
                    content = "পিরোজপুর কৃষি সম্প্রসারণ অধিদপ্তরের উদ্যোগে স্থানীয় ক্ষুদ্র ও প্রান্তিক কৃষকদের মাঝে বিনামূল্যে আউশ ধান বীজ ও আধুনিক উন্নত সার বিতরণ কর্মসূচি শুরু হয়েছে। বরিশাল বিভাগীয় কমিশনার প্রধান অতিথি হিসেবে এতে উপস্থিত ছিলেন।",
                    category = "পিরোজপুর",
                    dateStr = "২৬ মে, ২০২৬",
                    imageUrlName = "farming"
                )
            )
            for (article in sampleNews) {
                citizenDao.insertNewsArticle(article)
            }

            // Seed Blood Donors
            val sampleDonors = listOf(
                BloodDonor(name = "আরিফুল ইসলাম রাজু", bloodGroup = "A+", area = "বরিশাল সদর", phone = "01712345678", whatsapp = "8801712345678"),
                BloodDonor(name = "তানজিলা রহমান নিশু", bloodGroup = "O+", area = "চরফ্যাশন, ভোলা", phone = "01812345678", whatsapp = "8801812345678"),
                BloodDonor(name = "মেহেদী হাসান সাকিব", bloodGroup = "B+", area = "পটুয়াখালী সদর", phone = "01912345678", whatsapp = "8801912345678"),
                BloodDonor(name = "আব্দুর রহমান", bloodGroup = "AB+", area = "নলছিটি, ঝালকাঠি", phone = "01512345678", whatsapp = "8801512345678"),
                BloodDonor(name = "জেসমিন আক্তার", bloodGroup = "O-", area = "পিরোজপুর সদর", phone = "01612345678", whatsapp = "8801612345678")
            )
            for (donor in sampleDonors) {
                citizenDao.insertBloodDonor(donor)
            }

            // Seed Active Alerts
            val sampleAlerts = listOf(
                PinnedAlert(
                    alertType = "Storm",
                    title = "কীর্তনখোলা ও মেঘনা নদীতে ২ নম্বর নৌ সতর্ক সংকেত",
                    message = "আবহাওয়া দপ্তরের তথ্যমতে মৌসুমী নিম্নচাপের কারনে বরিশাল ও সংলগ্ন উপকূলবর্তী অঞ্চলে ভারী বৃষ্টিপাত ও দমকা হাওয়া বয়ে যেতে পারে। নদী বন্দরে ২ নম্বর সংকেত দেখাতে বলা হয়েছে।",
                    severity = "লাল সতর্কবার্তা"
                ),
                PinnedAlert(
                    alertType = "River Water",
                    title = "জোয়ারের পানিতে কীর্তনখোলা নদীর পানি বৃদ্ধি",
                    message = "পূর্ণিমার প্রভাবে বরিশাল সংলগ্ন নদ-নদীর জোয়ারের পানি বিপৎসীমার ১৫ সেমি উপর দিয়ে প্রবাহিত হচ্ছে। নিম্নাঞ্চলের বাসিন্দাদের সতর্ক থাকতে অনুরোধ জানানো হচ্ছে।",
                    severity = "হলুদ সতর্কবার্তা"
                )
            )
            for (alert in sampleAlerts) {
                citizenDao.insertPinnedAlert(alert)
            }

            // Add an initial Citizen Report so the Admin/Citizen dashboard is populated
            val sampleReport = CitizenReport(
                reporterName = "মোঃ হাবিবুর রহমান",
                reporterPhone = "01787654321",
                category = "সড়ক সংস্কার",
                description = "বরিশাল সদর হাসপাতালের সামনের প্রধান সড়কে বড় একটি গর্ত তৈরি হয়েছে। এর ফলে প্রতিদিন অ্যাম্বুলেন্সসহ সাধারণ মানুষের যাতায়াতে মারাত্মক ব্যাঘাত ঘটছে এবং প্রায়শই দুর্ঘটনা ঘটছে। দ্রুত সংস্কার প্রত্যাশা করছি।",
                location = "সদর হাসপাতাল রোড, বরিশাল",
                status = "Pending",
                dateStr = "৩০ মে, ২০২৬"
            )
            citizenDao.insertCitizenReport(sampleReport)
        }
    }
}
