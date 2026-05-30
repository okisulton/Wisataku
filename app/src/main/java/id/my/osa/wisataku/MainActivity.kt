package id.my.osa.wisataku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import id.my.osa.wisataku.presentation.navigation.WisatakuNavGraph
import id.my.osa.wisataku.presentation.theme.WisatakuTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WisatakuTheme {
                WisatakuNavGraph()
            }
        }
    }
}
