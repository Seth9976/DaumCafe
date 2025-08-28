package u4;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.internal.common.j;
import java.util.HashMap;
import java.util.concurrent.Executor;

public abstract class l {
    public static final Object a = null;
    public static k0 b = null;
    public static HandlerThread c = null;
    public static boolean d = false;

    static {
        l.a = new Object();
    }

    public l() {
        super();
    }

    public abstract void a(g0 arg1, ServiceConnection arg2, String arg3);

    public abstract boolean b(g0 arg1, ServiceConnection arg2, String arg3, Executor arg4);

    public boolean bindService(ComponentName componentName0, ServiceConnection serviceConnection0, String s) {
        return this.b(new g0(componentName0, 0x1081), serviceConnection0, s, null);
    }

    public boolean bindService(String s, ServiceConnection serviceConnection0, String s1) {
        return this.b(new g0(s, 0x1081, false), serviceConnection0, s1, null);
    }

    public static int getDefaultBindFlags() [...] // Inlined contents

    public static l getInstance(Context context0) {
        Object object0 = l.a;
        __monitor_enter(object0);
        try {
            if(l.b == null) {
                l.b = new k0(context0.getApplicationContext(), (l.d ? l.getOrStartHandlerThread().getLooper() : context0.getMainLooper()));
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return l.b;
    }

    public static HandlerThread getOrStartHandlerThread() {
        HandlerThread handlerThread0;
        Object object0 = l.a;
        __monitor_enter(object0);
        try {
            handlerThread0 = l.c;
            if(handlerThread0 == null) {
                HandlerThread handlerThread1 = new HandlerThread("GoogleApiHandler", 9);
                l.c = handlerThread1;
                handlerThread1.start();
                goto label_11;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_11:
        __monitor_exit(object0);
        return l.c;
    label_13:
        __monitor_exit(object0);
        return handlerThread0;
    }

    public static void setUseHandlerThreadForCallbacks() {
        Object object0 = l.a;
        __monitor_enter(object0);
        try {
            k0 k00 = l.b;
            if(k00 != null && !l.d) {
                Looper looper0 = l.getOrStartHandlerThread().getLooper();
                HashMap hashMap0 = k00.e;
                __monitor_enter(hashMap0);
                try {
                    k00.g = new j(looper0, k00.h);
                }
                catch(Throwable throwable1) {
                    __monitor_exit(hashMap0);
                    throw throwable1;
                }
                __monitor_exit(hashMap0);
            }
            l.d = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public void unbindService(ComponentName componentName0, ServiceConnection serviceConnection0, String s) {
        this.a(new g0(componentName0, 0x1081), serviceConnection0, s);
    }

    public void unbindService(String s, ServiceConnection serviceConnection0, String s1) {
        this.a(new g0(s, 0x1081, false), serviceConnection0, s1);
    }

    public final void zzb(String s, String s1, int v, ServiceConnection serviceConnection0, String s2, boolean z) {
        this.a(new g0(s, s1, v, z), serviceConnection0, s2);
    }
}

