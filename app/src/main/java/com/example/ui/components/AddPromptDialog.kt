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
fun AddPromptDialog(
  onDismiss: () -> Unit,
  onAddPrompt: (PromptItem) -> Unit,
  availableCategories: List<String>,
  availableTags: List<String>,
  onRequestNewCategory: () -> Unit,
  nextIndex: String,
) {
  val colors = LocalNeumorphicColors.current
  var title by remember { mutableStateOf("") }
  var description by remember { mutableStateOf("") }
  var promptText by remember { mutableStateOf("") }
  var selectedCategory by remember {
    mutableStateOf(availableCategories.firstOrNull { it != "All" && it != "Favorites" } ?: "Architecture")
  }
  val tags = remember { mutableStateListOf<String>("PROMPT", "ARCH") }
  var newTagInput by remember { mutableStateOf("") }
  var validationError by remember { mutableStateOf<String?>(null) }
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
          text = "INDEX NEW PROMPT [$nextIndex]",
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold,
          fontFamily = FontFamily.Monospace,
          color = colors.accent,
          letterSpacing = 1.sp,
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Title Input
        Text(
          text = "TITLE",
          fontSize = 10.sp,
          fontFamily = FontFamily.Monospace,
          color = colors.textSecondary,
        )
        Spacer(modifier = Modifier.height(4.dp))
        NeumorphicSunkenBox(
          modifier = Modifier.fillMaxWidth().height(42.dp),
          cornerRadius = 10.dp,
        ) {
          BasicTextField(
            value = title,
            onValueChange = {
              title = it
              validationError = null
            },
            textStyle = TextStyle(color = colors.textPrimary, fontSize = 13.sp),
            cursorBrush = SolidColor(ElectricCyan),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
            decorationBox = { inner ->
              if (title.isEmpty()) Text("e.g. Kotlin Coroutine Engine", color = colors.textSecondary.copy(alpha = 0.5f), fontSize = 12.sp)
              inner()
            },
          )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Category Picker
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "CATEGORY",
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
                  color = if (isSelected) colors.accent else colors.shadowLight.copy(alpha = 0.4f),
                  shape = RoundedCornerShape(8.dp),
                )
                .clickable { selectedCategory = cat }
                .padding(horizontal = 10.dp, vertical = 5.dp),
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

        Spacer(modifier = Modifier.height(12.dp))

        // Multiple Tags Section
        Text(
          text = "ASSIGN MULTIPLE TAGS (${tags.size})",
          fontSize = 10.sp,
          fontFamily = FontFamily.Monospace,
          color = colors.textSecondary,
        )
        Spacer(modifier = Modifier.height(6.dp))

        if (tags.isNotEmpty()) {
          FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            tags.forEach { tag ->
              RemovableTagChip(tag = tag, onRemove = { tags.remove(tag) })
            }
          }
          Spacer(modifier = Modifier.height(8.dp))
        }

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
                    text = "Add custom tag...",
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
                text = "TAG",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                color = if (colors.isDark) Color(0xFF181A20) else Color.White,
              )
            }
          }
        }

        // Suggested tag chips
        val suggestions = availableTags.filter { !tags.contains(it) }.take(5)
        if (suggestions.isNotEmpty()) {
          Spacer(modifier = Modifier.height(8.dp))
          LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            items(suggestions) { sug ->
              Box(
                modifier = Modifier
                  .clip(RoundedCornerShape(6.dp))
                  .background(colors.surfaceElevated)
                  .clickable { tags.add(sug) }
                  .padding(horizontal = 7.dp, vertical = 3.dp),
              ) {
                Text(
                  text = "+ #$sug",
                  fontSize = 9.sp,
                  fontFamily = FontFamily.Monospace,
                  color = colors.accent,
                )
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Description Input
        Text(
          text = "DESCRIPTION",
          fontSize = 10.sp,
          fontFamily = FontFamily.Monospace,
          color = colors.textSecondary,
        )
        Spacer(modifier = Modifier.height(4.dp))
        NeumorphicSunkenBox(
          modifier = Modifier.fillMaxWidth().height(42.dp),
          cornerRadius = 10.dp,
        ) {
          BasicTextField(
            value = description,
            onValueChange = { description = it },
            textStyle = TextStyle(color = colors.textPrimary, fontSize = 12.sp),
            cursorBrush = SolidColor(ElectricCyan),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
            decorationBox = { inner ->
              if (description.isEmpty()) Text("Brief summary of utility", color = colors.textSecondary.copy(alpha = 0.5f), fontSize = 12.sp)
              inner()
            },
          )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Prompt Text Input
        Text(
          text = "PROMPT INSTRUCTIONS",
          fontSize = 10.sp,
          fontFamily = FontFamily.Monospace,
          color = colors.textSecondary,
        )
        Spacer(modifier = Modifier.height(4.dp))
        NeumorphicSunkenBox(
          modifier = Modifier.fillMaxWidth().height(96.dp),
          cornerRadius = 10.dp,
        ) {
          BasicTextField(
            value = promptText,
            onValueChange = {
              promptText = it
              validationError = null
            },
            textStyle = TextStyle(color = colors.textPrimary, fontSize = 12.sp, fontFamily = FontFamily.Monospace),
            cursorBrush = SolidColor(ElectricCyan),
            modifier = Modifier.fillMaxWidth().padding(10.dp),
            decorationBox = { inner ->
              if (promptText.isEmpty()) Text("You are an expert...", color = colors.textSecondary.copy(alpha = 0.5f), fontSize = 12.sp, fontFamily = FontFamily.Monospace)
              inner()
            },
          )
        }

        if (validationError != null) {
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = validationError ?: "",
            fontSize = 10.sp,
            color = Color(0xFFFF5252),
            fontFamily = FontFamily.Monospace,
          )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Buttons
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
              if (title.isBlank()) {
                validationError = "Please enter a prompt title."
              } else if (promptText.isBlank()) {
                validationError = "Please enter the prompt instructions."
              } else {
                val newPrompt = PromptItem(
                  id = "custom-${System.currentTimeMillis()}",
                  indexNumber = nextIndex,
                  title = title.trim(),
                  description = if (description.isNotBlank()) description.trim() else "Custom Vault prompt.",
                  promptText = promptText.trim(),
                  tags = if (tags.isNotEmpty()) tags.toList() else listOf("CUSTOM", "VAULT"),
                  category = selectedCategory,
                  rating = 5,
                  isFavorite = true,
                )
                onAddPrompt(newPrompt)
                onDismiss()
              }
            },
            modifier = Modifier.weight(1f).height(42.dp),
            cornerRadius = 10.dp,
            isAccent = true,
          ) {
            Text(
              text = "SAVE TO VAULT",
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
