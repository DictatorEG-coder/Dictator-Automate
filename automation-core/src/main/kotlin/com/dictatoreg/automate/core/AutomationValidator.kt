package com.dictatoreg.automate.core

import com.dictatoreg.automate.domain.AutomationDefinition

data class ValidationIssue(
    val code: String,
    val message: String
)

class AutomationValidator {
    fun validate(definition: AutomationDefinition): List<ValidationIssue> = buildList {
        if (definition.id.isBlank()) {
            add(ValidationIssue("EMPTY_ID", "Automation ID must not be blank."))
        }
        if (definition.name.isBlank()) {
            add(ValidationIssue("EMPTY_NAME", "Automation name must not be blank."))
        }
        if (definition.triggers.isEmpty()) {
            add(ValidationIssue("NO_TRIGGER", "At least one trigger is required."))
        }
        if (definition.actions.isEmpty()) {
            add(ValidationIssue("NO_ACTION", "At least one action is required."))
        }
        if (definition.triggers.any { it.type.isBlank() }) {
            add(ValidationIssue("INVALID_TRIGGER", "Trigger type must not be blank."))
        }
        if (definition.actions.any { it.type.isBlank() }) {
            add(ValidationIssue("INVALID_ACTION", "Action type must not be blank."))
        }
    }
}
