package uvg.enyagalvez.simufinal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import uvg.enyagalvez.simufinal.navigation.NavigationController
import uvg.enyagalvez.simufinal.ui.theme.SimuFinalTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimuFinalTheme {
                NavigationController()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    SimuFinalTheme {
        NavigationController()
    }
}