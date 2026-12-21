package com.prestapp.app.core.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PrestAppIdTest {

    @Test
    fun prestAppIdCumpleElFormato() {
        assertTrue(Regex("^PA-[A-Z0-9]{6}$").matches(generarPrestAppId()))
    }

    @Test
    fun prestAppIdsGeneradosNoSeRepiten() {
        val generados = (1..2000).map { generarPrestAppId() }.toSet()

        assertEquals(2000, generados.size)
    }
}
