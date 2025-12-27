package id.antasari.p4appnavigation_230104040055.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.antasari.p4appnavigation_230104040055.ui.theme.NavioPurple

// ============ Back Stack Step 1 ============
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BackStackStep1(
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Step 1 of 3", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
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
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F3F9))
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            LinearProgressIndicator(
                progress = { 0.33f },
                modifier = Modifier.fillMaxWidth(),
                color = NavioPurple,
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Current Stack State",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Stack depth (approx): 2", fontSize = 14.sp, color = Color.DarkGray)
                    Text("Current screen: Step 1", fontSize = 14.sp, color = Color.DarkGray)
                    Text("Previous: Home", fontSize = 14.sp, color = Color.DarkGray)

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = onNext,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = NavioPurple
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Continue to Step 2")
                    }
                }
            }

            BackStackInfoCard(currentStep = 1)
        }
    }
}

// ============ Back Stack Step 2 ============
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BackStackStep2(
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Step 2 of 3", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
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
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F3F9))
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            LinearProgressIndicator(
                progress = { 0.66f },
                modifier = Modifier.fillMaxWidth(),
                color = NavioPurple,
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Current Stack State",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Stack depth (approx): 3", fontSize = 14.sp, color = Color.DarkGray)
                    Text("Current screen: Step 2", fontSize = 14.sp, color = Color.DarkGray)
                    Text("Previous: Home → Step 1", fontSize = 14.sp, color = Color.DarkGray)

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = onNext,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = NavioPurple
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Continue to Step 3")
                    }
                }
            }

            BackStackInfoCard(currentStep = 2)
        }
    }
}

// ============ Back Stack Step 3 ============
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BackStackStep3(
    onClearToHome: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Step 3 of 3", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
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
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F3F9))
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            LinearProgressIndicator(
                progress = { 1.0f },
                modifier = Modifier.fillMaxWidth(),
                color = NavioPurple,
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Current Stack State",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Stack depth (approx): 4", fontSize = 14.sp, color = Color.DarkGray)
                    Text("Current screen: Step 3", fontSize = 14.sp, color = Color.DarkGray)
                    Text("Previous: Home → Step 1 → Step 2", fontSize = 14.sp, color = Color.DarkGray)

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = onClearToHome,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = NavioPurple
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Clear to Home")
                    }
                }
            }

            BackStackInfoCard(currentStep = 3)
        }
    }
}

// ============ Shared Back Stack Info Card ============
@Composable
fun BackStackInfoCard(currentStep: Int) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "Navigation Steps",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(12.dp))
            
            Row {
                if (currentStep >= 1) {
                    Text("✓ ", color = NavioPurple, fontSize = 14.sp)
                } else {
                    Text("• ", fontSize = 14.sp)
                }
                Text("First Step", fontSize = 14.sp, color = Color.DarkGray)
            }
            Spacer(modifier = Modifier.height(6.dp))
            
            Row {
                if (currentStep >= 2) {
                    Text("✓ ", color = NavioPurple, fontSize = 14.sp)
                } else {
                    Text("• ", fontSize = 14.sp)
                }
                Text("Second Step", fontSize = 14.sp, color = Color.DarkGray)
            }
            Spacer(modifier = Modifier.height(6.dp))
            
            Row {
                if (currentStep >= 3) {
                    Text("✓ ", color = NavioPurple, fontSize = 14.sp)
                } else {
                    Text("• ", fontSize = 14.sp)
                }
                Text("Final Step", fontSize = 14.sp, color = Color.DarkGray)
            }
        }
    }

    Spacer(modifier = Modifier.height(16.dp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "Back Stack Concepts",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(12.dp))
            BulletPoint("Navigate push ✅ tambah ke stack")
            Spacer(modifier = Modifier.height(8.dp))
            BulletPoint("Back pop ⬅️ hapus paling atas")
            Spacer(modifier = Modifier.height(8.dp))
            BulletPoint("popUpTo untuk bersihkan stack")
        }
    }
}
