package com.example.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.CitizenViewModel
import com.example.EmergencyContact
import com.example.LocalServiceProfile
import com.example.data.*
import com.example.ui.theme.EmergencyRed
import com.example.ui.theme.PrimaryGovGreen
import com.example.ui.theme.SecondaryGovBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarishalCivicApp(viewModel: CitizenViewModel) {
    val context = LocalContext.current
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val activeAlerts by viewModel.activeAlerts.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Brush.radialGradient(listOf(Color(0xFFFFA000), Color(0xFFE65100))), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AssistantPhoto,
                                contentDescription = "Logo",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                "বরিশাল নাগরিক সেবা",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Text(
                                "বিভাগীয় তথ্য ও সহায়তা পোর্টাল",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                actions = {
                    IconButton(onClick = {
                        Toast.makeText(context, "ওয়েল্যান্ডে স্বাগতম: বরিশাল বিভাগীয় নাগরিক সেবা", Toast.LENGTH_LONG).show()
                    }) {
                        Icon(Icons.Default.Info, contentDescription = "তথ্য", tint = Color.White)
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(
                modifier = Modifier.testTag("bottom_nav_bar"),
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = currentTab == "dashboard",
                    onClick = { viewModel.selectTab("dashboard") },
                    icon = { Icon(if (currentTab == "dashboard") Icons.Default.Home else Icons.Outlined.Home, contentDescription = "হোম") },
                    label = { Text("হোম", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary
                    )
                )
                NavigationBarItem(
                    selected = currentTab == "guides",
                    onClick = { viewModel.selectTab("guides") },
                    icon = { Icon(if (currentTab == "guides") Icons.Default.MenuBook else Icons.Outlined.MenuBook, contentDescription = "তথ্য") },
                    label = { Text("গাইড ও তথ্য", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary
                    )
                )
                NavigationBarItem(
                    selected = currentTab == "blood",
                    onClick = { viewModel.selectTab("blood") },
                    icon = { Icon(if (currentTab == "blood") Icons.Default.Favorite else Icons.Outlined.FavoriteBorder, contentDescription = "রক্ত") },
                    label = { Text("রক্তসেবা", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary
                    )
                )
                NavigationBarItem(
                    selected = currentTab == "reports",
                    onClick = { viewModel.selectTab("reports") },
                    icon = { Icon(if (currentTab == "reports") Icons.Default.ReportProblem else Icons.Outlined.ReportProblem, contentDescription = "রিপোর্ট") },
                    label = { Text("অভিযোগ", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary
                    )
                )
                NavigationBarItem(
                    selected = currentTab == "admin",
                    onClick = { viewModel.selectTab("admin") },
                    icon = { Icon(if (currentTab == "admin") Icons.Default.AdminPanelSettings else Icons.Outlined.AdminPanelSettings, contentDescription = "অ্যাডমিন") },
                    label = { Text("অ্যাডমিন", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary
                    )
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Disaster Alerts Broadcast section
            AnimatedVisibility(
                visible = activeAlerts.isNotEmpty(),
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                if (activeAlerts.isNotEmpty()) {
                    val alert = activeAlerts.first()
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (alert.severity.contains("লাল")) EmergencyRed.copy(alpha = 0.15f) else Color(0xFFFFD54F).copy(alpha = 0.25f)
                        ),
                        border = androidx.compose.foundation.BorderStroke(
                            1.5.dp,
                            if (alert.severity.contains("লাল")) EmergencyRed else Color(0xFFF57F17)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .background(
                                        if (alert.severity.contains("লাল")) EmergencyRed else Color(0xFFF57F17),
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (alert.alertType == "Storm") Icons.Default.WbCloudy else Icons.Default.Warning,
                                    contentDescription = "সতর্কবার্তা",
                                    tint = Color.White,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Badge(
                                        containerColor = if (alert.severity.contains("লাল")) EmergencyRed else Color(0xFFE65100),
                                        contentColor = Color.White
                                    ) {
                                        Text(alert.severity, fontSize = 10.sp, modifier = Modifier.padding(4.dp, 2.dp))
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        alert.title,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = if (alert.severity.contains("লাল")) EmergencyRed else Color(0xFF3E2723)
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    alert.message,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                    }
                }
            }

            // Centralized Navigation switch board
            Box(modifier = Modifier.weight(1f)) {
                when (currentTab) {
                    "dashboard" -> DashboardScreen(viewModel)
                    "guides" -> GuidesScreen(viewModel)
                    "blood" -> BloodScreen(viewModel)
                    "reports" -> ReportsScreen(viewModel)
                    "admin" -> AdminScreen(viewModel)
                }
            }
        }
    }
}

// ==========================================
// 1. DASHBOARD SCREEN
// ==========================================
@Composable
fun DashboardScreen(viewModel: CitizenViewModel) {
    val context = LocalContext.current
    val newsArticles by viewModel.newsArticles.collectAsStateWithLifecycle()
    val newsSearchQuery by viewModel.newsSearchQuery.collectAsStateWithLifecycle()
    val selectedNewsCategory by viewModel.selectedNewsCategory.collectAsStateWithLifecycle()

    val categoriesList = listOf("All", "বরিশাল", "ভোলা", "পটুয়াখালী", "পিরোজপুর", "ঝালকাঠি", "সরকারি নোটিশ")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("dashboard_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Welcoming Banner Image
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.linearGradient(
                                colors = listOf(PrimaryGovGreen, SecondaryGovBlue)
                            )
                        )
                        .padding(16.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Column {
                        Text(
                            "বরিশাল বিভাগ নাগরিক পোর্টাল",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "ডিজিটাল নাগরিক তথ্য ও জরুরি সেবা কেন্দ্র",
                            fontSize = 13.sp,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(20.dp))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Icon(Icons.Default.LocationOn, "Location", tint = Color.Yellow, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("৬টি জেলা • ১টি বিভাগ", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Emergency Hotlines quick row
        item {
            Column {
                Text(
                    "জরুরী হটলাইন ডায়াল করুন (One-Tap Calling)",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val quickHotlines = listOf(
                        Triple("পুলিশ / ৯৯৯", "999", Icons.Default.LocalPolice),
                        Triple("সেবা / ৩৩৩", "333", Icons.Default.Info),
                        Triple("নারী নির্যাতন", "109", Icons.Default.PregnantWoman),
                        Triple("দুদক সেল", "106", Icons.Default.Gavel)
                    )
                    quickHotlines.forEach { (label, number, icon) ->
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number"))
                                    context.startActivity(dialIntent)
                                },
                            colors = CardDefaults.cardColors(containerColor = EmergencyRed.copy(alpha = 0.05f)),
                            border = androidx.compose.foundation.BorderStroke(1.dp, EmergencyRed)
                        ) {
                            Column(
                                modifier = Modifier
                                    .padding(8.dp)
                                    .fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Icon(icon, label, tint = EmergencyRed, modifier = Modifier.size(24.dp))
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    label,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    color = EmergencyRed
                                )
                            }
                        }
                    }
                }
            }
        }

        // News title section and Search
        item {
            Column {
                Text(
                    "বিভাগীয় সর্বশেষ খবর ও নোটিশ",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("news_search_input"),
                    value = newsSearchQuery,
                    onValueChange = { viewModel.setNewsSearchQuery(it) },
                    placeholder = { Text("খবর বা নোটিশ অনুসন্ধান করুন...", fontSize = 13.sp) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(categoriesList) { category ->
                        FilterChip(
                            selected = selectedNewsCategory == category,
                            onClick = { viewModel.setNewsCategoryFilter(category) },
                            label = { Text(category, fontSize = 12.sp) }
                        )
                    }
                }
            }
        }

        // News filter handling
        val filteredNews = newsArticles.filter { article ->
            val matchCategory = selectedNewsCategory == "All" || article.category == selectedNewsCategory
            val matchSearch = newsSearchQuery.isEmpty() ||
                    article.title.contains(newsSearchQuery, ignoreCase = true) ||
                    article.content.contains(newsSearchQuery, ignoreCase = true)
            matchCategory && matchSearch
        }

        if (filteredNews.isEmpty()) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.Announcement, "No News Found", tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(48.dp))
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            "কোনো খবর বা নোটিশ খুঁজে পাওয়া যায়নি!",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "অনুগ্রহ করে অন্য শব্দ ব্যবহার করে অনুসন্ধান করুন।",
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            items(filteredNews) { article ->
                NewsArticleCard(article)
            }
        }
    }
}

@Composable
fun NewsArticleCard(article: NewsArticle) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Detail Modal could exist */ },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Badge(
                    containerColor = SecondaryGovBlue.copy(alpha = 0.15f),
                    contentColor = SecondaryGovBlue
                ) {
                    Text(
                        article.category,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(6.dp, 3.dp)
                    )
                }
                Text(
                    article.dateStr,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                article.title,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                article.content,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                lineHeight = 18.sp
            )
        }
    }
}


// ==========================================
// 2. GUIDES & DIRECTORIES SCREEN
// ==========================================
@Composable
fun GuidesScreen(viewModel: CitizenViewModel) {
    val context = LocalContext.current
    val currentGuideCategory by viewModel.currentGuideCategory.collectAsStateWithLifecycle()
    val selectedDirectoryCategory by viewModel.selectedDirectoryCategory.collectAsStateWithLifecycle()

    val guideCategories = listOf(
        Triple("NID", "জাতীয় পরিচয়পত্র", Icons.Default.Badge),
        Triple("Birth", "জন্ম নিবন্ধন গাইড", Icons.Default.ChildCare),
        Triple("Passport", "পাসপোর্ট বুকলেট", Icons.Default.FlightTakeoff),
        Triple("Transport", "পরিবহন ও নোটিশ", Icons.Default.DirectionsBus)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("guides_screen")
    ) {
        Text(
            "নাগরিক সহায়তা গাইড ও ডিরেক্টরি",
            fontWeight = FontWeight.Bold,
            fontSize = 17.sp,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(10.dp))

        // Horizontal Category Tabs
        ScrollableTabRow(
            selectedTabIndex = guideCategories.map { it.first }.indexOf(currentGuideCategory).coerceAtLeast(0),
            edgePadding = 0.dp
        ) {
            guideCategories.forEach { (key, label, icon) ->
                Tab(
                    selected = currentGuideCategory == key,
                    onClick = { viewModel.setGuideCategory(key) },
                    icon = { Icon(icon, label, modifier = Modifier.size(20.dp)) },
                    text = { Text(label, fontSize = 12.sp, fontWeight = FontWeight.Bold) }
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))

        Box(modifier = Modifier.weight(1f)) {
            when (currentGuideCategory) {
                "NID" -> NidGuideView()
                "Birth" -> BirthGuideView()
                "Passport" -> PassportGuideView()
                "Transport" -> TransportNoticeView(viewModel)
            }
        }
    }
}

@Composable
fun NidGuideView() {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Card(colors = CardDefaults.cardColors(containerColor = PrimaryGovGreen.copy(alpha = 0.05f))) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("১. নতুন এনআইডি নিবন্ধনের সহজ ধাপসমূহ", fontWeight = FontWeight.Bold, color = PrimaryGovGreen, fontSize = 15.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("অনলাইনে services.nidw.gov.bd পোর্টালে গিয়ে নিবন্ধন ফরম পূরণ করুন। প্রয়োজনীয় স্ক্যান ও বায়োমেট্রিক প্রদানের মাধ্যমে জাতীয় পরিচয়পত্র সংগ্রহ করা সম্ভব।", fontSize = 13.sp)
                }
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("২. প্রয়োজনীয় কগজপত্র সমূহ (প্রুফ অব রেসিডেন্স)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("• এসএসসি বা সমমান পরীক্ষার সার্টিফিকেট\n• জন্ম নিবন্ধন সনদপত্রের কপি\n• বাবা/মায়ের এনআইডি কার্ডের অনুলিপি\n• হোল্ডিং ট্যাক্স রশিদ অথবা বিদ্যুৎ বিল রশিদ", fontSize = 13.sp, lineHeight = 20.sp)
                }
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("৩. সংশোধন ও তথ্য হালনাগাদ", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("যদি নামের বানানে ভুল বা ঠিকানা পরিবর্তন করতে হয়, তবে অনলাইনে ফি পরিশোধ সাপেক্ষে এফিডেভিট এবং রিলেটেড সাপোর্ট ডকুমেন্ট আপলোড করতে হবে। আবেদন অনুমোদনের পর ডিজিটাল কপি ডাউনলোড করুন।", fontSize = 13.sp)
                }
            }
        }
        item {
            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGovGreen)
            ) {
                Icon(Icons.Default.Download, "Download Guide PDF")
                Spacer(modifier = Modifier.width(8.dp))
                Text("NID ফরম ও নির্দেশিকা PDF ডাউনলোড")
            }
        }
    }
}

@Composable
fun BirthGuideView() {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Card(colors = CardDefaults.cardColors(containerColor = SecondaryGovBlue.copy(alpha = 0.05f))) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("১. নতুন জন্ম নিবন্ধন আবেদনের নিয়মাবলী", fontWeight = FontWeight.Bold, color = SecondaryGovBlue, fontSize = 15.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("জন্মের ৪৫ দিনের মধ্যে নবজাতকের পিতা/মাতাbdris.gov.bd ওয়েবসাইটে ভিজিট করে নতুন আবেদন দাখিল করবেন। ৪৬ দিন থেকে ৫ বছর পর্যন্ত আবেদনের জন্য ইপিআই কার্ড বা অন্য প্রমাণ লাগবে।", fontSize = 13.sp)
                }
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("২. কি কি প্রয়োজন হবে?", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("• টিকা দেওয়ার কার্ড বা ইপিআই টিকাদান কার্ডের অনুলিপি\n• মাতা ও পিতার অনলাইন জন্ম নিবন্ধন কার্ডের নম্বর\n• কর পরিশোধের রশিদ এবং হোল্ডিং নম্বর\n• প্রত্যয়নকারী কর্মকর্তার প্রত্যয়নপত্র", fontSize = 13.sp, lineHeight = 20.sp)
                }
            }
        }
        item {
            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = SecondaryGovBlue)
            ) {
                Icon(Icons.Default.Launch, "Apply Online")
                Spacer(modifier = Modifier.width(8.dp))
                Text("অনলাইন নিবন্ধন পোর্টালে প্রবেশ করুন")
            }
        }
    }
}

@Composable
fun PassportGuideView() {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("১. অনলাইনে ই-পাসপোর্ট আবেদন প্রসেস", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, fontSize = 15.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("বাংলাদেশ পাসপোর্টের অফিশিয়াল ওয়েবসাইট epassport.gov.bd-তে রেজিস্ট্রেশন করুন। আপনার জাতীয় পরিচয়পত্র বা অনলাইন জন্ম সনদ অনুযায়ী সকল ডাটা কেয়ারফুলি সাবমিট করতে হবে।", fontSize = 13.sp)
                }
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("২. ছবি ও বায়োমেট্রিক ফিঙ্গারপ্রিন্ট", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("অনলাইন স্লিপ প্রিন্টআউট করে নির্ধারিত পাসপোর্ট ব্যাংকে ফি প্রদান সম্পন্ন করুন। এরপর বরিশাল আঞ্চলিক পাসপোর্ট অফিসে সশরীরে উপস্থিত হয়ে ছবি ও ফিঙ্গারপ্রিন্ট সম্পন্ন করতে হবে।", fontSize = 13.sp)
                }
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = EmergencyRed.copy(alpha = 0.05f)), border = androidx.compose.foundation.BorderStroke(1.dp, EmergencyRed)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("জরুরী নির্দেশনা", fontWeight = FontWeight.Bold, color = EmergencyRed, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("পাসপোর্ট অফিসে যাওয়ার পূর্বে অনলাইন আবেদনের প্রিন্ট কপি, ব্যাংক জমার রসিদ এবং কগজপত্রের অরিজিনাল কপি ও ২ সেট সত্যায়িত ফটোকপি সাথে রাখতে ভুলবেন না।", fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun TransportNoticeView(viewModel: CitizenViewModel) {
    val context = LocalContext.current
    val emergencyHotlines = viewModel.emergencyHotlines
    val localServices = viewModel.localServiceDirectoryList

    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Launch info
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.DirectionsBoat, "River Port Transport", tint = SecondaryGovBlue, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("বরিশাল-ঢাকা লঞ্চ সময়সূচী ও ভাড়া", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = SecondaryGovBlue)
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("লঞ্চের ধরণ: এম.ভি সুরভী, অ্যাডভেঞ্চার, কীর্তনখোলা, সুন্দরবন\n• প্রস্থান কাল: প্রতিদিন সন্ধ্যা ৭:০০ ঘটিকা থেকে রাত ৯:০০ টা\n• ডেকের সাধারণ ভাড়া: ৩০০-৩৫০ টাকা\n• সিঙ্গেল কেবিন ভাড়া: ১২০০-১৫০০ টাকা\n• ডাবল কেবিন ভাড়া: ২২০০-২৫০০ টাকা", fontSize = 13.sp, lineHeight = 21.sp)
                }
            }
        }

        // Bus terminal info
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.DirectionsBus, "Bus Transport", tint = PrimaryGovGreen, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("নথুল্লাবাদ ও রূপাতলী বাস কাউন্টার", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = PrimaryGovGreen)
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("• হানিফ এন্টারপ্রাইজ: ০১৭৩০০০১১২২\n• সাকুরা পরিবহন: ০১৮৩০০০১১২২\n• গ্রীন লাইন স্পেশাল (পদ্মা সেতু রুটে এসি বাস): ০১৫৩০০০১১২২\n• লোকাল বাস সময়সূচী: প্রতি ১৫ মিনিট পর পর খুলনা, পটুয়াখালী, কুয়াকাটার উদ্দেশ্যে বাস রওনা হয়।", fontSize = 13.sp, lineHeight = 21.sp)
                }
            }
        }

        // Helplines & offices directory heading
        item {
            Text("স্থানীয় সেবামূলক ডিরেক্টরি (মিস্ত্রি, ড্রাইভার, দোকান ইত্যাদি)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }

        items(localServices) { profile ->
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(profile.name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text(profile.role, fontSize = 12.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.LocationOn, "Area", tint = Color.Gray, modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(profile.area, fontSize = 11.sp, color = Color.Gray)
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        IconButton(
                            onClick = {
                                val callIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${profile.phone}"))
                                context.startActivity(callIntent)
                            },
                            colors = IconButtonDefaults.iconButtonColors(containerColor = PrimaryGovGreen.copy(alpha = 0.1f))
                        ) {
                            Icon(Icons.Default.Call, "Call", tint = PrimaryGovGreen, modifier = Modifier.size(18.dp))
                        }
                        IconButton(
                            onClick = {
                                val url = "https://api.whatsapp.com/send?phone=${profile.whatsapp}"
                                val waIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                                context.startActivity(waIntent)
                            },
                            colors = IconButtonDefaults.iconButtonColors(containerColor = Color(0xFF25D366).copy(alpha = 0.1f))
                        ) {
                            Icon(Icons.Default.Chat, "WhatsApp", tint = Color(0xFF25D366), modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}


// ==========================================
// 3. BLOOD SUPPORT SERVICE
// ==========================================
@Composable
fun BloodScreen(viewModel: CitizenViewModel) {
    val context = LocalContext.current
    val allDonors by viewModel.allDonors.collectAsStateWithLifecycle()
    val selectedBloodGroup by viewModel.selectedBloodGroup.collectAsStateWithLifecycle()

    var showRegisterForm by remember { mutableStateOf(false) }

    // Registration Form Inputs
    var nameInput by remember { mutableStateOf("") }
    var phoneInput by remember { mutableStateOf("") }
    var whatsappInput by remember { mutableStateOf("") }
    var areaInput by remember { mutableStateOf("") }
    var groupInput by remember { mutableStateOf("A+") }

    val bloodGroups = listOf("All", "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("blood_screen"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                "বরিশাল রক্তসেবা ক্লাব ও ডিরেক্টরি",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = EmergencyRed
            )
            Text(
                "যেকোনো রক্ত সংকটে সরাসরি স্থানীয় রক্তদাতাদের সাথে যোগাযোগ করুন",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.75f)
            )
        }

        // Toggle Expandable Register Form
        item {
            Button(
                onClick = { showRegisterForm = !showRegisterForm },
                modifier = Modifier.fillMaxWidth().testTag("toggle_register_donor"),
                colors = ButtonDefaults.buttonColors(containerColor = if (showRegisterForm) Color.DarkGray else EmergencyRed)
            ) {
                Icon(if (showRegisterForm) Icons.Default.Close else Icons.Default.Add, "Register icon")
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (showRegisterForm) "আবেদন ফরম বন্ধ করুন" else "রক্তদাতা হিসেবে যুক্ত হোন")
            }
        }

        if (showRegisterForm) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(2.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, EmergencyRed)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("রক্তদাতা নিবন্ধন করুন (সম্পূর্ণ ফ্রী)", fontWeight = FontWeight.Bold, color = EmergencyRed, fontSize = 14.sp)

                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth().testTag("donor_name_input"),
                            value = nameInput,
                            onValueChange = { nameInput = it },
                            placeholder = { Text("আপনার পুরো নাম লিখুন...") },
                            label = { Text("নাম") }
                        )

                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth().testTag("donor_phone_input"),
                            value = phoneInput,
                            onValueChange = { phoneInput = it },
                            placeholder = { Text("মোবাইল নম্বর লিখুন (যেমন: 017...)") },
                            label = { Text("মোবাইল") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                        )

                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth().testTag("donor_whatsapp_input"),
                            value = whatsappInput,
                            onValueChange = { whatsappInput = it },
                            placeholder = { Text("WhatsApp নম্বর লিখুন...") },
                            label = { Text("WhatsApp (ঐচ্ছিক)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                        )

                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth().testTag("donor_area_input"),
                            value = areaInput,
                            onValueChange = { areaInput = it },
                            placeholder = { Text("উপজেলা ও এলাকার নাম...") },
                            label = { Text("এলাকা/ঠিকানা") }
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("রক্তের গ্রুপ: ", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Spacer(modifier = Modifier.width(10.dp))
                            // Select group row
                            var expGroup by remember { mutableStateOf(false) }
                            Box {
                                Button(
                                    onClick = { expGroup = true },
                                    colors = ButtonDefaults.buttonColors(containerColor = EmergencyRed.copy(alpha = 0.1f), contentColor = EmergencyRed)
                                ) {
                                    Text("$groupInput  ▼", fontWeight = FontWeight.Bold)
                                }
                                DropdownMenu(expanded = expGroup, onDismissRequest = { expGroup = false }) {
                                    bloodGroups.filter { it != "All" }.forEach { g ->
                                        DropdownMenuItem(
                                            text = { Text(g, fontWeight = FontWeight.Bold) },
                                            onClick = {
                                                groupInput = g
                                                expGroup = false
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        Button(
                            onClick = {
                                if (nameInput.isBlank() || phoneInput.isBlank() || areaInput.isBlank()) {
                                    Toast.makeText(context, "অনুগ্রহ করে নাম, এলাকা ও মোবাইল নম্বর পূরণ করুন!", Toast.LENGTH_SHORT).show()
                                } else {
                                    viewModel.submitDonor(
                                        nameInput,
                                        groupInput,
                                        areaInput,
                                        phoneInput,
                                        whatsappInput
                                    )
                                    Toast.makeText(context, "রক্তদাতা হিসেবে সফলভাবে নিবন্ধিত হয়েছেন!", Toast.LENGTH_SHORT).show()
                                    // Reset inputs
                                    nameInput = ""
                                    phoneInput = ""
                                    whatsappInput = ""
                                    areaInput = ""
                                    showRegisterForm = false
                                }
                            },
                            modifier = Modifier.fillMaxWidth().testTag("donor_submit_button"),
                            colors = ButtonDefaults.buttonColors(containerColor = EmergencyRed)
                        ) {
                            Text("রক্তদাতা তালিকায় যুক্ত হোন")
                        }
                    }
                }
            }
        }

        // Blood Group Filter chips
        item {
            Column {
                Text("রক্তের গ্রুপ অনুযায়ী খুঁজুন:", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(bloodGroups) { bg ->
                        FilterChip(
                            selected = selectedBloodGroup == bg,
                            onClick = { viewModel.setBloodGroupFilter(bg) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = EmergencyRed,
                                selectedLabelColor = Color.White
                            ),
                            label = { Text(bg, fontSize = 12.sp, fontWeight = FontWeight.Bold) }
                        )
                    }
                }
            }
        }

        // Filter calculation
        val filteredDonors = allDonors.filter {
            selectedBloodGroup == "All" || it.bloodGroup == selectedBloodGroup
        }

        if (filteredDonors.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.VolunteerActivism, "No Donors", tint = EmergencyRed, modifier = Modifier.size(40.dp))
                        Spacer(modifier = Modifier.height(10.dp))
                        Text("এই গ্রুপের কোনো রক্তদাতা তালিকাভুক্ত নেই!", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text("নিবন্ধন ফরমের মাধ্যমে প্রথম রক্তদাতা যুক্ত করুন।", fontSize = 12.sp, color = Color.Gray)
                    }
                }
            }
        } else {
            items(filteredDonors) { donor ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .background(EmergencyRed, RoundedCornerShape(8.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    donor.bloodGroup,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(donor.name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.LocationOn, "Location", tint = Color.Gray, modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(donor.area, fontSize = 12.sp, color = Color.Gray)
                                }
                            }
                        }
                        // Communication buttons
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            IconButton(
                                onClick = {
                                    val callIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${donor.phone}"))
                                    context.startActivity(callIntent)
                                },
                                colors = IconButtonDefaults.iconButtonColors(containerColor = EmergencyRed.copy(alpha = 0.1f))
                            ) {
                                Icon(Icons.Default.Call, "Call info", tint = EmergencyRed, modifier = Modifier.size(18.dp))
                            }
                            if (donor.whatsapp.isNotEmpty()) {
                                IconButton(
                                    onClick = {
                                        val waIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://api.whatsapp.com/send?phone=${donor.whatsapp}"))
                                        context.startActivity(waIntent)
                                    },
                                    colors = IconButtonDefaults.iconButtonColors(containerColor = Color(0xFF25D366).copy(alpha = 0.1f))
                                ) {
                                    Icon(Icons.Default.Chat, "WhatsApp", tint = Color(0xFF25D366), modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


// ==========================================
// 4. CITIZEN RE_PORT COMPLAINT SYSTEM
// ==========================================
@Composable
fun ReportsScreen(viewModel: CitizenViewModel) {
    val context = LocalContext.current
    val citizenReports by viewModel.citizenReports.collectAsStateWithLifecycle()

    var showReportForm by remember { mutableStateOf(false) }

    // Report Form States
    var reporterNameInput by remember { mutableStateOf("") }
    var reporterPhoneInput by remember { mutableStateOf("") }
    var categorySelection by remember { mutableStateOf("সড়ক সংস্কার") }
    var locationSpecInput by remember { mutableStateOf("") }
    var descriptionInput by remember { mutableStateOf("") }

    val categories = listOf("সড়ক সংস্কার", "ড্রেনেজ ও আবর্জনা", "বিদ্যুৎ সমস্যা", "অবৈধ দখল", "স্বাস্থ্য সেবা", "অন্যান্য")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("reports_screen"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                "নাগরিক অভিযোগ ও সমাধান ট্র্যাকিং",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                "বরিশাল বিভাগের পৌরসভার অবকাঠামো, রাস্তা ও জনদুর্ভোগ আমাদের জানান",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.75f)
            )
        }

        item {
            Button(
                onClick = { showReportForm = !showReportForm },
                modifier = Modifier.fillMaxWidth().testTag("toggle_report_form"),
                colors = ButtonDefaults.buttonColors(containerColor = if (showReportForm) Color.DarkGray else PrimaryGovGreen)
            ) {
                Icon(if (showReportForm) Icons.Default.Close else Icons.Default.AddComment, "Report dialog")
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (showReportForm) "ফরম বন্ধ করুন" else "নতুন অভিযোগ দাখিল করুন")
            }
        }

        if (showReportForm) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, PrimaryGovGreen),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("অভিযোগ ফরম পূরণ করুন", fontWeight = FontWeight.Bold, color = PrimaryGovGreen, fontSize = 14.sp)

                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth().testTag("report_name_input"),
                            value = reporterNameInput,
                            onValueChange = { reporterNameInput = it },
                            placeholder = { Text("আপনার নাম...") },
                            label = { Text("অভিযোগকারীর নাম") }
                        )

                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth().testTag("report_phone_input"),
                            value = reporterPhoneInput,
                            onValueChange = { reporterPhoneInput = it },
                            placeholder = { Text("আপনার মোবাইল নম্বর...") },
                            label = { Text("মোবাইল নম্বর") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                        )

                        // Category Dropdown
                        var expCat by remember { mutableStateOf(false) }
                        Column {
                            Text("অভিযোগের ধরণ:", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Box {
                                Button(
                                    onClick = { expCat = true },
                                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryGovGreen.copy(alpha = 0.1f), contentColor = PrimaryGovGreen)
                                ) {
                                    Text("$categorySelection  ▼", fontWeight = FontWeight.Bold)
                                }
                                DropdownMenu(expanded = expCat, onDismissRequest = { expCat = false }) {
                                    categories.forEach { cat ->
                                        DropdownMenuItem(
                                            text = { Text(cat, fontWeight = FontWeight.Bold) },
                                            onClick = {
                                                categorySelection = cat
                                                expCat = false
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth().testTag("report_location_input"),
                            value = locationSpecInput,
                            onValueChange = { locationSpecInput = it },
                            placeholder = { Text("ঠিকানা বা উপজেলা/এলাকা লিখুন...") },
                            label = { Text("স্থান/লোকেশন") }
                        )

                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth().testTag("report_desc_input"),
                            value = descriptionInput,
                            onValueChange = { descriptionInput = it },
                            placeholder = { Text("বিস্তারিত বিবরণ দিন...") },
                            label = { Text("অভিযোগের বিস্তারিত") },
                            minLines = 3
                        )

                        Button(
                            onClick = {
                                if (reporterNameInput.isBlank() || reporterPhoneInput.isBlank() || locationSpecInput.isBlank() || descriptionInput.isBlank()) {
                                    Toast.makeText(context, "অনুগ্রহ করে সকল ক্ষেত্রসমূহ পূরণ করুন!", Toast.LENGTH_SHORT).show()
                                } else {
                                    viewModel.submitReport(
                                        reporterNameInput,
                                        reporterPhoneInput,
                                        categorySelection,
                                        descriptionInput,
                                        locationSpecInput
                                    )
                                    Toast.makeText(context, "অভিযোগটি সফলভাবে দাখিল করা হয়েছে। অ্যাডমিন পর্যালোচনায় রয়েছে!", Toast.LENGTH_LONG).show()
                                    // reset
                                    reporterNameInput = ""
                                    reporterPhoneInput = ""
                                    locationSpecInput = ""
                                    descriptionInput = ""
                                    showReportForm = false
                                }
                            },
                            modifier = Modifier.fillMaxWidth().testTag("report_submit_button"),
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGovGreen)
                        ) {
                            Text("অভিযোগ জমা দিন")
                        }
                    }
                }
            }
        }

        item {
            Text("দাখিলকৃত অভিযোগের তালিকা ও অগ্রগতি ট্র্যাকিং:", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }

        if (citizenReports.isEmpty()) {
            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.FactCheck, "Empty reports", tint = PrimaryGovGreen, modifier = Modifier.size(40.dp))
                        Spacer(modifier = Modifier.height(10.dp))
                        Text("এখনো কোনো অভিযোগ দাখিল করা হয়নি!", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text("জনস্বার্থে কোনো সমস্যা থাকলে জানাতে দ্বিধা করবেন না।", fontSize = 12.sp, color = Color.Gray)
                    }
                }
            }
        } else {
            items(citizenReports) { report ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Badge(
                                containerColor = when (report.status) {
                                    "Solved" -> PrimaryGovGreen.copy(alpha = 0.15f)
                                    "Rejected" -> EmergencyRed.copy(alpha = 0.15f)
                                    else -> Color(0xFFFFA000).copy(alpha = 0.15f)
                                },
                                contentColor = when (report.status) {
                                    "Solved" -> PrimaryGovGreen
                                    "Rejected" -> EmergencyRed
                                    else -> Color(0xFFFFA000)
                                }
                            ) {
                                Text(
                                    text = when (report.status) {
                                        "Solved" -> "সমাধান করা হয়েছে"
                                        "Rejected" -> "বাতিলকৃত অভিযোগ"
                                        else -> "পর্যালোচনাধীন / অপেক্ষমাণ"
                                    },
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(6.dp, 3.dp)
                                )
                            }
                            Text(report.dateStr, fontSize = 11.sp, color = Color.Gray)
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "বিষয়: ${report.category}",
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(report.description, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f))
                        Spacer(modifier = Modifier.height(8.dp))
                        HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.LocationOn, "Location ID", tint = Color.Gray, modifier = Modifier.size(13.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("স্থান: ${report.location}", fontSize = 12.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}


// ==========================================
// 5. SECURE ADMIN PORTAL SCREEN
// ==========================================
@Composable
fun AdminScreen(viewModel: CitizenViewModel) {
    val context = LocalContext.current
    val isAdminAuthenticated by viewModel.isAdminAuthenticated.collectAsStateWithLifecycle()
    val adminLoginError by viewModel.adminLoginError.collectAsStateWithLifecycle()

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    if (!isAdminAuthenticated) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .testTag("admin_login_screen"),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(PrimaryGovGreen, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Lock, "Admin Lock", tint = Color.White, modifier = Modifier.size(36.dp))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "অ্যাডমিন সার্ভিস কন্ট্রোল প্যানেল",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                "নিরাপদ লগইন কোড দিয়ে প্রবেশ করুন",
                fontSize = 12.sp,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth().testTag("admin_username_input"),
                value = username,
                onValueChange = { username = it },
                label = { Text("ইউজারনেম") },
                placeholder = { Text("admin") },
                singleLine = true
            )
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth().testTag("admin_password_input"),
                value = password,
                onValueChange = { password = it },
                label = { Text("পাসওয়ার্ড") },
                placeholder = { Text("12345") },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
            )

            if (adminLoginError.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(adminLoginError, color = EmergencyRed, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = {
                    val ok = viewModel.loginAdmin(username, password)
                    if (ok) {
                        Toast.makeText(context, "অ্যাডমিন প্যানেলে সফলভাবে প্রবেশ করেছেন!", Toast.LENGTH_SHORT).show()
                        username = ""
                        password = ""
                    }
                },
                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("admin_login_submit_button"),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGovGreen)
            ) {
                Text("লগইন সম্পন্ন করুন", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("পরীক্ষার জন্য ব্যবহার করুন:\nইউজার: admin | পাসওয়ার্ড: 12345", textAlign = TextAlign.Center, fontSize = 12.sp, color = Color.Gray)
        }
    } else {
        AdminDashboardConsole(viewModel)
    }
}

@Composable
fun AdminDashboardConsole(viewModel: CitizenViewModel) {
    val newsArticles by viewModel.newsArticles.collectAsStateWithLifecycle()
    val reports by viewModel.citizenReports.collectAsStateWithLifecycle()
    val donors by viewModel.allDonors.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // Admin Creation Forms States
    var showNewsForm by remember { mutableStateOf(false) }
    var newsTitleInput by remember { mutableStateOf("") }
    var newsContentInput by remember { mutableStateOf("") }
    var newsCategoryInput by remember { mutableStateOf("বরিশাল") }

    var showAlertForm by remember { mutableStateOf(false) }
    var alertTitleInput by remember { mutableStateOf("") }
    var alertMessageInput by remember { mutableStateOf("") }
    var alertTypeInput by remember { mutableStateOf("Storm") }
    var alertSeverityInput by remember { mutableStateOf("লাল সতর্কবার্তা") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("admin_console"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("অ্যাডমিন ড্যাশবোর্ড প্যানেল", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = PrimaryGovGreen)
                    Text("মোট প্রশাসনিক ডেটা ও নাগরিক সমস্যার ওভারভিউ", fontSize = 12.sp, color = Color.Gray)
                }
                Button(
                    onClick = { viewModel.logoutAdmin() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
                ) {
                    Text("লগআউট", fontSize = 12.sp)
                }
            }
        }

        // Quick Stats row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val stats = listOf(
                    Triple("নাগরিক অভিযোগ", reports.size.toString(), PrimaryGovGreen),
                    Triple("রক্তদাতা তালিকায়", donors.size.toString(), EmergencyRed),
                    Triple("মোট সংবাদ", newsArticles.size.toString(), SecondaryGovBlue)
                )
                stats.forEach { (lbl, cnt, color) ->
                    Card(
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.05f)),
                        border = androidx.compose.foundation.BorderStroke(1.dp, color)
                    ) {
                        Column(modifier = Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(cnt, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = color)
                            Text(lbl, fontSize = 11.sp, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold, color = color)
                        }
                    }
                }
            }
        }

        // BROADCAST DISASTER ALERT FORM
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFFB300))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("১. জরুরী সতর্কতা ও ঘোষণা জারী করুন", fontWeight = FontWeight.Bold, color = Color(0xFFE65100), fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(10.dp))
                    
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth().testTag("admin_alert_title"),
                        value = alertTitleInput,
                        onValueChange = { alertTitleInput = it },
                        placeholder = { Text("সতর্কবার্তা শিরোনাম...") },
                        label = { Text("শিরোনাম") }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth().testTag("admin_alert_desc"),
                        value = alertMessageInput,
                        onValueChange = { alertMessageInput = it },
                        placeholder = { Text("বিস্তারিত ঘোষণা ও নির্দেশনা...") },
                        label = { Text("ঘোষণা বার্তা") }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                if (alertTitleInput.isBlank() || alertMessageInput.isBlank()) {
                                    Toast.makeText(context, "শিরোনাম ও বার্তা লিখুন!", Toast.LENGTH_SHORT).show()
                                } else {
                                    viewModel.registerAdminAlert(
                                        alertTitleInput,
                                        alertMessageInput,
                                        alertTypeInput,
                                        alertSeverityInput
                                    )
                                    Toast.makeText(context, "সতর্কবার্তা সফলভাবে প্রচারিত হয়েছে!", Toast.LENGTH_LONG).show()
                                    alertTitleInput = ""
                                    alertMessageInput = ""
                                }
                            },
                            modifier = Modifier.weight(1f).testTag("admin_alert_submit"),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE65100))
                        ) {
                            Text("ঘোষণা প্রচার করুন", fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        // MANAGE NEWS ARTICLES FORM
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(1.dp, SecondaryGovBlue)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("২. নতুন খবর বা সরকারি নোটিশ যোগ করুন", fontWeight = FontWeight.Bold, color = SecondaryGovBlue, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth().testTag("admin_news_title"),
                        value = newsTitleInput,
                        onValueChange = { newsTitleInput = it },
                        placeholder = { Text("খবরের আকর্ষণীয় শিরোনাম...") },
                        label = { Text("সংবাদ শিরোনাম") }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth().testTag("admin_news_desc"),
                        value = newsContentInput,
                        onValueChange = { newsContentInput = it },
                        placeholder = { Text("বিস্তারিত সংবাদ বা নোটিশ বিবরণ দিন...") },
                        label = { Text("সংবাদ বিবরণ") },
                        minLines = 3
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    var expNewsCat by remember { mutableStateOf(false) }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("জেলা নোটিশ ক্যাটেগরি:", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(10.dp))
                        Box {
                            Button(
                                onClick = { expNewsCat = true },
                                colors = ButtonDefaults.buttonColors(containerColor = SecondaryGovBlue.copy(alpha = 0.1f), contentColor = SecondaryGovBlue)
                            ) {
                                Text("$newsCategoryInput ▼", fontWeight = FontWeight.Bold)
                            }
                            DropdownMenu(expanded = expNewsCat, onDismissRequest = { expNewsCat = false }) {
                                listOf("বরিশাল", "ভোলা", "পটুয়াখালী", "পিরোজপুর", "ঝালকাঠি", "সরকারি নোটিশ").forEach { c ->
                                    DropdownMenuItem(text = { Text(c) }, onClick = {
                                        newsCategoryInput = c
                                        expNewsCat = false
                                    })
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            if (newsTitleInput.isBlank() || newsContentInput.isBlank()) {
                                Toast.makeText(context, "খবরের শিরোনাম ও বিবরণ পূরণ করুন!", Toast.LENGTH_SHORT).show()
                            } else {
                                viewModel.registerAdminNews(
                                    newsTitleInput,
                                    newsContentInput,
                                    newsCategoryInput
                                )
                                Toast.makeText(context, "সংবাদ সফলভাবে পাবলিশ করা হয়েছে!", Toast.LENGTH_LONG).show()
                                newsTitleInput = ""
                                newsContentInput = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth().testTag("admin_news_submit"),
                        colors = ButtonDefaults.buttonColors(containerColor = SecondaryGovBlue)
                    ) {
                        Text("নতুন খবর পোস্ট করুন")
                    }
                }
            }
        }

        // CONTROL PENDING/SOLVED REPORTS LIST
        item {
            Text("৩. নাগরিক অভিযোগ অগ্রগতি ব্যবস্থাপনা (সম্পূর্ণ বাস্তব ডাটাবেস আপডেট)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }

        if (reports.isEmpty()) {
            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text("কোনো দাখিলকৃত নাগরিক অভিযোগ নেই!", modifier = Modifier.padding(16.dp), color = Color.Gray)
                }
            }
        } else {
            items(reports) { r ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = androidx.compose.foundation.BorderStroke(0.5.dp, Color.LightGray)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("অভিযোগকারী: ${r.reporterName} (${r.reporterPhone})", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Badge(
                                containerColor = if (r.status == "Solved") PrimaryGovGreen.copy(alpha = 0.1f) else Color(0xFFFFB300).copy(alpha = 0.1f),
                                contentColor = if (r.status == "Solved") PrimaryGovGreen else Color(0xFFFFA000)
                            ) {
                                Text(r.status, fontSize = 11.sp, modifier = Modifier.padding(4.dp))
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("ক্যাটাগরি: ${r.category}", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
                        Text(r.description, fontSize = 13.sp, color = Color.Gray)
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { viewModel.updateReportStatus(r, "Solved") },
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGovGreen),
                                modifier = Modifier.weight(1f).testTag("admin_resolve_button_${r.id}"),
                                shape = RoundedCornerShape(8.dp),
                                contentPadding = PaddingValues(0.dp)
                            ) {
                                Icon(Icons.Default.Check, "Solved", modifier = Modifier.size(14.dp), tint = Color.White)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("সমাধান করুন", fontSize = 11.sp, color = Color.White)
                            }
                            Button(
                                onClick = { viewModel.updateReportStatus(r, "Rejected") },
                                colors = ButtonDefaults.buttonColors(containerColor = EmergencyRed),
                                modifier = Modifier.weight(1f).testTag("admin_reject_button_${r.id}"),
                                shape = RoundedCornerShape(8.dp),
                                contentPadding = PaddingValues(0.dp)
                            ) {
                                Icon(Icons.Default.Block, "Reject", modifier = Modifier.size(14.dp), tint = Color.White)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("বাতিল করুন", fontSize = 11.sp, color = Color.White)
                            }
                            IconButton(
                                onClick = { viewModel.deleteCitizenReport(r) },
                                colors = IconButtonDefaults.iconButtonColors(containerColor = Color.DarkGray.copy(alpha = 0.1f))
                            ) {
                                Icon(Icons.Default.Delete, "Delete", tint = Color.DarkGray, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
