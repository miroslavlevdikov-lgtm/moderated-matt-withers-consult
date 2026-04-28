package service.mattwithersconsult.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.toArgb
import service.mattwithersconsult.app.ui.composable.approot.AppRoot
import service.mattwithersconsult.app.ui.theme.ServiceSkeletonTheme
import service.mattwithersconsult.app.ui.theme.TMWRSPrimary

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(TMWRSPrimary.toArgb()))
        setContent {
            ServiceSkeletonTheme {
                AppRoot()
            }
        }
    }
}