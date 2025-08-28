package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.Q;
import androidx.work.z;

public class RescheduleReceiver extends BroadcastReceiver {
    public static final String a;

    static {
        RescheduleReceiver.a = z.tagWithPrefix("RescheduleReceiver");
    }

    public RescheduleReceiver() {
        super();
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        z z0 = z.get();
        String s = RescheduleReceiver.a;
        z0.debug(s, "Received intent " + intent0);
        try {
            Q.getInstance(context0).setReschedulePendingResult(this.goAsync());
        }
        catch(IllegalStateException illegalStateException0) {
            z.get().error(s, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", illegalStateException0);
        }
    }
}

