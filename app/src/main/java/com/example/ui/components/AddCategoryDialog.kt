package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.LocalNeumorphicColors

@Composable
fun AddCategoryDialog(
  onDismiss: () -> Unit,
  onAddCategory: (String) -> Unit,
) {
  val colors = LocalNeumorphicColors.current
  var categoryName by remember { mutableStateOf("") }
  var errorText by remember { mutableStateOf<String?>(null) }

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
          .padding(20.dp),
      ) {
        Text(
          text = "CREATE CUSTOM CATEGORY",
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold,
          fontFamily = FontFamily.Monospace,
          color = colors.accent,
          letterSpacing = 1.sp,
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
          text = "Define a new domain to organize and classify prompts in the Vault OS.",
          fontSize = 11.sp,
          color = colors.textSecondary,
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
          text = "CATEGORY NAME",
          fontSize = 10.sp,
          fontFamily = FontFamily.Monospace,
          color = colors.textSecondary,
        )

        Spacer(modifier = Modifier.height(4.dp))

        NeumorphicSunkenBox(
          modifier = Modifier.fillMaxWidth().height(44.dp),
          cornerRadius = 10.dp,
          borderCyan = categoryName.isNotBlank(),
        ) {
          BasicTextField(
            value = categoryName,
            onValueChange = {
              categoryName = it
              errorText = null
            },
            textStyle = TextStyle(
              color = colors.textPrimary,
              fontSize = 13.sp,
              fontFamily = FontFamily.Monospace,
            ),
            cursorBrush = SolidColor(ElectricCyan),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 12.dp),
            decorationBox = { inner ->
              if (categoryName.isEmpty()) {
                Text(
                  text = "e.g. Mobile Dev, DevOps, Red Team, Analytics...",
                  color = colors.textSecondary.copy(alpha = 0.5f),
                  fontSize = 12.sp,
                  fontFamily = FontFamily.Monospace,
                )
              }
              inner()
            },
          )
        }

        if (errorText != null) {
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = errorText ?: "",
            fontSize = 10.sp,
            color = Color(0xFFFF5252),
            fontFamily = FontFamily.Monospace,
          )
        }

        Spacer(modifier = Modifier.height(18.dp))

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
              val formatted = categoryName.trim()
              if (formatted.isBlank()) {
                errorText = "Category name cannot be empty."
              } else {
                onAddCategory(formatted)
                onDismiss()
              }
            },
            modifier = Modifier.weight(1f).height(42.dp),
            cornerRadius = 10.dp,
            isAccent = true,
          ) {
            Text(
              text = "CREATE CATEGORY",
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
