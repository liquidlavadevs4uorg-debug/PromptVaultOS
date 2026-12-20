package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Label
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.PromptItem
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.LocalNeumorphicColors
import com.example.ui.theme.StatusAmber

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PromptCard(
  prompt: PromptItem,
  onToggleFavorite: (String) -> Unit,
  onSendToCopilot: (PromptItem) -> Unit,
  onCopyPrompt: (PromptItem) -> Unit,
  onEditTags: (PromptItem) -> Unit,
  onTagClick: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = LocalNeumorphicColors.current
  val context = LocalContext.current
  var isExpanded by remember { mutableStateOf(false) }

  NeumorphicCard(
    modifier = modifier
      .fillMaxWidth()
      .animateContentSize(),
    cornerRadius = 18.dp,
    elevation = 6.dp,
    borderCyan = prompt.isFavorite,
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
    ) {
      // Top Row: Index Badge, Category, Star & Share
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          // Index Badge
          Box(
            modifier = Modifier
              .clip(RoundedCornerShape(8.dp))
              .background(colors.accent.copy(alpha = 0.15f))
              .border(0.8.dp, colors.accent.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
              .padding(horizontal = 8.dp, vertical = 3.dp),
          ) {
            Text(
              text = prompt.indexNumber,
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              fontFamily = FontFamily.Monospace,
              color = colors.accent,
            )
          }

          Spacer(modifier = Modifier.width(8.dp))

          // Category Pill
          Box(
            modifier = Modifier
              .clip(RoundedCornerShape(6.dp))
              .background(colors.surfaceElevated)
              .padding(horizontal = 7.dp, vertical = 2.dp),
          ) {
            Text(
              text = prompt.category.uppercase(),
              fontSize = 10.sp,
              fontFamily = FontFamily.Monospace,
              fontWeight = FontWeight.SemiBold,
              color = colors.accent,
              letterSpacing = 0.8.sp,
            )
          }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          // Favorite Star
          IconButton(
            onClick = { onToggleFavorite(prompt.id) },
            modifier = Modifier.size(32.dp),
          ) {
            Icon(
              imageVector = if (prompt.isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
              contentDescription = "Favorite",
              tint = if (prompt.isFavorite) StatusAmber else colors.textSecondary,
              modifier = Modifier.size(20.dp),
            )
          }

          // Share Button
          IconButton(
            onClick = {
              val sendIntent = android.content.Intent().apply {
                action = android.content.Intent.ACTION_SEND
                putExtra(android.content.Intent.EXTRA_TEXT, "${prompt.title}\n\n${prompt.promptText}")
                type = "text/plain"
              }
              context.startActivity(android.content.Intent.createChooser(sendIntent, "Share Prompt"))
            },
            modifier = Modifier.size(32.dp),
          ) {
            Icon(
              imageVector = Icons.Default.Share,
              contentDescription = "Share",
              tint = colors.textSecondary,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      // Title
      Text(
        text = prompt.title,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = colors.textPrimary,
      )

      Spacer(modifier = Modifier.height(4.dp))

      // Description
      Text(
        text = prompt.description,
        fontSize = 12.sp,
        lineHeight = 17.sp,
        color = colors.textSecondary,
      )

      Spacer(modifier = Modifier.height(10.dp))

      // Multiple Tag Pills (FlowRow so all tags are nicely wrapped and clickable!)
      FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        prompt.tags.forEach { tag ->
          Box(
            modifier = Modifier
              .clip(RoundedCornerShape(6.dp))
              .background(if (colors.isDark) Color(0xFF1B1E26) else Color(0xFFDDE3EA))
              .clickable { onTagClick(tag) }
              .padding(horizontal = 7.dp, vertical = 3.dp),
          ) {
            Text(
              text = "#$tag",
              fontSize = 9.sp,
              fontFamily = FontFamily.Monospace,
              fontWeight = FontWeight.Medium,
              color = colors.accent,
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      // Expandable Prompt Preview Area (Sunken Box)
      AnimatedVisibility(visible = isExpanded) {
        Column {
          NeumorphicSunkenBox(
            modifier = Modifier
              .fillMaxWidth()
              .padding(vertical = 4.dp),
            cornerRadius = 10.dp,
          ) {
            Text(
              text = prompt.promptText,
              fontSize = 11.sp,
              fontFamily = FontFamily.Monospace,
              lineHeight = 16.sp,
              color = colors.textPrimary.copy(alpha = 0.9f),
              modifier = Modifier.padding(12.dp),
            )
          }
          Spacer(modifier = Modifier.height(8.dp))
        }
      }

      // Actions Row
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        // Toggle Expand Prompt text
        Row(
          modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable { isExpanded = !isExpanded }
            .padding(horizontal = 6.dp, vertical = 4.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = if (isExpanded) "COLLAPSE" else "VIEW PROMPT",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            color = colors.accent,
          )
          Icon(
            imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
            contentDescription = null,
            tint = colors.accent,
            modifier = Modifier.size(16.dp),
          )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
          // Edit Tags/Category button
          NeumorphicButton(
            onClick = { onEditTags(prompt) },
            modifier = Modifier.height(34.dp),
            cornerRadius = 10.dp,
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Default.Label,
                contentDescription = "Edit Tags",
                tint = colors.accent,
                modifier = Modifier.size(13.dp),
              )
              Spacer(modifier = Modifier.width(3.dp))
              Text(
                text = "TAGS",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                color = colors.textPrimary,
              )
            }
          }

          // Copilot action
          NeumorphicButton(
            onClick = { onSendToCopilot(prompt) },
            modifier = Modifier.height(34.dp),
            cornerRadius = 10.dp,
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Default.AutoFixHigh,
                contentDescription = null,
                tint = ElectricCyan,
                modifier = Modifier.size(13.dp),
              )
              Spacer(modifier = Modifier.width(3.dp))
              Text(
                text = "COPILOT",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                color = colors.textPrimary,
              )
            }
          }

          // Copy Prompt Button
          NeumorphicButton(
            onClick = { onCopyPrompt(prompt) },
            modifier = Modifier.height(34.dp),
            cornerRadius = 10.dp,
            isAccent = true,
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Default.ContentCopy,
                contentDescription = null,
                tint = if (colors.isDark) Color(0xFF181A20) else Color.White,
                modifier = Modifier.size(13.dp),
              )
              Spacer(modifier = Modifier.width(3.dp))
              Text(
                text = "COPY",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                color = if (colors.isDark) Color(0xFF181A20) else Color.White,
              )
            }
          }
        }
      }
    }
  }
}

fun copyToClipboard(context: Context, text: String, title: String) {
  val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
  val clip = ClipData.newPlainText("Prompt Vault OS", text)
  clipboard.setPrimaryClip(clip)
  Toast.makeText(context, "Copied: $title", Toast.LENGTH_SHORT).show()
}
