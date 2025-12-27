package id.antasari.p4appnavigation_230104040055

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import id.antasari.p4appnavigation_230104040055.nav.NavGraph
import id.antasari.p4appnavigation_230104040055.ui.theme.P4appnavigation_230104040055Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            P4appnavigation_230104040055Theme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}