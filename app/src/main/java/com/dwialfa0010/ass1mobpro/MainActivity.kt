package com.dwialfa0010.ass1mobpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.dwialfa0010.ass1mobpro.navigation.AppNavigation
import com.dwialfa0010.ass1mobpro.ui.theme.Ass1MobProTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Ass1MobProTheme {
                AppNavigation()
            }
        }
    }
}