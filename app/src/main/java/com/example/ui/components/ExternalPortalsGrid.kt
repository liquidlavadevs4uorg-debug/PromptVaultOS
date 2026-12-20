package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.LocalNeumorphicColors

data class ExternalPortal(
  val name: String,
  val subtitle: String,
  val url: String,
  val icon: ImageVector,
)

val DEFAULT_PORTALS = listOf(
  ExternalPortal(
    name = "Reddit",
    subtitle = "r/PromptEngineering",
    url = "https://www.reddit.com/r/PromptEngineering/",
    icon = Icons.Default.Forum,
  ),
  ExternalPortal(
    name = "Chrome",
    subtitle = "Web Knowledge Engine",
    url = "https://www.google.com",
    icon = Icons.Default.Language,
  ),
  ExternalPortal(
    name = "AI Studio",
    subtitle = "Google AI Studio",
    url = "https://aistudio.google.com/",
    icon = Icons.Default.AutoAwesome,
  ),
  ExternalPortal(
    name = "Gemini",
    subtitle = "Gemini Advanced",
    url = "https://gemini.google.com/",
    icon = Icons.Default.Psychology,
  ),
)

fun openPortalUrl(context: Context, url: String, name: String) {
  try {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
      flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    context.startActivity(intent)
  } catch (e: Exception) {
    Toast.makeText(context, "Opening $name portal...", Toast.LENGTH_SHORT).show()
  }
}

@Composable
fun ExternalPortalsGrid(
  modifier: Modifier = Modifier,
) {
  val context = LocalContext.current
  val colors = LocalNeumorphicColors.current

  Column(modifier = modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(
        text = "EXTERNAL PORTALS [2x2]",
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace,
        color = colors.accent,
        letterSpacing = 1.sp,
      )
      Text(
        text = "QUICK LAUNCH",
        fontSize = 11.sp,
        fontFamily = FontFamily.Monospace,
        color = colors.textSecondary,
      )
    }

    Spacer(modifier = Modifier.height(10.dp))

    // 2x2 Grid using Rows and NeumorphicButton
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      PortalButton(
        portal = DEFAULT_PORTALS[0],
        modifier = Modifier.weight(1f),
        onClick = { openPortalUrl(context, DEFAULT_PORTALS[0].url, DEFAULT_PORTALS[0].name) },
      )
      PortalButton(
        portal = DEFAULT_PORTALS[1],
        modifier = Modifier.weight(1f),
        onClick = { openPortalUrl(context, DEFAULT_PORTALS[1].url, DEFAULT_PORTALS[1].name) },
      )
    }

    Spacer(modifier = Modifier.height(12.dp))

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      PortalButton(
        portal = DEFAULT_PORTALS[2],
        modifier = Modifier.weight(1f),
        onClick = { openPortalUrl(context, DEFAULT_PORTALS[2].url, DEFAULT_PORTALS[2].name) },
      )
      PortalButton(
        portal = DEFAULT_PORTALS[3],
        modifier = Modifier.weight(1f),
        onClick = { openPortalUrl(context, DEFAULT_PORTALS[3].url, DEFAULT_PORTALS[3].name) },
      )
    }
  }
}

@Composable
private fun PortalButton(
  portal: ExternalPortal,
  modifier: Modifier = Modifier,
  onClick: () -> Unit,
) {
  val colors = LocalNeumorphicColors.current

  NeumorphicButton(
    onClick = onClick,
    modifier = modifier.height(68.dp),
    cornerRadius = 14.dp,
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 12.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      NeumorphicSunkenBox(
        modifier = Modifier.size(38.dp),
        cornerRadius = 10.dp,
      ) {
        Icon(
          imageVector = portal.icon,
          contentDescription = portal.name,
          tint = ElectricCyan,
          modifier = Modifier
            .size(20.dp)
            .align(Alignment.Center),
        )
      }

      Spacer(modifier = Modifier.width(10.dp))

      Column {
        Text(
          text = portal.name,
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold,
          color = colors.textPrimary,
        )
        Text(
          text = portal.subtitle,
          fontSize = 10.sp,
          color = colors.textSecondary,
          maxLines = 1,
        )
      }
    }
  }
}
