package com.vknxworks.talkctrl.bt

import com.vknxworks.talkctrl.protocol.Caip
import java.time.LocalTime
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class ExchangeLogTest {
    private val log = ExchangeLog(max = 3, clock = { LocalTime.of(9, 5, 1) })

    @Test fun offUntilTurnedOn() {
        log.sent(Caip.getVersion())
        assertEquals(0, log.count.value)
        log.setOn(true)
        log.sent(Caip.getVersion())
        assertEquals("head\n\n09:05:01.000 > 03 00 00\n", log.text("head"))
        log.setOn(false)
        assertEquals(0, log.count.value)
    }

    @Test fun keepsOnlyTheLast() {
        log.setOn(true)
        repeat(5) { log.received(byteArrayOf(0x51, it.toByte())) }
        assertEquals(3, log.count.value)
        assertFalse(log.text("").contains("51 01"))
    }

    @Test fun namesNumbersAndSerialAreLeftOut() {
        assertEquals("43 (9 bytes left out)", ExchangeLog.describe(byteArrayOf(0x43, 8) + "AB123456".toByteArray()))
        assertEquals("12 (6 bytes left out)", ExchangeLog.describe(Caip.setName("Alice")))
        assertEquals("11 (4 bytes left out)", ExchangeLog.describe(Caip.setSpeedDial("112")))
        // Unknown message with a name in it.
        assertEquals("7a 05 (5 text bytes left out) 00 01", ExchangeLog.describe(byteArrayOf(0x7a, 5) + "Alice".toByteArray() + byteArrayOf(0, 1)))
    }

    @Test fun settingsAreShownWhole() {
        assertEquals("40 04 00 41 42 43", ExchangeLog.describe(byteArrayOf(0x40, 4, 0, 0x41, 0x42, 0x43)))
    }
}
