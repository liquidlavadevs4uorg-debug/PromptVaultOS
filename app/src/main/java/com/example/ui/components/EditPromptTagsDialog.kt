package com.example.ui.components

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.model.PromptItem
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.LocalNeumorphicColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EditPromptTagsDialog(
  prompt: PromptItem,
  availableCategories: List<String>,
  availableTags: List<String>,
  onDismiss: () -> Unit,
  onSave: (String, List<String>) -> Unit,
  onRequestNewCategory: () -> Unit,
) {
  val colors = LocalNeumorphicColors.current
  var selectedCategory by remember { mutableStateOf(prompt.category) }
  val tags = remember { mutableStateListOf<String>().apply { addAll(prompt.tags) } }
  var newTagInput by remember { mutableStateOf("") }
  val scrollState = rememberScrollState()

  Dialog(onDismissRequest = onDismiss) {
    NeumorphicCard(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      cornerRadius = 20.dp,
      elevation = 8.dp,
      borderCyan = true,
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(20.dp)
          .verticalScroll(scrollState),
      ) {
        Text(
          text = "MANAGE CATEGORY & TAGS",
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold,
          fontFamily = FontFamily.Monospace,
          color = colors.accent,
          letterSpacing = 1.sp,
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
          text = prompt.title,
          fontSize = 12.sp,
          fontWeight = FontWeight.SemiBold,
          color = colors.textPrimary,
          maxLines = 1,
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Category Selection
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "SELECT CATEGORY",
            fontSize = 10.sp,
            fontFamily = FontFamily.Monospace,
            color = colors.textSecondary,
          )

          Text(
            text = "+ NEW CATEGORY",
            fontSize = 10.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            color = colors.accent,
            modifier = Modifier.clickable { onRequestNewCategory() },
          )
        }

        Spacer(modifier = Modifier.height(6.dp))

        LazyRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          items(availableCategories.filter { it != "All" && it != "Favorites" }) { cat ->
            val isSelected = cat.equals(selectedCategory, ignoreCase = true)
            Box(
              modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(if (isSelected) colors.accent else colors.surface)
                .border(
                  width = 1.dp,
                  color = if (isSelected) colors.accent else colors.shadowLight.copy(alpha = 0.5f),
                  shape = RoundedCornerShape(8.dp),
                )
                .clickable { selectedCategory = cat }
                .padding(horizontal = 10.dp, vertical = 6.dp),
            ) {
              Text(
                text = cat.uppercase(),
                fontSize = 10.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) {
                  if (colors.isDark) Color(0xFF181A20) else Color.White
                } else {
                  colors.textSecondary
                },
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Multiple Tags Manager
        Text(
          text = "ASSIGN MULTIPLE TAGS (${tags.size})",
          fontSize = 10.sp,
          fontFamily = FontFamily.Monospace,
          color = colors.textSecondary,
        )

        Spacer(modifier = Modifier.height(6.dp))

        // Current assigned tags as removable pills
        if (tags.isEmpty()) {
          Text(
            text = "No tags assigned yet. Add tags below.",
            fontSize = 11.sp,
            color = colors.textSecondary.copy(alpha = 0.6f),
          )
        } else {
          FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            tags.forEach { tag ->
              RemovableTagChip(
                tag = tag,
                onRemove = { tags.remove(tag) },
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Add new tag input field
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          NeumorphicSunkenBox(
            modifier = Modifier.weight(1f).height(40.dp),
            cornerRadius = 8.dp,
          ) {
            BasicTextField(
              value = newTagInput,
              onValueChange = { newTagInput = it },
              textStyle = TextStyle(
                color = colors.textPrimary,
                fontSize = 12.sp,
                fontFamily = FontFamily.Monospace,
              ),
              cursorBrush = SolidColor(ElectricCyan),
              modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 10.dp),
              decorationBox = { inner ->
                if (newTagInput.isEmpty()) {
                  Text(
                    text = "Type tag name...",
                    color = colors.textSecondary.copy(alpha = 0.5f),
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                  )
                }
                inner()
              },
            )
          }

          NeumorphicButton(
            onClick = {
              val formatted = newTagInput.trim().uppercase().removePrefix("#")
              if (formatted.isNotBlank() && !tags.contains(formatted)) {
                tags.add(formatted)
                newTagInput = ""
              }
            },
            modifier = Modifier.height(40.dp),
            cornerRadius = 8.dp,
            isAccent = true,
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp).align(Alignment.Center),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Default.Add,
                contentDescription = null,
                tint = if (colors.isDark) Color(0xFF181A20) else Color.White,
                modifier = Modifier.size(14.dp),
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "ADD",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                color = if (colors.isDark) Color(0xFF181A20) else Color.White,
              )
            }
          }
        }

        // Quick suggested tags from the vault
        val suggestedTags = availableTags.filter { !tags.contains(it) }.take(6)
        if (suggestedTags.isNotEmpty()) {
          Spacer(modifier = Modifier.height(10.dp))
          Text(
            text = "SUGGESTED FROM VAULT:",
            fontSize = 9.sp,
            fontFamily = FontFamily.Monospace,
            color = colors.textSecondary,
          )
          Spacer(modifier = Modifier.height(4.dp))
          LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            items(suggestedTags) { sugTag ->
              Box(
                modifier = Modifier
                  .clip(RoundedCornerShape(6.dp))
                  .background(colors.surfaceElevated)
                  .clickable { tags.add(sugTag) }
                  .padding(horizontal = 7.dp, vertical = 3.dp),
              ) {
                Text(
                  text = "+ #$sugTag",
                  fontSize = 9.sp,
                  fontFamily = FontFamily.Monospace,
                  color = colors.accent,
                )
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Action Buttons
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          NeumorphicButton(
            onClick = onDismiss,
            modifier = Modifier.weight(1f).height(42.dp),
            cornerRadius = 10.dp,
          ) {
            Text(
              text = "CANCEL",
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              fontFamily = FontFamily.Monospace,
              color = colors.textSecondary,
              modifier = Modifier.align(Alignment.Center),
            )
          }

          NeumorphicButton(
            onClick = {
              onSave(selectedCategory, tags.toList())
              onDismiss()
            },
            modifier = Modifier.weight(1f).height(42.dp),
            cornerRadius = 10.dp,
            isAccent = true,
          ) {
            Text(
              text = "SAVE CHANGES",
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              fontFamily = FontFamily.Monospace,
              color = if (colors.isDark) Color(0xFF181A20) else Color.White,
              modifier = Modifier.align(Alignment.Center),
            )
          }
        }
      }
    }
  }
}

@Composable
fun RemovableTagChip(
  tag: String,
  onRemove: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = LocalNeumorphicColors.current

  Box(
    modifier = modifier
      .clip(RoundedCornerShape(8.dp))
      .background(colors.accent.copy(alpha = 0.18f))
      .border(0.8.dp, colors.accent.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
      .padding(start = 8.dp, end = 4.dp, top = 3.dp, bottom = 3.dp),
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Text(
        text = "#$tag",
        fontSize = 10.sp,
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        color = colors.accent,
      )
      Spacer(modifier = Modifier.width(4.dp))
      Box(
        modifier = Modifier
          .size(16.dp)
          .clip(RoundedCornerShape(4.dp))
          .clickable { onRemove() },
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.Default.Close,
          contentDescription = "Remove tag",
          tint = colors.accent,
          modifier = Modifier.size(12.dp),
        )
      }
    }
  }
}
