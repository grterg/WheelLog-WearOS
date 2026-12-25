package com.cooper.wheellog

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class WearDataTest {
    private val data = WearData()

    @Test fun followsWheelAndThresholdChangesOnEachPacket() {
        data.updateVoltage(75.0, 66.0, 84.0)
        assertEquals(0.5f, data.voltageFraction!!, 0.00001f)
        data.updateVoltage(75.0, 64.0, 84.0)
        assertEquals(0.55f, data.voltageFraction!!, 0.00001f)
        data.updateVoltage(90.0, 79.2, 100.8)
        assertEquals(0.5f, data.voltageFraction!!, 0.00001f)
        data.updateVoltage(120.0, 105.6, 134.4)
        assertEquals(0.5f, data.voltageFraction!!, 0.00001f)
    }

    @Test fun clampsOnlyTheArc() {
        for ((volts, fraction) in listOf(60.0 to 0f, 66.0 to 0f, 84.0 to 1f, 85.0 to 1f)) {
            data.updateVoltage(volts, 66.0, 84.0)
            assertEquals(fraction, data.voltageFraction!!, 0f)
            assertEquals(volts, data.voltage.value, 0.0)
        }
    }

    @Test fun absentOrInvalidRangeClearsTheOldArcButKeepsTheReading() {
        for ((low, high) in listOf(0.0 to 0.0, 0.0 to 84.0, 66.0 to 0.0,
            84.0 to 84.0, 85.0 to 84.0, -1.0 to 84.0,
            Double.NaN to 84.0, 66.0 to Double.POSITIVE_INFINITY)) {
            data.updateVoltage(80.0, 66.0, 84.0)
            data.updateVoltage(78.1, low, high)
            assertNull(data.voltageFraction)
            assertEquals(78.1, data.voltage.value, 0.0)
        }
    }

    @Test fun invalidMeasurementNeverDrawsAnArc() {
        for (volts in listOf(0.0, -4.0, Double.NaN, Double.POSITIVE_INFINITY)) {
            data.updateVoltage(volts, 66.0, 84.0)
            assertNull(data.voltageFraction)
        }
    }
}
