package com.josephnyongesa.joesfirstapp.ui.theme.screens.arsenal

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.josephnyongesa.joesfirstapp.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArsenalScreen(navController: NavController) {
    val arsenalRed = Color(0xFFEF0107)
    var selectedTab by remember { mutableIntStateOf(0) }
    var isRefreshing by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Arsenal Match Center", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        scope.launch {
                            isRefreshing = true
                            delay(1500) // Simulate network fetch
                            isRefreshing = false
                        }
                    }) {
                        if (isRefreshing) CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White, strokeWidth = 2.dp)
                        else Icon(Icons.Default.Refresh, contentDescription = "Refresh")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = arsenalRed,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFF4F4F4))
        ) {
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = arsenalRed,
                contentColor = Color.White,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                        color = Color.White
                    )
                }
            ) {
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Matches", color = Color.White) })
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Standings", color = Color.White) })
            }

            if (isRefreshing) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth(), color = arsenalRed)
            }

            when (selectedTab) {
                0 -> MatchSection(arsenalRed)
                1 -> StandingsSection(arsenalRed)
            }
        }
    }
}

@Composable
fun MatchSection(arsenalRed: Color) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // LIVE NOW
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(Color.Red))
                Spacer(modifier = Modifier.width(8.dp))
                Text("LIVE NOW", fontWeight = FontWeight.Bold, color = Color.Red, fontSize = 14.sp)
            }
            Spacer(modifier = Modifier.height(8.dp))
            LiveMatchCard()
        }

        // UPCOMING FIXTURES
        item {
            SectionTitle("Upcoming Fixtures", arsenalRed)
        }
        val fixtures = listOf(
            FixtureData("Arsenal", "Newcastle", "Sat, 23 Mar", "15:00", "Premier League"),
            FixtureData("Bayern Munich", "Arsenal", "Wed, 27 Mar", "22:00", "Champions League")
        )
        items(fixtures) { fixture ->
            FixtureItem(fixture)
        }

        // RECENT RESULTS
        item {
            SectionTitle("Recent Results", arsenalRed)
        }
        val results = listOf(
            ScoreData("Arsenal", "3", "Porto", "1", "FT"),
            ScoreData("Arsenal", "2", "Brentford", "1", "FT")
        )
        items(results) { result ->
            ScoreItem(result)
        }
    }
}

@Composable
fun StandingsSection(arsenalRed: Color) {
    val tableData = listOf(
        TableEntry(1, "Liverpool", 28, 64, 35),
        TableEntry(2, "Arsenal", 28, 64, 46),
        TableEntry(3, "Man City", 28, 63, 35),
        TableEntry(4, "Aston Villa", 28, 55, 18),
        TableEntry(5, "Tottenham", 27, 53, 20)
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        SectionTitle("Premier League 2023/24", arsenalRed)
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Pos", modifier = Modifier.width(30.dp), fontWeight = FontWeight.Bold)
                    Text("Club", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
                    Text("PL", modifier = Modifier.width(30.dp), fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                    Text("GD", modifier = Modifier.width(30.dp), fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                    Text("Pts", modifier = Modifier.width(30.dp), fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                }
                HorizontalDivider()
                tableData.forEach { entry ->
                    var showDetails by remember { mutableStateOf(false) }
                    Column(modifier = Modifier.clickable { showDetails = !showDetails }) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                                .background(if (entry.team == "Arsenal") arsenalRed.copy(alpha = 0.1f) else Color.Transparent),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("${entry.pos}", modifier = Modifier.width(30.dp))
                            Text(entry.team, modifier = Modifier.weight(1f), fontWeight = if(entry.team == "Arsenal") FontWeight.Bold else FontWeight.Normal)
                            Text("${entry.played}", modifier = Modifier.width(30.dp), textAlign = TextAlign.Center)
                            Text("${entry.gd}", modifier = Modifier.width(30.dp), textAlign = TextAlign.Center)
                            Text("${entry.pts}", modifier = Modifier.width(30.dp), textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
                        }
                        AnimatedVisibility(visible = showDetails) {
                            Box(modifier = Modifier.fillMaxWidth().padding(8.dp).background(Color.LightGray.copy(alpha = 0.2f))) {
                                Text(
                                    "Form: W W W W W\nNext: ${if(entry.team == "Arsenal") "Newcastle (H)" else "TBC"}",
                                    modifier = Modifier.padding(8.dp),
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                        HorizontalDivider(thickness = 0.5.dp)
                    }
                }
            }
        }
    }
}

@Composable
fun FixtureItem(data: FixtureData) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(data.competition, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                Text(data.team1, fontWeight = FontWeight.Bold)
                Text("vs", fontSize = 10.sp, color = Color.Gray)
                Text(data.team2, fontWeight = FontWeight.Bold)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(data.date, fontWeight = FontWeight.Medium)
                Text(data.time, color = Color.Red, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun LiveMatchCard() {
    var isExpanded by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth().clickable { isExpanded = !isExpanded },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TeamColumn("Arsenal", R.drawable.icon2)
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("78'", color = Color.Red, fontWeight = FontWeight.Bold)
                    Text("2 - 1", fontSize = 36.sp, fontWeight = FontWeight.Black)
                }
                TeamColumn("Man Utd", R.drawable.bk)
            }
            
            AnimatedVisibility(visible = isExpanded) {
                Column(modifier = Modifier.padding(top = 16.dp)) {
                    Text("Match Events", fontWeight = FontWeight.Bold)
                    Text("⚽ Saka (23')", fontSize = 14.sp)
                    Text("⚽ Ødegaard (45+2')", fontSize = 14.sp)
                    Text("⚽ Rashford (55')", fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { /* Watch stream */ },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF0107))
                    ) {
                        Icon(Icons.Default.PlayArrow, null)
                        Text("Watch Live Stream")
                    }
                }
            }
            if (!isExpanded) {
                Text(
                    "Tap for match events",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
fun TeamColumn(name: String, icon: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Image(painter = painterResource(icon), contentDescription = null, modifier = Modifier.size(54.dp))
        Text(name, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun SectionTitle(title: String, color: Color) {
    Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = color, modifier = Modifier.padding(vertical = 8.dp))
}

@Composable
fun ScoreItem(data: ScoreData) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(data.team1, modifier = Modifier.weight(1f))
            Text("${data.score1} - ${data.score2}", fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 12.dp))
            Text(data.team2, modifier = Modifier.weight(1f), textAlign = TextAlign.End)
        }
    }
}

data class FixtureData(val team1: String, val team2: String, val date: String, val time: String, val competition: String)
data class ScoreData(val team1: String, val score1: String, val team2: String, val score2: String, val status: String)
data class TableEntry(val pos: Int, val team: String, val played: Int, val pts: Int, val gd: Int)

@Preview
@Composable
fun ArsenalPreview() {
    ArsenalScreen(rememberNavController())
}
