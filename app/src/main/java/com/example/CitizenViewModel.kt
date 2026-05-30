package com.example

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CitizenViewModel(private val repository: CitizenRepository) : ViewModel() {

    // Selected App Tab
    // "dashboard", "guides", "blood", "reports", "admin"
    private val _currentTab = MutableStateFlow("dashboard")
    val currentTab: StateFlow<String> = _currentTab.asStateFlow()

    // Blood Service states
    private val _selectedBloodGroup = MutableStateFlow("All")
    val selectedBloodGroup: StateFlow<String> = _selectedBloodGroup.asStateFlow()

    // News category filter
    private val _selectedNewsCategory = MutableStateFlow("All")
    val selectedNewsCategory: StateFlow<String> = _selectedNewsCategory.asStateFlow()

    private val _newsSearchQuery = MutableStateFlow("")
    val newsSearchQuery: StateFlow<String> = _newsSearchQuery.asStateFlow()

    // Citizen Care Guides Category
    // "NID", "Birth", "Passport", "GovtOffice"
    private val _currentGuideCategory = MutableStateFlow("NID")
    val currentGuideCategory: StateFlow<String> = _currentGuideCategory.asStateFlow()

    // Local service directory category
    // "All", "Plumber", "Electrician", "Driver", "Courier", "Shops"
    private val _selectedDirectoryCategory = MutableStateFlow("All")
    val selectedDirectoryCategory: StateFlow<String> = _selectedDirectoryCategory.asStateFlow()

    // Admin Credentials
    private val _isAdminAuthenticated = MutableStateFlow(false)
    val isAdminAuthenticated: StateFlow<Boolean> = _isAdminAuthenticated.asStateFlow()

    private val _adminLoginError = MutableStateFlow("")
    val adminLoginError: StateFlow<String> = _adminLoginError.asStateFlow()

    // Room DB Live Flows
    val newsArticles: StateFlow<List<NewsArticle>> = repository.allNews
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allDonors: StateFlow<List<BloodDonor>> = repository.allDonors
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val activeAlerts: StateFlow<List<PinnedAlert>> = repository.activeAlerts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val citizenReports: StateFlow<List<CitizenReport>> = repository.allReports
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Emergency hotline numbers list
    val emergencyHotlines = listOf(
        EmergencyContact("জাতীয় তথ্য সেবা", "৩৩৩", "জরুরী সরকারি সেবা"),
        EmergencyContact("জাতীয় জরুরী সেবামূলক ও সহায়তা", "৯৯৯", "পুলিশ, ফায়ার সার্ভিস ও অ্যাম্বুলেন্স"),
        EmergencyContact("নারী ও শিশু নির্যাতন প্রতিরোধ সেল", "১০৯", "নির্যাতন প্রতিরোধ সাহায্য"),
        EmergencyContact("দুর্নীতি দমন কমিশন (দুদক)", "১০৬", "দুর্নীতি ও ঘুষ প্রতিরোধ"),
        EmergencyContact("বরিশাল মেট্রোপলিটন পুলিশ", "০১৩২০০১৬০২২", "বিভাগীয় পুলিশ কন্ট্রোল"),
        EmergencyContact("বরিশাল সদর হাসপাতাল", "০৪৩১২১৫৪০১৮", "জরুরী সেন্ট্রাল চিকিৎসালয়")
    )

    // Local services directory list
    val localServiceDirectoryList = listOf(
        LocalServiceProfile("মোঃ রাসেল মিয়া", "ইলেকট্রিশিয়ান", "নলছিটি, ঝালকাঠি", "01720000111", "8801720000111"),
        LocalServiceProfile("আলী আকবর", "ইলেকট্রিশিয়ান", "বরিশাল সদর", "01820000111", "8801820000111"),
        LocalServiceProfile("বিকাশ চন্দ্র রায়", "প্লাম্বার", "পিরোজপুর সদর", "01930000222", "8801930000222"),
        LocalServiceProfile("কৌশিক দত্ত", "প্লাম্বার", "বরিশাল সদর", "01530000222", "8801530000222"),
        LocalServiceProfile("মোঃ রফিক শিকদার", "ড্রাইভার (কার/মাইক্রো)", "পটুয়াখালী সদর", "01740000333", "8801740000333"),
        LocalServiceProfile("কামরুল হাসান", "ড্রাইভার (অ্যাম্বুলেন্স)", "বরিশাল সদর", "01640000333", "8801640000333"),
        LocalServiceProfile("করিম অ্যান্ড সন্স", "কুরিয়ার সার্ভিস প্রতিনিধি", "বরিশাল সদর", "01850000444", "8801850000444"),
        LocalServiceProfile("মেসার্স বরিশাল এন্টারপ্রাইজ", "স্থানীয় দোকান (মুদি ও হার্ডওয়্যার)", "বাংলা বাজার, বরিশাল", "01950000555", "8801950000555")
    )

    init {
        viewModelScope.launch {
            // Populate pre-filled database items for news, blood donors, and alerts
            repository.populateInitialDataIfEmpty()
        }
    }

    // App state modifiers
    fun selectTab(tab: String) {
        _currentTab.value = tab
    }

    fun setBloodGroupFilter(group: String) {
        _selectedBloodGroup.value = group
    }

    fun setNewsCategoryFilter(category: String) {
        _selectedNewsCategory.value = category
    }

    fun setNewsSearchQuery(query: String) {
        _newsSearchQuery.value = query
    }

    fun setGuideCategory(category: String) {
        _currentGuideCategory.value = category
    }

    fun setDirectoryCategory(category: String) {
        _selectedDirectoryCategory.value = category
    }

    // Database Actions
    fun submitReport(name: String, phone: String, category: String, text: String, location: String) {
        viewModelScope.launch {
            val banglaMonths = listOf("জানুয়ারি", "ফেব্রুয়ারি", "মার্চ", "এপ্রিল", "মে", "জুন", "জুলাই", "আগস্ট", "সেপ্টেম্বর", "অক্টোবর", "নভেম্বর", "ডিসেম্বর")
            val currentYearStr = "২০২৬"
            val formattedDate = "৩০০ মে, $currentYearStr" // Placeholder or formatted date based on current local time
            
            val newReport = CitizenReport(
                reporterName = name,
                reporterPhone = phone,
                category = category,
                description = text,
                location = location,
                status = "Pending",
                dateStr = formattedDate
            )
            repository.insertReport(newReport)
        }
    }

    fun submitDonor(name: String, group: String, area: String, phone: String, whatsapp: String) {
        viewModelScope.launch {
            val formattedWhatsapp = if (whatsapp.startsWith("0")) {
                "88$whatsapp"
            } else if (!whatsapp.startsWith("88") && whatsapp.isNotEmpty()) {
                "880$whatsapp"
            } else {
                whatsapp
            }
            val newDonor = BloodDonor(
                name = name,
                bloodGroup = group,
                area = area,
                phone = phone,
                whatsapp = formattedWhatsapp,
                isAvailable = true
            )
            repository.insertDonor(newDonor)
        }
    }

    // Admin Panel Methods
    fun loginAdmin(user: String, pass: String): Boolean {
        if (user.lowercase() == "admin" && pass == "12345") {
            _isAdminAuthenticated.value = true
            _adminLoginError.value = ""
            return true
        } else {
            _adminLoginError.value = "ভুল ইউজারনেম অথবা পাসওয়ার্ড!"
            return false
        }
    }

    fun logoutAdmin() {
        _isAdminAuthenticated.value = false
    }

    fun updateReportStatus(report: CitizenReport, newStatus: String) {
        viewModelScope.launch {
            val updated = report.copy(status = newStatus)
            repository.updateReport(updated)
        }
    }

    fun deleteCitizenReport(report: CitizenReport) {
        viewModelScope.launch {
            repository.deleteReport(report)
        }
    }

    fun deleteNewsArticle(article: NewsArticle) {
        viewModelScope.launch {
            repository.deleteNews(article)
        }
    }

    fun registerAdminNews(title: String, content: String, category: String) {
        viewModelScope.launch {
            val newArticle = NewsArticle(
                title = title,
                content = content,
                category = category,
                dateStr = "৩০ মে, ২০২৬",
                imageUrlName = "admin_news"
            )
            repository.insertNews(newArticle)
        }
    }

    fun registerAdminAlert(title: String, message: String, type: String, severity: String) {
        viewModelScope.launch {
            val newAlert = PinnedAlert(
                alertType = type,
                title = title,
                message = message,
                severity = severity,
                isActive = true
            )
            repository.insertAlert(newAlert)
        }
    }

    fun removeAlert(alert: PinnedAlert) {
        viewModelScope.launch {
            val updated = alert.copy(isActive = false)
            repository.updateAlert(updated)
        }
    }

    fun removeDonor(donor: BloodDonor) {
        viewModelScope.launch {
            repository.deleteDonor(donor)
        }
    }
}

// Support definitions
data class EmergencyContact(
    val name: String,
    val phone: String,
    val description: String
)

data class LocalServiceProfile(
    val name: String,
    val role: String,
    val area: String,
    val phone: String,
    val whatsapp: String
)

class CitizenViewModelFactory(private val repository: CitizenRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CitizenViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CitizenViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
