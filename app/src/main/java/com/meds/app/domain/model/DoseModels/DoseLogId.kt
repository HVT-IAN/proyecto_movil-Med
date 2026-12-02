package com.meds.app.domain.model

fun doseLogId(scheduleId: String, dateKey: String, time: String): String {
    return "${scheduleId}_${dateKey}_${time.replace(":", "")}"
}
