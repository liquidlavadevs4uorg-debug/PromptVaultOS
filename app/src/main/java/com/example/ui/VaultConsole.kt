package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.INITIAL_VAULT_PROMPTS
import com.example.model.PromptItem
import com.example.ui.components.AddCategoryDialog
import com.example.ui.components.AddPromptDialog
import com.example.ui.components.EditPromptTagsDialog
import com.example.ui.components.ExternalPortalsGrid
import com.example.ui.components.LavaCopilotFab
import com.example.ui.components.LavaCopilotSheet
import com.example.ui.components.NeumorphicButton
import com.example.ui.components.NeumorphicCard
import com.example.ui.components.NeumorphicSunkenBox
import com.example.ui.components.PromptCard
import com.example.ui.components.VaultDrawerContent
import com.example.ui.components.copyToClipboard
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.LocalNeumorphicColors
import com.example.ui.theme.StatusGreen
import kotlinx.coroutines.launch

@Composable
fun VaultConsoleScreen(
  isDarkTheme: Boolean,
  onToggleTheme: () -> Unit,
) {
  val colors = LocalNeumorphicColors.current
  val context = LocalContext.current
  val coroutineScope = rememberCoroutineScope()
  val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

  // Prompts State
  val promptList = remember { mutableStateListOf<PromptItem>().apply { addAll(INITIAL_VAULT_PROMPTS) } }

  // Custom Categories State
  val customCategories = remember {
    mutableStateListOf("Architecture", "Reasoning", "Coding", "UI/UX", "Security", "Testing")
  }

  // Filter States
  var searchQuery by remember { mutableStateOf("") }
  var selectedCategory by remember { mutableStateOf("All") }
  val selectedTags = remember { mutableStateListOf<String>() }

  // Modals & Dialogs State
  var isCopilotOpen by remember { mutableStateOf(false) }
  var copilotActivePrompt by remember { mutableStateOf("") }
  var isAddPromptOpen by remember { mutableStateOf(false) }
  var isAddCategoryOpen by remember { mutableStateOf(false) }
  var editingPrompt by remember { mutableStateOf<PromptItem?>(null) }

  // All distinct tags derived from the prompt database
  val allUniqueTags by remember {
    derivedStateOf {
      promptList.flatMap { it.tags }.distinct().sorted()
    }
  }

  // Filtered prompts
  val filteredPrompts = promptList.filter { prompt ->
    val matchesSearch = searchQuery.isBlank() ||
      prompt.title.contains(searchQuery, ignoreCase = true) ||
      prompt.description.contains(searchQuery, ignoreCase = true) ||
      prompt.promptText.contains(searchQuery, ignoreCase = true) ||
      prompt.tags.any { it.contains(searchQuery, ignoreCase = true) }

    val matchesCategory = when (selectedCategory) {
      "All" -> true
      "Favorites" -> prompt.isFavorite
      else -> prompt.category.equals(selectedCategory, ignoreCase = true)
    }

    val matchesTags = selectedTags.isEmpty() || selectedTags.all { tag ->
      prompt.tags.any { it.equals(tag, ignoreCase = true) }
    }

    matchesSearch && matchesCategory && matchesTags
  }

  ModalNavigationDrawer(
    drawerState = drawerState,
    drawerContent = {
      ModalDrawerSheet(
        drawerContainerColor = colors.background,
        drawerContentColor = colors.textPrimary,
      ) {
        VaultDrawerContent(
          onClose = { coroutineScope.launch { drawerState.close() } },
          isDarkTheme = isDarkTheme,
          onToggleTheme = onToggleTheme,
          onSelectFilter = { category ->
            selectedCategory = category
          },
          activeFilter = selectedCategory,
          totalCount = promptList.size,
          favoritesCount = promptList.count { it.isFavorite },
        )
      }
    },
  ) {
    Scaffold(
      modifier = Modifier
        .fillMaxSize()
        .background(colors.background),
      containerColor = colors.background,
      floatingActionButton = {
        LavaCopilotFab(
          onClick = {
            if (copilotActivePrompt.isBlank() && promptList.isNotEmpty()) {
              copilotActivePrompt = promptList.first().promptText
            }
            isCopilotOpen = true
          },
          modifier = Modifier.padding(bottom = 12.dp, end = 6.dp),
        )
      },
    ) { innerPadding ->
      Box(
        modifier = Modifier
          .fillMaxSize()
          .padding(innerPadding),
      ) {
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = 16.dp,
            bottom = 110.dp, // Ensures FAB never obscures lowest cards!
          ),
          verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          // 1. TOP CONSOLE BAR
          item {
            ConsoleTopBar(
              onOpenDrawer = { coroutineScope.launch { drawerState.open() } },
              isDarkTheme = isDarkTheme,
              onToggleTheme = onToggleTheme,
              onOpenAddPrompt = { isAddPromptOpen = true },
            )
          }

          // 2. SYSTEM DIAGNOSTICS HUD
          item {
            VaultSystemHud(
              totalIndexed = promptList.size,
              activeCategory = selectedCategory,
              activeTagCount = selectedTags.size,
            )
          }

          // 3. 3D-EXTRUDED SEARCH BAR, CATEGORY SELECTOR & TAG FILTER BAR
          item {
            ConsoleFilterEngine(
              searchQuery = searchQuery,
              onSearchQueryChange = { searchQuery = it },
              categories = listOf("All", "Favorites") + customCategories,
              selectedCategory = selectedCategory,
              onSelectCategory = { selectedCategory = it },
              onOpenAddCategory = { isAddCategoryOpen = true },
              allTags = allUniqueTags,
              selectedTags = selectedTags,
              onToggleTag = { tag ->
                if (selectedTags.contains(tag)) {
                  selectedTags.remove(tag)
                } else {
                  selectedTags.add(tag)
                }
              },
              onClearAllTags = { selectedTags.clear() },
            )
          }

          // 4. EXTERNAL PORTALS GRID (2x2)
          item {
            ExternalPortalsGrid()
          }

          // 5. PROMPT FEED HEADER WITH ACTIVE FILTER CHIPS
          item {
            Column(modifier = Modifier.fillMaxWidth()) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Text(
                    text = "PROMPT VAULT FEED",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace,
                    color = colors.accent,
                    letterSpacing = 1.sp,
                  )
                  Spacer(modifier = Modifier.width(8.dp))
                  Box(
                    modifier = Modifier
                      .clip(RoundedCornerShape(6.dp))
                      .background(colors.accent.copy(alpha = 0.15f))
                      .padding(horizontal = 6.dp, vertical = 2.dp),
                  ) {
                    Text(
                      text = "${filteredPrompts.size} RESULTS",
                      fontSize = 9.sp,
                      fontFamily = FontFamily.Monospace,
                      fontWeight = FontWeight.Bold,
                      color = colors.accent,
                    )
                  }
                }

                if (selectedCategory != "All" || selectedTags.isNotEmpty() || searchQuery.isNotBlank()) {
                  Text(
                    text = "RESET ALL",
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    color = colors.accent,
                    modifier = Modifier.clickable {
                      selectedCategory = "All"
                      selectedTags.clear()
                      searchQuery = ""
                    },
                  )
                }
              }

              // Active filter pills indicator
              if (selectedCategory != "All" || selectedTags.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  if (selectedCategory != "All") {
                    item {
                      ActiveFilterBadge(
                        label = "Category: $selectedCategory",
                        onClear = { selectedCategory = "All" },
                      )
                    }
                  }
                  items(selectedTags) { tag ->
                    ActiveFilterBadge(
                      label = "#$tag",
                      onClear = { selectedTags.remove(tag) },
                    )
                  }
                }
              }
            }
          }

          // 6. PROMPT CARDS LIST
          if (filteredPrompts.isEmpty()) {
            item {
              EmptyVaultState(
                searchQuery = searchQuery,
                category = selectedCategory,
                activeTags = selectedTags,
                onClearFilter = {
                  searchQuery = ""
                  selectedCategory = "All"
                  selectedTags.clear()
                },
              )
            }
          } else {
            items(filteredPrompts, key = { it.id }) { prompt ->
              PromptCard(
                prompt = prompt,
                onToggleFavorite = { id ->
                  val index = promptList.indexOfFirst { it.id == id }
                  if (index != -1) {
                    val current = promptList[index]
                    promptList[index] = current.copy(isFavorite = !current.isFavorite)
                  }
                },
                onSendToCopilot = { selectedPrompt ->
                  copilotActivePrompt = selectedPrompt.promptText
                  isCopilotOpen = true
                },
                onCopyPrompt = { selectedPrompt ->
                  val index = promptList.indexOfFirst { it.id == selectedPrompt.id }
                  if (index != -1) {
                    val current = promptList[index]
                    promptList[index] = current.copy(copyCount = current.copyCount + 1)
                  }
                  copyToClipboard(context, selectedPrompt.promptText, selectedPrompt.title)
                },
                onEditTags = { promptToEdit ->
                  editingPrompt = promptToEdit
                },
                onTagClick = { clickedTag ->
                  if (!selectedTags.contains(clickedTag)) {
                    selectedTags.add(clickedTag)
                  }
                },
              )
            }
          }
        }

        // Lava Copilot Bottom Sheet (smoothly animated in and out)
        LavaCopilotSheet(
          isOpen = isCopilotOpen,
          onClose = { isCopilotOpen = false },
          initialPrompt = copilotActivePrompt,
          onSavePromptToVault = { title, content ->
            val nextNum = "#%03d".format(promptList.size + 1)
            val newPrompt = PromptItem(
              id = "copilot-${System.currentTimeMillis()}",
              indexNumber = nextNum,
              title = title,
              description = "Synthesized and verified via Lava Copilot Engine.",
              promptText = content,
              tags = listOf("COPILOT", "SYNTHESIS", "REASONING"),
              category = "Reasoning",
              rating = 5,
              isFavorite = true,
            )
            promptList.add(0, newPrompt)
          },
          modifier = Modifier.align(Alignment.BottomCenter),
        )

        // Add Prompt Dialog
        if (isAddPromptOpen) {
          val nextIndex = "#%03d".format(promptList.size + 1)
          AddPromptDialog(
            onDismiss = { isAddPromptOpen = false },
            onAddPrompt = { newPrompt ->
              promptList.add(0, newPrompt)
              if (!customCategories.contains(newPrompt.category) && newPrompt.category != "Favorites") {
                customCategories.add(newPrompt.category)
              }
            },
            availableCategories = customCategories,
            availableTags = allUniqueTags,
            onRequestNewCategory = {
              isAddCategoryOpen = true
            },
            nextIndex = nextIndex,
          )
        }

        // Add Category Dialog
        if (isAddCategoryOpen) {
          AddCategoryDialog(
            onDismiss = { isAddCategoryOpen = false },
            onAddCategory = { newCategory ->
              if (!customCategories.any { it.equals(newCategory, ignoreCase = true) }) {
                customCategories.add(newCategory)
              }
              selectedCategory = newCategory
            },
          )
        }

        // Edit Prompt Tags/Category Dialog
        editingPrompt?.let { targetPrompt ->
          EditPromptTagsDialog(
            prompt = targetPrompt,
            availableCategories = customCategories,
            availableTags = allUniqueTags,
            onDismiss = { editingPrompt = null },
            onSave = { updatedCategory, updatedTags ->
              val index = promptList.indexOfFirst { it.id == targetPrompt.id }
              if (index != -1) {
                promptList[index] = targetPrompt.copy(
                  category = updatedCategory,
                  tags = updatedTags,
                )
                if (!customCategories.contains(updatedCategory)) {
                  customCategories.add(updatedCategory)
                }
              }
            },
            onRequestNewCategory = {
              isAddCategoryOpen = true
            },
          )
        }
      }
    }
  }
}

@Composable
private fun ConsoleTopBar(
  onOpenDrawer: () -> Unit,
  isDarkTheme: Boolean,
  onToggleTheme: () -> Unit,
  onOpenAddPrompt: () -> Unit,
) {
  val colors = LocalNeumorphicColors.current

  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    // Left: Drawer menu toggle
    NeumorphicButton(
      onClick = onOpenDrawer,
      modifier = Modifier.size(44.dp),
      cornerRadius = 12.dp,
    ) {
      Icon(
        imageVector = Icons.Default.Menu,
        contentDescription = "Menu",
        tint = colors.accent,
        modifier = Modifier.size(20.dp).align(Alignment.Center),
      )
    }

    // Center: App Title & Security Status
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
          modifier = Modifier
            .size(8.dp)
            .clip(CircleShape)
            .background(ElectricCyan),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = "PROMPT VAULT OS",
          fontSize = 17.sp,
          fontWeight = FontWeight.ExtraBold,
          fontFamily = FontFamily.Monospace,
          color = colors.textPrimary,
          letterSpacing = 1.2.sp,
        )
      }
      Text(
        text = "TACTILE 3D ARCHITECTURE",
        fontSize = 9.sp,
        fontWeight = FontWeight.SemiBold,
        fontFamily = FontFamily.Monospace,
        color = colors.accent,
        letterSpacing = 1.sp,
      )
    }

    // Right: Add prompt & Theme toggle
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      NeumorphicButton(
        onClick = onOpenAddPrompt,
        modifier = Modifier.size(44.dp),
        cornerRadius = 12.dp,
        isAccent = true,
      ) {
        Icon(
          imageVector = Icons.Default.Add,
          contentDescription = "Add Prompt",
          tint = if (colors.isDark) Color(0xFF181A20) else Color.White,
          modifier = Modifier.size(20.dp).align(Alignment.Center),
        )
      }

      NeumorphicButton(
        onClick = onToggleTheme,
        modifier = Modifier.size(44.dp),
        cornerRadius = 12.dp,
      ) {
        Icon(
          imageVector = if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
          contentDescription = "Theme",
          tint = colors.textPrimary,
          modifier = Modifier.size(18.dp).align(Alignment.Center),
        )
      }
    }
  }
}

@Composable
private fun VaultSystemHud(
  totalIndexed: Int,
  activeCategory: String,
  activeTagCount: Int,
) {
  val colors = LocalNeumorphicColors.current

  NeumorphicCard(
    modifier = Modifier.fillMaxWidth(),
    cornerRadius = 18.dp,
    elevation = 6.dp,
    borderCyan = true,
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Default.Speed,
            contentDescription = null,
            tint = ElectricCyan,
            modifier = Modifier.size(16.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "SYSTEM TELEMETRY HUD",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            color = colors.accent,
          )
        }

        Box(
          modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(StatusGreen.copy(alpha = 0.2f))
            .padding(horizontal = 6.dp, vertical = 2.dp),
        ) {
          Text(
            text = "SYSTEM READY",
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            color = StatusGreen,
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        HudMetricBox(
          label = "INDEXED",
          value = "$totalIndexed Prompts",
          modifier = Modifier.weight(1f),
        )
        HudMetricBox(
          label = "CATEGORY",
          value = activeCategory,
          modifier = Modifier.weight(1f),
        )
        HudMetricBox(
          label = "TAG FILTERS",
          value = if (activeTagCount > 0) "$activeTagCount Active" else "None",
          modifier = Modifier.weight(1f),
        )
      }
    }
  }
}

@Composable
private fun HudMetricBox(
  label: String,
  value: String,
  modifier: Modifier = Modifier,
) {
  val colors = LocalNeumorphicColors.current

  NeumorphicSunkenBox(
    modifier = modifier.height(52.dp),
    cornerRadius = 10.dp,
  ) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(horizontal = 8.dp, vertical = 6.dp),
      verticalArrangement = Arrangement.Center,
    ) {
      Text(
        text = label,
        fontSize = 8.sp,
        fontFamily = FontFamily.Monospace,
        color = colors.textSecondary,
      )
      Text(
        text = value,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace,
        color = colors.textPrimary,
        maxLines = 1,
      )
    }
  }
}

@Composable
private fun ConsoleFilterEngine(
  searchQuery: String,
  onSearchQueryChange: (String) -> Unit,
  categories: List<String>,
  selectedCategory: String,
  onSelectCategory: (String) -> Unit,
  onOpenAddCategory: () -> Unit,
  allTags: List<String>,
  selectedTags: List<String>,
  onToggleTag: (String) -> Unit,
  onClearAllTags: () -> Unit,
) {
  val colors = LocalNeumorphicColors.current

  Column(modifier = Modifier.fillMaxWidth()) {
    // 3D-Extruded search container with sunken input
    NeumorphicCard(
      modifier = Modifier.fillMaxWidth(),
      cornerRadius = 16.dp,
      elevation = 5.dp,
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        NeumorphicSunkenBox(
          modifier = Modifier
            .fillMaxWidth()
            .height(46.dp),
          cornerRadius = 12.dp,
          borderCyan = searchQuery.isNotEmpty(),
        ) {
          Row(
            modifier = Modifier
              .fillMaxSize()
              .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Default.Search,
              contentDescription = "Search",
              tint = if (searchQuery.isNotEmpty()) colors.accent else colors.textSecondary,
              modifier = Modifier.size(18.dp),
            )

            Spacer(modifier = Modifier.width(8.dp))

            BasicTextField(
              value = searchQuery,
              onSearchQueryChange,
              textStyle = TextStyle(
                color = colors.textPrimary,
                fontSize = 13.sp,
                fontFamily = FontFamily.Monospace,
              ),
              cursorBrush = SolidColor(ElectricCyan),
              modifier = Modifier.weight(1f),
              decorationBox = { innerTextField ->
                if (searchQuery.isEmpty()) {
                  Text(
                    text = "Search indexed prompts, tags, or logic...",
                    color = colors.textSecondary.copy(alpha = 0.6f),
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Monospace,
                  )
                }
                innerTextField()
              },
            )

            if (searchQuery.isNotEmpty()) {
              IconButton(
                onClick = { onSearchQueryChange("") },
                modifier = Modifier.size(24.dp),
              ) {
                Icon(
                  imageVector = Icons.Default.Clear,
                  contentDescription = "Clear",
                  tint = colors.textSecondary,
                  modifier = Modifier.size(16.dp),
                )
              }
            }
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(12.dp))

    // Categories Header & Pills
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
          imageVector = Icons.Default.FilterList,
          contentDescription = null,
          tint = colors.accent,
          modifier = Modifier.size(14.dp),
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
          text = "CATEGORIES",
          fontSize = 10.sp,
          fontFamily = FontFamily.Monospace,
          fontWeight = FontWeight.Bold,
          color = colors.accent,
        )
      }

      // "+ NEW CATEGORY" button
      Row(
        modifier = Modifier
          .clip(RoundedCornerShape(6.dp))
          .background(colors.accent.copy(alpha = 0.15f))
          .clickable { onOpenAddCategory() }
          .padding(horizontal = 8.dp, vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Icon(
          imageVector = Icons.Default.Add,
          contentDescription = null,
          tint = colors.accent,
          modifier = Modifier.size(12.dp),
        )
        Spacer(modifier = Modifier.width(3.dp))
        Text(
          text = "NEW CATEGORY",
          fontSize = 9.sp,
          fontFamily = FontFamily.Monospace,
          fontWeight = FontWeight.Bold,
          color = colors.accent,
        )
      }
    }

    Spacer(modifier = Modifier.height(6.dp))

    // Horizontal Category Pills
    LazyRow(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      items(categories) { category ->
        val isSelected = category.equals(selectedCategory, ignoreCase = true)

        Box(
          modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(if (isSelected) colors.accent else colors.surface)
            .border(
              width = if (isSelected) 1.dp else 0.5.dp,
              color = if (isSelected) colors.accent else colors.shadowLight.copy(alpha = 0.4f),
              shape = RoundedCornerShape(10.dp),
            )
            .clickable { onSelectCategory(category) }
            .padding(horizontal = 14.dp, vertical = 7.dp),
        ) {
          Text(
            text = category.uppercase(),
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

    // TAG FILTER ROW
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
          imageVector = Icons.Default.Tag,
          contentDescription = null,
          tint = colors.accent,
          modifier = Modifier.size(14.dp),
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
          text = "FILTER BY TAGS (${allTags.size})",
          fontSize = 10.sp,
          fontFamily = FontFamily.Monospace,
          fontWeight = FontWeight.Bold,
          color = colors.accent,
        )
      }

      if (selectedTags.isNotEmpty()) {
        Text(
          text = "CLEAR TAGS (${selectedTags.size})",
          fontSize = 9.sp,
          fontFamily = FontFamily.Monospace,
          fontWeight = FontWeight.Bold,
          color = Color(0xFFFF5252),
          modifier = Modifier.clickable { onClearAllTags() },
        )
      }
    }

    Spacer(modifier = Modifier.height(6.dp))

    LazyRow(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      items(allTags) { tag ->
        val isTagSelected = selectedTags.contains(tag)

        Box(
          modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(if (isTagSelected) colors.accent else colors.surfaceElevated)
            .border(
              width = if (isTagSelected) 1.2.dp else 0.5.dp,
              color = if (isTagSelected) colors.accent else colors.shadowLight.copy(alpha = 0.4f),
              shape = RoundedCornerShape(8.dp),
            )
            .clickable { onToggleTag(tag) }
            .padding(horizontal = 9.dp, vertical = 5.dp),
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = "#$tag",
              fontSize = 9.sp,
              fontFamily = FontFamily.Monospace,
              fontWeight = FontWeight.Bold,
              color = if (isTagSelected) {
                if (colors.isDark) Color(0xFF181A20) else Color.White
              } else {
                colors.textSecondary
              },
            )
          }
        }
      }
    }
  }
}

@Composable
private fun ActiveFilterBadge(
  label: String,
  onClear: () -> Unit,
) {
  val colors = LocalNeumorphicColors.current

  Box(
    modifier = Modifier
      .clip(RoundedCornerShape(6.dp))
      .background(colors.accent.copy(alpha = 0.2f))
      .border(0.6.dp, colors.accent.copy(alpha = 0.6f), RoundedCornerShape(6.dp))
      .padding(start = 7.dp, end = 4.dp, top = 2.dp, bottom = 2.dp),
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Text(
        text = label,
        fontSize = 9.sp,
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        color = colors.accent,
      )
      Spacer(modifier = Modifier.width(3.dp))
      Box(
        modifier = Modifier
          .size(14.dp)
          .clip(CircleShape)
          .clickable { onClear() },
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.Default.Clear,
          contentDescription = "Remove filter",
          tint = colors.accent,
          modifier = Modifier.size(10.dp),
        )
      }
    }
  }
}

@Composable
private fun EmptyVaultState(
  searchQuery: String,
  category: String,
  activeTags: List<String>,
  onClearFilter: () -> Unit,
) {
  val colors = LocalNeumorphicColors.current

  NeumorphicCard(
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 24.dp),
    cornerRadius = 16.dp,
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(24.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Icon(
        imageVector = Icons.Default.VpnKey,
        contentDescription = null,
        tint = colors.accent,
        modifier = Modifier.size(40.dp),
      )
      Spacer(modifier = Modifier.height(10.dp))
      Text(
        text = "NO MATCHING PROMPTS",
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace,
        color = colors.textPrimary,
      )
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = "No indexed prompts match category [$category] ${if (activeTags.isNotEmpty()) "and tags [${activeTags.joinToString(", ")}]" else ""}",
        fontSize = 11.sp,
        color = colors.textSecondary,
        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
      )
      Spacer(modifier = Modifier.height(14.dp))
      NeumorphicButton(
        onClick = onClearFilter,
        cornerRadius = 10.dp,
      ) {
        Text(
          text = "RESET SEARCH & FILTERS",
          fontSize = 10.sp,
          fontFamily = FontFamily.Monospace,
          fontWeight = FontWeight.Bold,
          color = colors.accent,
          modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
        )
      }
    }
  }
}
