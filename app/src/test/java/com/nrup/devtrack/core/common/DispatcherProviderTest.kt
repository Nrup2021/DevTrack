package com.nrup.devtrack.core.common

import com.nrup.devtrack.core.common.dispatcher.DefaultDispatcherProvider
import com.nrup.devtrack.core.common.dispatcher.DispatcherProvider
import kotlinx.coroutines.Dispatchers
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

/**
 * Unit tests verifying [DispatcherProvider] implementation.
 */
class DispatcherProviderTest {

    private val dispatcherProvider: DispatcherProvider = DefaultDispatcherProvider()

    @Test
    fun mainDispatcher_returnsMain() {
        assertNotNull(dispatcherProvider.main)
        assertEquals(Dispatchers.Main, dispatcherProvider.main)
    }

    @Test
    fun ioDispatcher_returnsIO() {
        assertNotNull(dispatcherProvider.io)
        assertEquals(Dispatchers.IO, dispatcherProvider.io)
    }

    @Test
    fun defaultDispatcher_returnsDefault() {
        assertNotNull(dispatcherProvider.default)
        assertEquals(Dispatchers.Default, dispatcherProvider.default)
    }

    @Test
    fun unconfinedDispatcher_returnsUnconfined() {
        assertNotNull(dispatcherProvider.unconfined)
        assertEquals(Dispatchers.Unconfined, dispatcherProvider.unconfined)
    }
}
