package io.github.kvmy666.duostatusbar.settings

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * The size control shows the physical scale directly (50..500), so the mapping is the clamped
 * identity. These tests pin that contract so a slider value can never drift from what the module
 * draws with.
 */
class DuoSizeScaleTest {

    @Test
    fun `logical bounds map to the physical bounds`() {
        assertEquals(50, DuoPrefs.logicalToPhysical(DuoPrefs.MIN_LOGICAL_SIZE))
        assertEquals(500, DuoPrefs.logicalToPhysical(DuoPrefs.MAX_LOGICAL_SIZE))
    }

    @Test
    fun `mapping is the identity at the midpoint`() {
        assertEquals(275, DuoPrefs.logicalToPhysical(275))
        assertEquals(275, DuoPrefs.physicalToLogical(275))
    }

    @Test
    fun `an existing physical 176 displays as 176`() {
        assertEquals(176, DuoPrefs.physicalToLogical(176))
        assertEquals(176, DuoPrefs.logicalToPhysical(176))
    }

    @Test
    fun `old physical range 50 to 220 stays valid`() {
        assertEquals(50, DuoPrefs.physicalToLogical(50))
        assertEquals(220, DuoPrefs.physicalToLogical(220))
        assertEquals(220, DuoPrefs.logicalToPhysical(220))
    }

    @Test
    fun `every logical step round-trips through the physical value`() {
        for (logical in DuoPrefs.MIN_LOGICAL_SIZE..DuoPrefs.MAX_LOGICAL_SIZE) {
            assertEquals(
                "logical=$logical",
                logical,
                DuoPrefs.physicalToLogical(DuoPrefs.logicalToPhysical(logical))
            )
        }
    }

    @Test
    fun `logical input outside 50 to 500 is clamped`() {
        assertEquals(50, DuoPrefs.logicalToPhysical(49))
        assertEquals(500, DuoPrefs.logicalToPhysical(501))
        assertEquals(50, DuoPrefs.logicalToPhysical(Int.MIN_VALUE))
        assertEquals(500, DuoPrefs.logicalToPhysical(Int.MAX_VALUE))
    }

    @Test
    fun `physical input outside 50 to 500 is clamped`() {
        assertEquals(50, DuoPrefs.physicalToLogical(49))
        assertEquals(500, DuoPrefs.physicalToLogical(501))
        assertEquals(50, DuoPrefs.physicalToLogical(Int.MIN_VALUE))
        assertEquals(500, DuoPrefs.physicalToLogical(Int.MAX_VALUE))
    }
}
