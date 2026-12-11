package com.dictatoreg.automate.core

import com.dictatoreg.automate.domain.ActionSpec
import com.dictatoreg.automate.domain.AutomationDefinition
import com.dictatoreg.automate.domain.TriggerSpec
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AutomationValidatorTest {
    private val validator = AutomationValidator()

    @Test
    fun validDefinitionHasNoIssues() {
        val definition = AutomationDefinition(
            id = "morning",
            name = "Morning routine",
            triggers = listOf(TriggerSpec("manual")),
            actions = listOf(ActionSpec("notification"))
        )

        assertTrue(validator.validate(definition).isEmpty())
    }

    @Test
    fun missingTriggerAndActionAreReported() {
        val definition = AutomationDefinition(
            id = "empty",
            name = "Empty automation",
            triggers = emptyList(),
            actions = emptyList()
        )

        val codes = validator.validate(definition).map { it.code }.toSet()
        assertEquals(setOf("NO_TRIGGER", "NO_ACTION"), codes)
    }
}
