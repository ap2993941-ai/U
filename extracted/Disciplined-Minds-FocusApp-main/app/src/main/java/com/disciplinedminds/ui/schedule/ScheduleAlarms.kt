package com.disciplinedminds.ui.schedule

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.Calendar

/** Schedule alarms, usable from the ViewModel and from receivers. */
object ScheduleAlarms {

    fun rescheduleAll(context: Context) {
        val json = context.getSharedPreferences("schedules", Context.MODE_PRIVATE)
            .getString("schedule_list", null) ?: return
        val type = object : TypeToken<List<Schedule>>() {}.type
        val schedules: List<Schedule> = Gson().fromJson(json, type)
        schedules.filter { it.isEnabled }.forEach { schedule(context, it) }
    }

    fun schedule(context: Context, schedule: Schedule) {
        schedule.daysOfWeek.forEach { day ->
            val start = intent(context, ScheduleReceiver.ACTION_START_TIMER).apply {
                putExtra("schedule_id", schedule.id)
                putExtra("schedule_name", schedule.name)
                putExtra("start_time", schedule.startTime)
                putExtra("end_time", schedule.endTime)
            }
            set(context, nextOccurrence(schedule.startTime, day),
                pending(context, "${schedule.id}_${day}_start", start))
            set(context, nextOccurrence(schedule.endTime, day),
                pending(context, "${schedule.id}_${day}_end",
                    intent(context, ScheduleReceiver.ACTION_STOP_TIMER)))
        }
    }

    fun cancel(context: Context, scheduleId: String) {
        val manager = context.getSystemService(AlarmManager::class.java)
        for (day in 1..7) {
            // The action must match the one used to schedule, or cancel does nothing
            manager.cancel(pending(context, "${scheduleId}_${day}_start",
                intent(context, ScheduleReceiver.ACTION_START_TIMER)))
            manager.cancel(pending(context, "${scheduleId}_${day}_end",
                intent(context, ScheduleReceiver.ACTION_STOP_TIMER)))
        }
    }

    private fun intent(context: Context, action: String) =
        Intent(context, ScheduleReceiver::class.java).setAction(action)

    private fun pending(context: Context, key: String, intent: Intent) =
        PendingIntent.getBroadcast(
            context, key.hashCode(), intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

    private fun set(context: Context, time: Calendar, operation: PendingIntent) {
        val manager = context.getSystemService(AlarmManager::class.java)
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || manager.canScheduleExactAlarms()) {
            manager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, time.timeInMillis, operation)
        } else {
            manager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, time.timeInMillis, operation)
        }
    }

    /** dayOfWeek: 1 = Monday ... 7 = Sunday */
    private fun nextOccurrence(time: String, dayOfWeek: Int): Calendar {
        val (hour, minute) = time.split(":").map { it.toInt() }
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val target = if (dayOfWeek == 7) Calendar.SUNDAY else dayOfWeek + 1
        var days = (target - calendar.get(Calendar.DAY_OF_WEEK) + 7) % 7
        if (days == 0 && calendar.timeInMillis <= System.currentTimeMillis()) days = 7
        calendar.add(Calendar.DAY_OF_YEAR, days)
        return calendar
    }
}
