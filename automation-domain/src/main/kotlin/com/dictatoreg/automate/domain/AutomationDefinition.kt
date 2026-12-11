package com.dictatoreg.automate.domain

/** Platform-independent automation models. Android capabilities belong in adapters. */
data class AutomationDefinition(
    val id: String,
    val name: String,
    val enabled: Boolean = false,
    val triggers: List<TriggerSpec>,
    val conditions: List<ConditionSpec> = emptyList(),
    val actions: List<ActionSpec>
)

data class TriggerSpec(val type: String, val configuration: Map<String, String> = emptyMap())
data class ConditionSpec(val key: String, val operator: String, val expectedValue: String)
data class ActionSpec(val type: String, val configuration: Map<String, String> = emptyMap())

enum class ExecutionStatus { SUCCESS, FAILURE, SKIPPED, CANCELLED }

data class ActionResult(
    val status: ExecutionStatus,
    val message: String? = null,
    val output: Map<String, String> = emptyMap()
)
