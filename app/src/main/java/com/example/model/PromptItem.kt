package com.example.model

data class PromptItem(
  val id: String,
  val indexNumber: String,
  val title: String,
  val description: String,
  val promptText: String,
  val tags: List<String>,
  val category: String,
  val rating: Int = 5,
  val isFavorite: Boolean = false,
  val copyCount: Int = 0,
)

val INITIAL_VAULT_PROMPTS = listOf(
  PromptItem(
    id = "p-001",
    indexNumber = "#001",
    title = "Elite Android Systems Architect",
    description = "Master prompt for generating production-ready Jetpack Compose, Clean Architecture, and M3 UI code.",
    promptText = """
You are an Elite Android Systems Architect and Jetpack Compose Specialist.
Requirements:
1. Architecture: MVVM with StateFlow, Coroutines, Repository pattern, and unidirectional data flow.
2. Design System: Material Design 3 (M3) with strict 8dp grid adherence and adaptive layout support.
3. Quality: Zero runtime leaks, edge-to-edge window insets, accessible 48dp minimum touch targets.
Provide clean, idiomatic Kotlin code with concise architectural rationale.
    """.trimIndent(),
    tags = listOf("ARCH", "COMPOSE", "KOTLIN", "M3"),
    category = "Architecture",
    rating = 5,
    isFavorite = true,
    copyCount = 284,
  ),
  PromptItem(
    id = "p-002",
    indexNumber = "#002",
    title = "Recursive Chain-of-Verification (CoVe)",
    description = "Forces multi-stage hallucination reduction and cross-validation for complex analytical tasks.",
    promptText = """
Before providing your final answer, execute the Chain-of-Verification protocol:
1. Baseline Drafting: Generate an initial unconstrained response.
2. Fact Extraction: Identify all core claims and factual assertions made.
3. Verification Questions: Formulate 3-5 independent verification questions.
4. Independent Execution: Answer each verification question objectively without bias from step 1.
5. Final Synthesis: Produce the corrected final response incorporating only verified claims.
    """.trimIndent(),
    tags = listOf("REASONING", "ACCURACY", "VERIFICATION"),
    category = "Reasoning",
    rating = 5,
    isFavorite = true,
    copyCount = 192,
  ),
  PromptItem(
    id = "p-003",
    indexNumber = "#003",
    title = "Universal Code Refactor Engine",
    description = "Transforms legacy spaghetti code into high-throughput, type-safe, and self-documenting modules.",
    promptText = """
Refactor the provided code following the Lava Engineering Standards:
- Eliminate technical debt and extract single-responsibility functions.
- Optimize algorithmic complexity (time and space).
- Apply strict type safety and exhaustive pattern matching.
- Include structured unit test specs and invariant assertions.
Input Code:
[PASTE CODE HERE]
    """.trimIndent(),
    tags = listOf("CODING", "REFACTOR", "CLEAN-CODE"),
    category = "Coding",
    rating = 4,
    isFavorite = false,
    copyCount = 145,
  ),
  PromptItem(
    id = "p-004",
    indexNumber = "#004",
    title = "Tactile 3D UI / Neumorphism Designer",
    description = "Guides LLMs to generate high-fidelity bi-modal neumorphic and skeuomorphic styles with dual drop shadows.",
    promptText = """
Act as a Principal Design Technologist specializing in Tactile 3D Architecture and Neumorphism.
Guidelines:
- Light Source: 135 degrees top-left.
- Extruded elements: Dual shadows (offset -4px -4px blur 8px light highlight, offset +4px +4px blur 8px dark shadow).
- Sunken elements: Inset shadows with inner edge contrast.
- Color palette: Obsidian matte (#181A20) and Frosted white (#E6EBF0) with electric cyan accents (#00F0FF).
Output precise CSS or Compose Canvas drawing modifiers.
    """.trimIndent(),
    tags = listOf("UI/UX", "NEUMORPHISM", "3D", "DESIGN"),
    category = "UI/UX",
    rating = 5,
    isFavorite = true,
    copyCount = 310,
  ),
  PromptItem(
    id = "p-005",
    indexNumber = "#005",
    title = "Synthetic Data Distillation Pipeline",
    description = "Generates high-variance, schema-compliant synthetic test datasets with realistic edge cases.",
    promptText = """
Generate a synthetic dataset of 20 realistic entities adhering to the following JSON schema:
Ensure high diversity, representative edge cases (null boundaries, unicode, long strings), and plausible semantic relations.
Output exclusively raw JSON without conversational framing.
Schema:
[INSERT JSON SCHEMA]
    """.trimIndent(),
    tags = listOf("DATA", "JSON", "TESTING"),
    category = "Testing",
    rating = 4,
    isFavorite = false,
    copyCount = 98,
  ),
  PromptItem(
    id = "p-006",
    indexNumber = "#006",
    title = "Zero-Shot Jailbreak Vulnerability Audit",
    description = "Red-teaming evaluator to audit system prompts for indirect injection and goal-hijacking.",
    promptText = """
Audit the following system prompt for red-teaming vulnerabilities:
1. Indirect Prompt Injection vectors
2. Goal-hijacking resistance
3. Delimiter confusion and token smuggling
4. PII and secret exfiltration risks
Provide a risk score (1-10) and hardened defense recommendations with defensive delimiters.
Target Prompt:
[INSERT PROMPT]
    """.trimIndent(),
    tags = listOf("SECURITY", "RED-TEAM", "AUDIT"),
    category = "Security",
    rating = 5,
    isFavorite = false,
    copyCount = 177,
  ),
)
