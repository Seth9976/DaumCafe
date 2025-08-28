package l1;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager.WakeLock;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;

public abstract class a extends BroadcastReceiver {
    public static final SparseArray b;
    public static int c;

    static {
        a.b = new SparseArray();
        a.c = 1;
    }

    public a() {
        super();
    }

    public static boolean completeWakefulIntent(Intent intent0) {
        int v = intent0.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if(v == 0) {
            return false;
        }
        SparseArray sparseArray0 = a.b;
        __monitor_enter(sparseArray0);
        try {
            PowerManager.WakeLock powerManager$WakeLock0 = (PowerManager.WakeLock)sparseArray0.get(v);
            if(powerManager$WakeLock0 != null) {
                powerManager$WakeLock0.release();
                sparseArray0.remove(v);
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(sparseArray0);
            throw throwable0;
        }
    label_9:
        __monitor_exit(sparseArray0);
        return true;
        try {
        label_11:
            Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(sparseArray0);
            throw throwable0;
        }
        __monitor_exit(sparseArray0);
        return true;
    }

    public static ComponentName startWakefulService(Context context0, Intent intent0) {
        ComponentName componentName0;
        SparseArray sparseArray0 = a.b;
        __monitor_enter(sparseArray0);
        try {
            int v = a.c;
            a.c = v + 1;
            if(v + 1 <= 0) {
                a.c = 1;
            }
            intent0.putExtra("androidx.contentpager.content.wakelockid", v);
            componentName0 = context0.startService(intent0);
            if(componentName0 != null) {
                PowerManager.WakeLock powerManager$WakeLock0 = ((PowerManager)context0.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + componentName0.flattenToShortString());
                powerManager$WakeLock0.setReferenceCounted(false);
                powerManager$WakeLock0.acquire(60000L);
                sparseArray0.put(v, powerManager$WakeLock0);
                goto label_17;
            }
            goto label_19;
        }
        catch(Throwable throwable0) {
            __monitor_exit(sparseArray0);
            throw throwable0;
        }
    label_17:
        __monitor_exit(sparseArray0);
        return componentName0;
    label_19:
        __monitor_exit(sparseArray0);
        return null;
    }
}

