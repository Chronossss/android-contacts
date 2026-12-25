
package com.practicum.playlist_maker_android_gizzatullinartur

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Description
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material.icons.filled.HeadsetMic

@Composable
fun SettingsScreen() {

    val context = LocalContext.current

    val shareMessage = stringResource(R.string.share_message)

    val developerEmail = stringResource(R.string.developer_email)
    val emailSubject = stringResource(R.string.email_subject)
    val emailBody = stringResource(R.string.email_body)

    val offerUrl = stringResource(R.string.offer_url)

    val backgroundColor = Color.White
    val textColor = Color(0xFF191919)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {

        Text(
            text = stringResource(R.string.settings_title),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = textColor,
            modifier = Modifier.padding(
                start = 16.dp,
                top = 24.dp,
                bottom = 16.dp
            )
        )

        SettingsThemeItem(
            title = stringResource(R.string.dark_theme)
        )

        SettingsItem(
            title = stringResource(R.string.share_app),
            icon = Icons.Default.Share,
            onClick = {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, shareMessage)
                }
                context.startActivity(
                    Intent.createChooser(intent, null)
                )
            }
        )

        SettingsItem(
            title = stringResource(R.string.write_to_developers),
            icon = Icons.Default.HeadsetMic,
            onClick = {
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:$developerEmail")
                    putExtra(Intent.EXTRA_SUBJECT, emailSubject)
                    putExtra(Intent.EXTRA_TEXT, emailBody)
                }
                context.startActivity(intent)
            }
        )

        SettingsItem(
            title = stringResource(R.string.user_agreement),
            icon = Icons.Default.ChevronRight,
            onClick = {
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(offerUrl)
                )
                context.startActivity(intent)
            }
        )
    }
}

@Composable
fun SettingsItem(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .clickable { onClick() }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = Color(0xFF191919),
            fontSize = 14.sp,
            modifier = Modifier.weight(1f)
        )

        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFFAEAEAE),
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
fun SettingsThemeItem(
    title: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = Color(0xFF191919),
            fontSize = 14.sp,
            modifier = Modifier.weight(1f)
        )

        Switch(
            checked = false,
            onCheckedChange = {},
            enabled = false
        )
    }
}
