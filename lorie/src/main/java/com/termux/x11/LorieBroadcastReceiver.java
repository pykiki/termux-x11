package com.termux.x11;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class LorieBroadcastReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        MainActivity activity = MainActivity.getInstance();
        if (activity != null) {
            activity.onBroadcastReceive(context, intent);
            return;
        }

        // Nothing to hand it to. Deliberately not killing the process here:
        // that closes the app but leaves it unable to be started again except
        // from the launcher, which is worse than the action being dropped.
        Log.w("LorieBroadcastReceiver", "Got " + intent.getAction() + " but no MainActivity instance in this process");
    }
}
