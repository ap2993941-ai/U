package com.disciplinedminds.timer.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.disciplinedminds.applist.service.AppBlockService
import com.disciplinedminds.pref.PreferenceDataHelper
import com.disciplinedminds.timer.service.TimerService
import com.disciplinedminds.ui.schedule.ScheduleAlarms

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val helper = PreferenceDataHelper.getInstance(context)
            ScheduleAlarms.rescheduleAll(context)
            if (helper.isTimerActive()) {
                val remainingTime = helper.getRemainingTimerTime()
                if (remainingTime > 0) {
                    val timerIntent = Intent(context, TimerService::class.java).apply {
                        action = TimerService.ACTION_START_TIMER
                        putExtra(TimerService.EXTRA_TIMER_DURATION, (remainingTime / 60000).toInt() + 1)
                    }
                    context.startForegroundService(timerIntent)
                    context.startForegroundService(Intent(context, AppBlockService::class.java))
                } else {
                    helper.setTimerActive(false)
                    helper.setTimerBlockingEnabled(false)
                }
            }
            if (helper.isStudyMode()) {
                context.startForegroundService(Intent(context, AppBlockService::class.java))
            }
        }
    }
}
