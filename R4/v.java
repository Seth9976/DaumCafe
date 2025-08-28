package r4;

import N4.j;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import z4.b;

public final class v {
    public final Context a;
    public final ScheduledExecutorService b;
    public r c;
    public int d;
    public static v e;

    public v(Context context0, ScheduledExecutorService scheduledExecutorService0) {
        super();
        this.c = new r(this);
        this.d = 1;
        this.b = scheduledExecutorService0;
        this.a = context0.getApplicationContext();
    }

    public final j a(u u0) {
        j j0;
        __monitor_enter(this);
        try {
            if(Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing " + u0.toString());
            }
            if(!this.c.d(u0)) {
                r r0 = new r(this);
                this.c = r0;
                r0.d(u0);
            }
            j0 = u0.b.getTask();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return j0;
    }

    public static v zzb(Context context0) {
        Class class0 = v.class;
        __monitor_enter(class0);
        try {
            if(v.e == null) {
                v.e = new v(context0, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new b("MessengerIpcClient"))));
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return v.e;
    }

    public final j zzc(int v, Bundle bundle0) {
        __monitor_enter(this);
        int v1 = this.d;
        this.d = v1 + 1;
        __monitor_exit(this);
        return this.a(new t(v1, v, bundle0, 0));
    }

    public final j zzd(int v, Bundle bundle0) {
        __monitor_enter(this);
        int v1 = this.d;
        this.d = v1 + 1;
        __monitor_exit(this);
        return this.a(new t(v1, 1, bundle0, 1));
    }
}

