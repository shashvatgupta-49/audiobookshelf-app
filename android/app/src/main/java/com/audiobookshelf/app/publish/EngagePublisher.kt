package com.audiobookshelf.app.publish

import android.content.Context
import androidx.work.*
import java.util.concurrent.TimeUnit

object EngagePublisher {

    fun publishPeriodically(context: Context) {
        val workRequest = PeriodicWorkRequestBuilder<EngageWorker>(24, TimeUnit.HOURS)
            .setInputData(workDataOf("PUBLISH_TYPE" to "ALL"))
            .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 1, TimeUnit.HOURS)
            .build()
        
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "EngagePeriodic",
            ExistingPeriodicWorkPolicy.KEEP,
            workRequest
        )
    }

    fun publishOneTime(context: Context, type: String) {
        val workRequest = OneTimeWorkRequestBuilder<EngageWorker>()
            .setInputData(workDataOf("PUBLISH_TYPE" to type))
            .build()
        
        WorkManager.getInstance(context).enqueueUniqueWork(
            "EngageOneTime_${type}",
            ExistingWorkPolicy.REPLACE,
            workRequest
        )
    }
}
