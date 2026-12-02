package com.nrup.devtrack

import org.junit.Assert.assertEquals
import org.junit.Test

class DevTrackFoundationUnitTest {
    @Test
    fun devTrackPackage_isCorrect() {
        val packageName = DevTrackApplication::class.java.`package`?.name
        assertEquals("com.nrup.devtrack", packageName)
    }
}
