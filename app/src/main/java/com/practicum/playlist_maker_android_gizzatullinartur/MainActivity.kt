package com.practicum.playlist_maker_android_gizzatullinartur

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.QueueMusic
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ChevronRight

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MainScreen { name ->
                when (name) {
                    "Поиск" -> {
                        startActivity(
                            Intent(this, SearchActivity::class.java)
                        )
                    }

                    "Настройки" -> {
                        startActivity(
                            Intent(this, SettingsActivity::class.java)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MainScreen(
    onButtonClick: (String) -> Unit
) {
    val blue = Color(0xFF3775E8)
    val backgroundColor = Color(0xFFF6F6F6)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Верхняя синяя часть
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .background(blue)
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = "Playlist maker",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Белая область меню
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(
                        RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp
                        )
                    )
                    .background(Color.White)
            ) {
                MenuItem(
                    title = "Поиск",
                    icon = Icons.Filled.Search,
                    onClick = { onButtonClick("Поиск") }
                )

                MenuItem(
                    title = "Плейлисты",
                    icon = Icons.Filled.QueueMusic,
                    onClick = { onButtonClick("Плейлисты") }
                )

                MenuItem(
                    title = "Избранное",
                    icon = Icons.Filled.FavoriteBorder,
                    onClick = { onButtonClick("Избранное") }
                )

                MenuItem(
                    title = "Настройки",
                    icon = Icons.Filled.Settings,
                    onClick = { onButtonClick("Настройки") }
                )
            }
        }
    }
}

@Composable
fun MenuItem(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(68.dp)
            .clickable { onClick() }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = Color(0xFF191919),
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(10.dp))

        Text(
            text = title,
            color = Color(0xFF191919),
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )

        Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = Color(0xFFB3B3B3),
            modifier = Modifier.size(24.dp)
        )
    }
}