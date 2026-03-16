package com.audiobookshelf.app.publish

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.google.android.engage.service.Intents

class EngageBroadcastReceiver : BroadcastReceiver() {

    companion object {
        private const val TAG = "EngageReceiver"
    }

    override fun onReceive(context: Context?, intent: Intent?) {
        if (intent == null || context == null) return
        Log.d(TAG, "Received intent: ${intent.action}")

        when (intent.action) {
            Intents.ACTION_PUBLISH_RECOMMENDATION -> {
                EngagePublisher.publishOneTime(context, "RECOMMENDATIONS")
            }
            Intents.ACTION_PUBLISH_FEATURED -> {
                // Not requested but good to have if needed
                EngagePublisher.publishOneTime(context, "FEATURED")
            }
            Intents.ACTION_PUBLISH_CONTINUATION -> {
                EngagePublisher.publishOneTime(context, "CONTINUATION")
            }
        }
    }
}
