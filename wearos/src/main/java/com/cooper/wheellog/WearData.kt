// Modified for WheelLog Wear OS Mod, 2026-12-25. See CHANGELOG.md.
package com.cooper.wheellog

import com.wheellog.shared.SmartDouble

class WearData {
    var speed: SmartDouble = SmartDouble()
    var voltage: SmartDouble = SmartDouble()
    var voltageFraction: Float? = null
        private set

    fun updateVoltage(volts: Double, low: Double, high: Double) {
        voltage.value = volts
        // Every packet replaces the scale. Never carry the previous wheel's range forward.
        voltageFraction = if (volts.isFinite() && volts > 0.0 &&
            low.isFinite() && high.isFinite() && low > 0.0 && high > low
        ) {
            ((volts - low) / (high - low)).coerceIn(0.0, 1.0).toFloat()
        } else null
    }

    var current: SmartDouble = SmartDouble()
    var pwm: SmartDouble = SmartDouble()
    var temperature: SmartDouble = SmartDouble()
    var power: SmartDouble = SmartDouble()
    var distance: Double = 0.0
    var battery: Int = 0
    var batteryLowest: Int = 0
    var mainUnit: String = "kmh"
    var currentOnDial: Boolean = false
    var alarmSpeed: Boolean = false
    var alarmTemp: Boolean = false
    var alarmCurrent: Boolean = false
    var timeStamp: Long = -1
    var timeString: String = ""
    var alarmFactor1: Int = 80
    var alarmFactor2: Int = 90
}