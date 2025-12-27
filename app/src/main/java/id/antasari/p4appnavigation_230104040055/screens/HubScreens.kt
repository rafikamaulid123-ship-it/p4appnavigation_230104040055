package id.antasari.p4appnavigation_230104040055.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import id.antasari.p4appnavigation_230104040055.ui.theme.NavioPurple

// ============ Hub Master Screen with Bottom Navigation ============
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HubScreen(onBack: () -> Unit) {
    val navController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        when {
                            currentRoute?.startsWith("message_detail") == true -> "Message Detail"
                            currentRoute == "dashboard" -> "Dashboard Fragment"
                            currentRoute == "messages" -> "Messages Fragment"
                            currentRoute == "profile" -> "Profile Fragment"
                            else -> "Hub"
                        },
                        color = Color.White
                    )
                },
                navigationIcon = {
                    if (currentRoute?.startsWith("message_detail") == true) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }
                    } else {
                        IconButton(onClick = onBack) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NavioPurple
                ),
                actions = {
                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = Icons.Default.LightMode,
                            contentDescription = "Toggle theme",
                            tint = Color.White
                        )
                    }
                }
            )
        },
        bottomBar = {
            if (currentRoute?.startsWith("message_detail") != true) {
                NavigationBar(
                    containerColor = Color.White,
                    tonalElevation = 8.dp
                ) {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Dashboard, contentDescription = null) },
                        label = { Text("Dashboard", fontSize = 11.sp) },
                        selected = currentRoute == "dashboard",
                        onClick = {
                            navController.navigate("dashboard") {
                                popUpTo("dashboard") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = NavioPurple,
                            selectedTextColor = NavioPurple,
                            indicatorColor = Color(0xFFE8E0F5)
                        )
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Message, contentDescription = null) },
                        label = { Text("Messages", fontSize = 11.sp) },
                        selected = currentRoute == "messages",
                        onClick = {
                            navController.navigate("messages") {
                                popUpTo("dashboard") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = NavioPurple,
                            selectedTextColor = NavioPurple,
                            indicatorColor = Color(0xFFE8E0F5)
                        )
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Person, contentDescription = null) },
                        label = { Text("Profile", fontSize = 11.sp) },
                        selected = currentRoute == "profile",
                        onClick = {
                            navController.navigate("profile") {
                                popUpTo("dashboard") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = NavioPurple,
                            selectedTextColor = NavioPurple,
                            indicatorColor = Color(0xFFE8E0F5)
                        )
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "dashboard",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("dashboard") { DashboardFragment() }
            composable("messages") { MessagesFragment(navController) }
            composable("profile") { ProfileFragment() }
            composable("message_detail/{messageId}") { backStackEntry ->
                val messageId = backStackEntry.arguments?.getString("messageId") ?: "2"
                MessageDetailScreen(messageId)
            }
        }
    }
}

// ============ Dashboard Fragment ============
@Composable
fun DashboardFragment() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F3F9))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Dashboard Fragment",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Welcome!",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "This screen represents a dashboard within one Activity, aggregating key metrics, navigation shortcuts, and recent updates, enabling quick access to core features without repeatedly launching additional activities or launching additional destinations.",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    lineHeight = 20.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Layer ini merepresentasikan deskor dalam satu Activity, yang menggabungkan metrik utama, pintasan navigasi, dan pembaruan terbaru, sehingga memungkinkan akses cepat ke fitur inti tanpa berulih kontek atau meluncurkan Activity lain.",
                    fontSize = 13.sp,
                    color = Color.DarkGray,
                    lineHeight = 19.sp,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
            }
        }
    }
}

// ============ Messages Fragment ============
data class Message(val id: String, val title: String, val preview: String, val time: String)

@Composable
fun MessagesFragment(navController: NavController) {
    val messages = listOf(
        Message("1", "Android System", "Welcome to Navio Lab!", "2m"),
        Message("2", "Compose Tips", "Use Scaffold + TopAppBar + NavigationBar for clean layouts.", "1h"),
        Message("3", "Navigation Guide", "Learn about NavController and navigation patterns", "3h")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F3F9))
    ) {
        Text(
            text = "Messages Fragment",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(messages) { message ->
                MessageItem(message) {
                    navController.navigate("message_detail/${message.id}")
                }
            }
        }
    }
}

@Composable
fun MessageItem(message: Message, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Message,
                contentDescription = null,
                tint = NavioPurple,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE8E0F5))
                    .padding(8.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = message.title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = message.preview,
                    fontSize = 13.sp,
                    color = Color.Gray,
                    maxLines = 1
                )
            }
            Text(
                text = message.time,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}

// ============ Message Detail Screen ============
@Composable
fun MessageDetailScreen(messageId: String) {
    val messageContent = when (messageId) {
        "2" -> "Tips: Use Scaffold + TopAppBar + NavigationBar for clean layouts."
        else -> "Message content for ID: $messageId"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F3F9))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = Icons.Default.Message,
                    contentDescription = null,
                    tint = NavioPurple,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Message #$messageId",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = messageContent,
                        fontSize = 14.sp,
                        color = Color.DarkGray,
                        lineHeight = 20.sp
                    )
                }
            }
        }

        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = NavioPurple
            ),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Back")
        }
    }
}

// ============ Profile Fragment ============
@Composable
fun ProfileFragment() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F3F9))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Profile Fragment",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.Start)
                )
                Spacer(modifier = Modifier.height(20.dp))

                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(NavioPurple)
                        .padding(12.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Febi Novia Putri",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Mobile Programming Student",
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFF5F3F9)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Demos Completed",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }
                    }
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFF5F3F9)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "4/4",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
