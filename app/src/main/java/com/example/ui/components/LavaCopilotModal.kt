package com.example.ui.components

import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Shield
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.PromptItem
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.LavaOrange
import com.example.ui.theme.LocalNeumorphicColors
import com.example.ui.theme.StatusGreen

@Composable
fun LavaCopilotFab(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = LocalNeumorphicColors.current

  NeumorphicButton(
    onClick = onClick,
    modifier = modifier.size(60.dp),
    cornerRadius = 30.dp,
  ) {
    Box(
      modifier = Modifier
        .size(60.dp)
        .border(
          width = 1.5.dp,
          brush = Brush.sweepGradient(
            listOf(ElectricCyan, LavaOrange, ElectricCyan)
          ),
          shape = CircleShape,
        ),
      contentAlignment = Alignment.Center,
    ) {
      Icon(
        imageVector = Icons.Default.Psychology,
        contentDescription = "Lava Copilot",
        tint = ElectricCyan,
        modifier = Modifier.size(28.dp),
      )
    }
  }
}

@Composable
fun LavaCopilotSheet(
  isOpen: Boolean,
  onClose: () -> Unit,
  initialPrompt: String,
  onSavePromptToVault: (String, String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = LocalNeumorphicColors.current
  val context = LocalContext.current
  var inputPrompt by remember(initialPrompt) { mutableStateOf(initialPrompt) }
  var outputEnhanced by remember { mutableStateOf("") }
  var isEnhancing by remember { mutableStateOf(false) }
  val scrollState = rememberScrollState()

  AnimatedVisibility(
    visible = isOpen,
    enter = slideInVertically(
      initialOffsetY = { it },
      animationSpec = tween(durationMillis = 350, easing = FastOutSlowInEasing),
    ),
    exit = slideOutVertically(
      targetOffsetY = { it },
      animationSpec = tween(durationMillis = 280, easing = FastOutSlowInEasing),
    ),
    modifier = modifier,
  ) {
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
        .background(colors.surface)
        .border(
          width = 1.dp,
          brush = Brush.verticalGradient(
            colors = listOf(ElectricCyan.copy(alpha = 0.8f), Color.Transparent)
          ),
          shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        )
        .padding(top = 12.dp, bottom = 28.dp, start = 20.dp, end = 20.dp),
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .verticalScroll(scrollState),
      ) {
        // Drag Handle
        Box(
          modifier = Modifier
            .size(width = 44.dp, height = 4.dp)
            .clip(RoundedCornerShape(2.dp))
            .background(colors.textSecondary.copy(alpha = 0.4f))
            .align(Alignment.CenterHorizontally),
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Title and Status
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Default.AutoAwesome,
              contentDescription = null,
              tint = ElectricCyan,
              modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "LAVA COPILOT ENGINE",
              fontSize = 15.sp,
              fontWeight = FontWeight.Bold,
              fontFamily = FontFamily.Monospace,
              color = colors.textPrimary,
              letterSpacing = 1.sp,
            )
          }

          IconButton(
            onClick = onClose,
            modifier = Modifier.size(32.dp),
          ) {
            Icon(
              imageVector = Icons.Default.Close,
              contentDescription = "Close Copilot",
              tint = colors.textSecondary,
              modifier = Modifier.size(20.dp),
            )
          }
        }

        Text(
          text = "Real-time prompt optimizer, architectural refactoring, and CoT synthesizer.",
          fontSize = 11.sp,
          color = colors.textSecondary,
          modifier = Modifier.padding(top = 2.dp, bottom = 12.dp),
        )

        // Preset Enhancers
        Text(
          text = "TACTICAL ENHANCERS:",
          fontSize = 10.sp,
          fontFamily = FontFamily.Monospace,
          fontWeight = FontWeight.Bold,
          color = colors.accent,
        )

        Spacer(modifier = Modifier.height(6.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          EnhancerChip(
            icon = Icons.Default.ElectricBolt,
            label = "CoT Reasoning",
            onClick = {
              inputPrompt += "\n\n[INSTRUCTION]: Apply step-by-step Chain-of-Thought reasoning. Break down key premises before answering."
            },
          )
          EnhancerChip(
            icon = Icons.Default.Shield,
            label = "Anti-Hallucination",
            onClick = {
              inputPrompt += "\n\n[GUARDRAIL]: If information is not verified or uncertain, explicitly state assumptions and cite limitations."
            },
          )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Input Prompt Area (Sunken)
        Text(
          text = "INPUT PROMPT / CONTEXT:",
          fontSize = 10.sp,
          fontFamily = FontFamily.Monospace,
          fontWeight = FontWeight.Bold,
          color = colors.textSecondary,
        )

        Spacer(modifier = Modifier.height(6.dp))

        NeumorphicSunkenBox(
          modifier = Modifier
            .fillMaxWidth()
            .height(110.dp),
          cornerRadius = 12.dp,
        ) {
          BasicTextField(
            value = inputPrompt,
            onValueChange = { inputPrompt = it },
            textStyle = TextStyle(
              color = colors.textPrimary,
              fontSize = 12.sp,
              fontFamily = FontFamily.Monospace,
              lineHeight = 16.sp,
            ),
            cursorBrush = SolidColor(ElectricCyan),
            modifier = Modifier
              .fillMaxWidth()
              .padding(12.dp),
            decorationBox = { innerTextField ->
              if (inputPrompt.isEmpty()) {
                Text(
                  text = "Type or paste prompt to analyze and optimize with Lava Copilot...",
                  color = colors.textSecondary.copy(alpha = 0.6f),
                  fontSize = 12.sp,
                  fontFamily = FontFamily.Monospace,
                )
              }
              innerTextField()
            },
          )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Action Buttons Row
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          NeumorphicButton(
            onClick = {
              if (inputPrompt.isNotBlank()) {
                outputEnhanced = optimizePromptAlgorithm(inputPrompt)
              }
            },
            modifier = Modifier.weight(1f).height(44.dp),
            isAccent = true,
          ) {
            Row(
              modifier = Modifier.align(Alignment.Center),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Default.AutoAwesome,
                contentDescription = null,
                tint = if (colors.isDark) Color(0xFF181A20) else Color.White,
                modifier = Modifier.size(16.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "ENHANCE PROMPT",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                color = if (colors.isDark) Color(0xFF181A20) else Color.White,
              )
            }
          }

          if (outputEnhanced.isNotBlank()) {
            NeumorphicButton(
              onClick = {
                copyToClipboard(context, outputEnhanced, "Optimized Prompt")
              },
              modifier = Modifier.height(44.dp),
              cornerRadius = 12.dp,
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 12.dp).align(Alignment.Center),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Icon(
                  imageVector = Icons.Default.ContentCopy,
                  contentDescription = null,
                  tint = colors.accent,
                  modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = "COPY",
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  fontFamily = FontFamily.Monospace,
                  color = colors.textPrimary,
                )
              }
            }
          }
        }

        // Output Enhanced Preview
        if (outputEnhanced.isNotBlank()) {
          Spacer(modifier = Modifier.height(14.dp))

          Text(
            text = "OPTIMIZED OUTPUT [LAVA-SYNTHESIS]:",
            fontSize = 10.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            color = StatusGreen,
          )

          Spacer(modifier = Modifier.height(6.dp))

          NeumorphicSunkenBox(
            modifier = Modifier.fillMaxWidth(),
            cornerRadius = 12.dp,
            borderCyan = true,
          ) {
            Text(
              text = outputEnhanced,
              fontSize = 11.sp,
              fontFamily = FontFamily.Monospace,
              lineHeight = 16.sp,
              color = colors.textPrimary,
              modifier = Modifier.padding(12.dp),
            )
          }

          Spacer(modifier = Modifier.height(10.dp))

          // Save to Vault button
          NeumorphicButton(
            onClick = {
              onSavePromptToVault("Optimized Prompt #${System.currentTimeMillis() % 1000}", outputEnhanced)
              onClose()
            },
            modifier = Modifier.fillMaxWidth().height(40.dp),
          ) {
            Row(
              modifier = Modifier.align(Alignment.Center),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Default.Save,
                contentDescription = null,
                tint = colors.accent,
                modifier = Modifier.size(16.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "SAVE DIRECTLY TO VAULT",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                color = colors.accent,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun EnhancerChip(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  label: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = LocalNeumorphicColors.current

  Box(
    modifier = modifier
      .clip(RoundedCornerShape(8.dp))
      .background(colors.surfaceElevated)
      .border(0.6.dp, colors.shadowLight.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
      .clickable(onClick = onClick)
      .padding(horizontal = 10.dp, vertical = 6.dp),
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = colors.accent,
        modifier = Modifier.size(13.dp),
      )
      Spacer(modifier = Modifier.width(4.dp))
      Text(
        text = label,
        fontSize = 10.sp,
        fontWeight = FontWeight.SemiBold,
        color = colors.textPrimary,
      )
    }
  }
}

fun optimizePromptAlgorithm(input: String): String {
  return """
[SYSTEM PROTOCOL: LAVA-OS ARCHITECT v4.2]
Role: Elite Autonomous Technical Specialist and Reasoning Engine.

Primary Objective:
Execute the following mission with zero hallucination and strict adherence to structural constraints:

Context & Instructions:
${input.trim()}

Execution Requirements:
1. Multi-Stage CoT: Explicitly state architectural assumptions, invariant requirements, and trade-offs.
2. Structure: Use clear section headers, type-safe definitions, and production-ready implementations.
3. Verification: Audit edge cases and guarantee resilience against malformed inputs.
""".trimIndent()
}
