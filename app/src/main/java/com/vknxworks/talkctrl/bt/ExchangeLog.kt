package com.vknxworks.talkctrl.bt

import com.vknxworks.talkctrl.protocol.Caip
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * What TalkCtrl and the unit say to each other, for a bug report. Off until you turn it on, kept in memory only (gone
 * when it's turned off or the app closes), and written to a file only when you save it. The unit's serial number, its
 * name, the speed-dial number and any other text are left out, and so is the unit's Bluetooth address.
 */
class ExchangeLog(private val max: Int = 500, private val clock: () -> LocalTime = LocalTime::now) {
    private val lines = ArrayDeque<String>()
    private val _count = MutableStateFlow(0)

    /** How many messages are kept now. */
    val count: StateFlow<Int> = _count.asStateFlow()

    private val _on = MutableStateFlow(false)
    val on: StateFlow<Boolean> = _on.asStateFlow()

    fun setOn(value: Boolean) {
        _on.value = value
        if (!value) synchronized(lines) { lines.clear(); _count.value = 0 }
    }

    fun sent(d: ByteArray) = add(">", d)
    fun received(d: ByteArray) = add("<", d)

    private fun add(direction: String, d: ByteArray) {
        if (!_on.value) return
        synchronized(lines) {
            lines.addLast("${clock().format(TIME)} $direction ${describe(d)}")
            while (lines.size > max) lines.removeFirst()
            _count.value = lines.size
        }
    }

    fun text(header: String): String = synchronized(lines) { (listOf(header, "") + lines).joinToString("\n", postfix = "\n") }

    companion object {
        private val TIME = DateTimeFormatter.ofPattern("HH:mm:ss.SSS")

        /** Messages that carry a name, a number or the serial: only their length is written down. */
        private val PRIVATE = setOf(
            Caip.OP_SET_SPEED_DIAL, Caip.OP_SET_FRIENDLY_NAME,
            Caip.OP_UPDATE_SPEED_DIAL, Caip.OP_UPDATE_FRIENDLY_NAME, Caip.OP_UPDATE_SERIAL,
        )

        /** Messages whose layout is known to hold settings and states, never text. */
        private val PLAIN = setOf(
            Caip.OP_GET_PARAM, Caip.OP_SET_PARAM, Caip.OP_UPDATE_PARAM, Caip.OP_SERVICE_SET, Caip.OP_CONTROL,
            Caip.OP_SRVC_STATE, Caip.OP_SRVC_BATTERY, Caip.OP_SRVC_MUSIC_SHARING,
        )

        private const val TEXT_RUN = 4

        fun describe(d: ByteArray): String {
            if (d.isEmpty()) return "(empty)"
            val op = d[0].toInt() and 0xFF
            if (op in PRIVATE) return "%02x (%d bytes left out)".format(op, d.size - 1)
            if (op in PLAIN) return d.joinToString(" ") { "%02x".format(it) }
            // A message TalkCtrl doesn't know may hold a rider's name: anything that reads as text is left out.
            val out = ArrayList<String>()
            var i = 0
            while (i < d.size) {
                var end = i
                while (end < d.size && isText(d[end])) end++
                if (end - i >= TEXT_RUN) {
                    out += "(${end - i} text bytes left out)"
                    i = end
                } else {
                    out += "%02x".format(d[i])
                    i++
                }
            }
            return out.joinToString(" ")
        }

        /** Printable ASCII, or a byte of a UTF-8 letter. */
        private fun isText(b: Byte): Boolean = (b.toInt() and 0xFF).let { it in 0x20..0x7E || it in 0x80..0xF4 }
    }
}
