package org.connecttag.services.scheduler

import android.content.Context
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import androidx.work.ListenableWorker
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
public class TaskScheduler @Inject constructor(private val context: Context) {
    private val workManager: WorkManager = WorkManager.getInstance(context)

    public fun <T : ListenableWorker> schedulePeriodic(
        name: String,
        workerClass: Class<T>,
        repeatInterval: Long,
        timeUnit: TimeUnit = TimeUnit.MINUTES,
        constraints: Constraints = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
    ) {
        val request = PeriodicWorkRequest.Builder(workerClass, repeatInterval, timeUnit)
            .setConstraints(constraints)
            .build()

        workManager.enqueueUniquePeriodicWork(
            name,
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }

    public fun cancelTask(name: String) {
        workManager.cancelUniqueWork(name)
    }
}
