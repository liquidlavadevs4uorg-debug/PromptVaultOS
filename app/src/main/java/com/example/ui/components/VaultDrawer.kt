package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Dns
import androidx.compose.material.icons.filled.FolderSpecial
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.LavaOrange
import com.example.ui.theme.LocalNeumorphicColors
import com.example.ui.theme.StatusGreen

@Composable
fun VaultDrawerContent(
  onClose: () -> Unit,
  isDarkTheme: Boolean,
  onToggleTheme: () -> Unit,
  onSelectFilter: (String) -> Unit,
  activeFilter: String,
  totalCount: Int,
  favoritesCount: Int,
  modifier: Modifier = Modifier,
) {
  val colors = LocalNeumorphicColors.current
  val scrollState = rememberScrollState()

  Column(
    modifier = modifier
      .fillMaxHeight()
      .width(320.dp)
      .background(colors.background)
      .statusBarsPadding()
      .padding(horizontal = 20.dp, vertical = 16.dp)
      .verticalScroll(scrollState),
    verticalArrangement = Arrangement.SpaceBetween,
  ) {
    Column {
      // Top Bar: Vault OS Title & Close Button
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Box(
            modifier = Modifier
              .size(10.dp)
              .clip(CircleShape)
              .background(ElectricCyan),
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "PROMPT VAULT OS",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            color = colors.textPrimary,
            letterSpacing = 1.sp,
          )
        }

        IconButton(
          onClick = onClose,
          modifier = Modifier.size(36.dp),
        ) {
          Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Close Drawer",
            tint = colors.textSecondary,
          )
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      // SYSTEM DIAGNOSTICS Panel (Sunken Neumorphic Container)
      Text(
        text = "SYSTEM DIAGNOSTICS",
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace,
        color = colors.accent,
        letterSpacing = 1.2.sp,
      )

      Spacer(modifier = Modifier.height(8.dp))

      NeumorphicSunkenBox(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = 14.dp,
        borderCyan = true,
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          DiagnosticRow("KERNEL", "LAVA-OS v4.2.0-PRO", StatusGreen)
          DiagnosticRow("ENGINE", "Vite + React + Jetpack", ElectricCyan)
          DiagnosticRow("TELEMETRY", "Active // Latency: 24ms", StatusGreen)
          DiagnosticRow("VAULT CACHE", "$totalCount Prompts Indexed", colors.accent)
          DiagnosticRow("SECURITY", "Biometric AES-256", LavaOrange)
        }
      }

      Spacer(modifier = Modifier.height(24.dp))

      // THEME SWITCHER
      Text(
        text = "TACTILE ENVIRONMENT",
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace,
        color = colors.textSecondary,
        letterSpacing = 1.sp,
      )

      Spacer(modifier = Modifier.height(8.dp))

      NeumorphicButton(
        onClick = onToggleTheme,
        modifier = Modifier.fillMaxWidth().height(48.dp),
        cornerRadius = 12.dp,
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = if (isDarkTheme) Icons.Default.DarkMode else Icons.Default.LightMode,
              contentDescription = null,
              tint = colors.accent,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
              text = if (isDarkTheme) "Obsidian Dark (#181A20)" else "Frosted White (#E6EBF0)",
              fontSize = 12.sp,
              fontWeight = FontWeight.Medium,
              color = colors.textPrimary,
            )
          }

          Box(
            modifier = Modifier
              .clip(RoundedCornerShape(6.dp))
              .background(colors.accent.copy(alpha = 0.2f))
              .padding(horizontal = 8.dp, vertical = 2.dp),
          ) {
            Text(
              text = "SWITCH",
              fontSize = 9.sp,
              fontWeight = FontWeight.Bold,
              fontFamily = FontFamily.Monospace,
              color = colors.accent,
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(24.dp))

      // NAVIGATION LINKS
      Text(
        text = "VAULT MODULES",
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace,
        color = colors.textSecondary,
        letterSpacing = 1.sp,
      )

      Spacer(modifier = Modifier.height(8.dp))

      DrawerNavLink(
        icon = Icons.Default.Terminal,
        label = "Vault Console",
        badge = "$totalCount",
        isSelected = activeFilter == "All",
        onClick = {
          onSelectFilter("All")
          onClose()
        },
      )

      DrawerNavLink(
        icon = Icons.Default.Star,
        label = "Starred & Favorites",
        badge = "$favoritesCount",
        isSelected = activeFilter == "Favorites",
        onClick = {
          onSelectFilter("Favorites")
          onClose()
        },
      )

      DrawerNavLink(
        icon = Icons.Default.Memory,
        label = "Architecture & Logic",
        badge = null,
        isSelected = activeFilter == "Architecture",
        onClick = {
          onSelectFilter("Architecture")
          onClose()
        },
      )

      DrawerNavLink(
        icon = Icons.Default.Build,
        label = "Coding & Refactor",
        badge = null,
        isSelected = activeFilter == "Coding",
        onClick = {
          onSelectFilter("Coding")
          onClose()
        },
      )

      DrawerNavLink(
        icon = Icons.Default.Dns,
        label = "Reasoning & CoT",
        badge = null,
        isSelected = activeFilter == "Reasoning",
        onClick = {
          onSelectFilter("Reasoning")
          onClose()
        },
      )
    }

    // MANDATORY FOOTER BRANDING:
    // Russell Bedford (Lava) / Lavaz Life Designs LLD™
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(top = 24.dp, bottom = 8.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(1.dp)
          .background(colors.shadowLight.copy(alpha = 0.3f)),
      )

      Spacer(modifier = Modifier.height(14.dp))

      Text(
        text = "Russell Bedford (Lava)",
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        color = colors.textPrimary,
        letterSpacing = 0.5.sp,
      )

      Spacer(modifier = Modifier.height(2.dp))

      Text(
        text = "Lavaz Life Designs LLD™",
        fontSize = 11.sp,
        fontWeight = FontWeight.SemiBold,
        fontFamily = FontFamily.Monospace,
        color = colors.accent,
        letterSpacing = 1.sp,
      )

      Spacer(modifier = Modifier.height(4.dp))

      Text(
        text = "Tactile 3D Architecture • All Rights Reserved",
        fontSize = 9.sp,
        color = colors.textSecondary.copy(alpha = 0.7f),
      )
    }
  }
}

@Composable
private fun DiagnosticRow(
  label: String,
  value: String,
  dotColor: Color,
) {
  val colors = LocalNeumorphicColors.current

  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Box(
        modifier = Modifier
          .size(6.dp)
          .clip(CircleShape)
          .background(dotColor),
      )
      Spacer(modifier = Modifier.width(6.dp))
      Text(
        text = label,
        fontSize = 10.sp,
        fontFamily = FontFamily.Monospace,
        color = colors.textSecondary,
      )
    }
    Text(
      text = value,
      fontSize = 10.sp,
      fontFamily = FontFamily.Monospace,
      fontWeight = FontWeight.Bold,
      color = colors.textPrimary,
    )
  }
}

@Composable
private fun DrawerNavLink(
  icon: ImageVector,
  label: String,
  badge: String?,
  isSelected: Boolean,
  onClick: () -> Unit,
) {
  val colors = LocalNeumorphicColors.current

  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 4.dp)
      .clip(RoundedCornerShape(10.dp))
      .background(if (isSelected) colors.accent.copy(alpha = 0.15f) else Color.Transparent)
      .clickable(onClick = onClick)
      .padding(horizontal = 12.dp, vertical = 10.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = if (isSelected) colors.accent else colors.textSecondary,
        modifier = Modifier.size(18.dp),
      )
      Spacer(modifier = Modifier.width(12.dp))
      Text(
        text = label,
        fontSize = 13.sp,
        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
        color = if (isSelected) colors.accent else colors.textPrimary,
      )
    }

    if (badge != null) {
      Box(
        modifier = Modifier
          .clip(RoundedCornerShape(6.dp))
          .background(if (isSelected) colors.accent else colors.surface)
          .padding(horizontal = 7.dp, vertical = 2.dp),
      ) {
        Text(
          text = badge,
          fontSize = 10.sp,
          fontFamily = FontFamily.Monospace,
          fontWeight = FontWeight.Bold,
          color = if (isSelected) Color(0xFF181A20) else colors.textSecondary,
        )
      }
    }
  }
}
