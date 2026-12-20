package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.LocalNeumorphicColors

/**
 * Tactile 3D Extruded Neumorphic Container
 * Dual drop-shadows: Light highlight top-left, Dark shadow bottom-right.
 */
@Composable
fun NeumorphicCard(
  modifier: Modifier = Modifier,
  cornerRadius: Dp = 16.dp,
  elevation: Dp = 6.dp,
  borderCyan: Boolean = false,
  backgroundColor: Color? = null,
  content: @Composable BoxScope.() -> Unit,
) {
  val colors = LocalNeumorphicColors.current
  val shape: Shape = RoundedCornerShape(cornerRadius)
  val bg = backgroundColor ?: colors.surface

  Box(
    modifier = modifier
      .drawBehind {
        val cornerPx = cornerRadius.toPx()
        val elevationPx = elevation.toPx()

        // 1. Bottom-Right Dark Shadow
        drawRoundRect(
          color = colors.shadowDark,
          topLeft = Offset(elevationPx * 0.8f, elevationPx * 0.8f),
          size = Size(size.width, size.height),
          cornerRadius = CornerRadius(cornerPx, cornerPx),
        )

        // 2. Top-Left Light Highlight Shadow
        drawRoundRect(
          color = colors.shadowLight,
          topLeft = Offset(-elevationPx * 0.7f, -elevationPx * 0.7f),
          size = Size(size.width, size.height),
          cornerRadius = CornerRadius(cornerPx, cornerPx),
        )
      }
      .clip(shape)
      .background(bg)
      .then(
        if (borderCyan) {
          Modifier.border(
            width = 1.dp,
            brush = Brush.linearGradient(
              colors = listOf(colors.accent, Color.Transparent, colors.accent.copy(alpha = 0.3f))
            ),
            shape = shape,
          )
        } else {
          Modifier.border(
            width = 0.5.dp,
            color = colors.shadowLight.copy(alpha = 0.4f),
            shape = shape,
          )
        }
      ),
    content = content,
  )
}

/**
 * Tactile 3D Sunken / Recessed Neumorphic Container
 * Used for search bars, console telemetry panels, and recessed input fields.
 */
@Composable
fun NeumorphicSunkenBox(
  modifier: Modifier = Modifier,
  cornerRadius: Dp = 12.dp,
  depth: Dp = 3.dp,
  borderCyan: Boolean = false,
  content: @Composable BoxScope.() -> Unit,
) {
  val colors = LocalNeumorphicColors.current
  val shape = RoundedCornerShape(cornerRadius)
  val insetBg = if (colors.isDark) {
    Color(0xFF14151B)
  } else {
    Color(0xFFDCE2E8)
  }

  Box(
    modifier = modifier
      .clip(shape)
      .background(insetBg)
      .drawBehind {
        val depthPx = depth.toPx()
        val cornerPx = cornerRadius.toPx()

        // Inner top/left dark shadow gradient
        drawRoundRect(
          brush = Brush.verticalGradient(
            colors = listOf(
              colors.shadowDark.copy(alpha = 0.55f),
              Color.Transparent,
            ),
            startY = 0f,
            endY = depthPx * 2.5f,
          ),
          size = Size(size.width, depthPx * 2.5f),
          cornerRadius = CornerRadius(cornerPx, cornerPx),
        )

        // Inner bottom/right light edge
        drawRoundRect(
          brush = Brush.verticalGradient(
            colors = listOf(
              Color.Transparent,
              colors.shadowLight.copy(alpha = 0.3f),
            ),
            startY = size.height - depthPx * 2f,
            endY = size.height,
          ),
          topLeft = Offset(0f, size.height - depthPx * 2f),
          size = Size(size.width, depthPx * 2f),
          cornerRadius = CornerRadius(cornerPx, cornerPx),
        )
      }
      .border(
        width = 1.dp,
        color = if (borderCyan) colors.accent.copy(alpha = 0.8f) else colors.shadowDark.copy(alpha = 0.4f),
        shape = shape,
      ),
    content = content,
  )
}

/**
 * Tactile Neumorphic Button
 * Shifts from extruded (raised) to sunken (pressed) when tapped.
 */
@Composable
fun NeumorphicButton(
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  cornerRadius: Dp = 14.dp,
  isAccent: Boolean = false,
  enabled: Boolean = true,
  content: @Composable BoxScope.() -> Unit,
) {
  val colors = LocalNeumorphicColors.current
  val interactionSource = remember { MutableInteractionSource() }
  val isPressed by interactionSource.collectIsPressedAsState()

  val baseBg = when {
    isAccent -> colors.accent
    isPressed -> if (colors.isDark) Color(0xFF1B1D24) else Color(0xFFDFE5EB)
    else -> colors.surface
  }

  val shape = RoundedCornerShape(cornerRadius)

  Box(
    modifier = modifier
      .then(
        if (!isPressed && enabled) {
          Modifier.drawBehind {
            val elevationPx = 4.dp.toPx()
            val cornerPx = cornerRadius.toPx()

            // Bottom-Right Dark
            drawRoundRect(
              color = colors.shadowDark,
              topLeft = Offset(elevationPx * 0.7f, elevationPx * 0.7f),
              size = Size(size.width, size.height),
              cornerRadius = CornerRadius(cornerPx, cornerPx),
            )
            // Top-Left Light
            drawRoundRect(
              color = colors.shadowLight,
              topLeft = Offset(-elevationPx * 0.6f, -elevationPx * 0.6f),
              size = Size(size.width, size.height),
              cornerRadius = CornerRadius(cornerPx, cornerPx),
            )
          }
        } else {
          Modifier
        }
      )
      .clip(shape)
      .background(baseBg)
      .border(
        width = if (isAccent) 1.5.dp else 0.8.dp,
        color = if (isAccent) colors.accent.copy(alpha = 0.9f) else colors.shadowLight.copy(alpha = 0.35f),
        shape = shape,
      )
      .clickable(
        interactionSource = interactionSource,
        indication = ripple(color = colors.accent),
        enabled = enabled,
        onClick = onClick,
      ),
    content = content,
  )
}
