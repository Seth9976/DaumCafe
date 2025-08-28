package androidx.work.impl.utils;

import W1.i;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.z;

public class ForceStopRunnable.BroadcastReceiver extends BroadcastReceiver {
    public static final String a;

    static {
        ForceStopRunnable.BroadcastReceiver.a = z.tagWithPrefix("ForceStopRunnable$Rcvr");
    }

    public ForceStopRunnable.BroadcastReceiver() {
        super();
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        if(intent0 != null && "ACTION_FORCE_STOP_RESCHEDULE".equals(intent0.getAction())) {
            z.get().verbose(ForceStopRunnable.BroadcastReceiver.a, "Rescheduling alarm that keeps track of force-stops.");
            i.a(context0);
        }
    }
}

