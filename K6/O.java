package k6;

import Bd.g;
import L5.t;
import M4.a;
import N4.j;
import N4.m;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import androidx.privacysandbox.ads.adservices.adid.b;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

public final class o {
    public final Context a;
    public final Executor b;
    public static final Object c;
    public static T d;

    static {
        o.c = new Object();
    }

    public o(Context context0) {
        super();
        this.a = context0;
        this.b = new b(0);
    }

    public o(Context context0, ExecutorService executorService0) {
        super();
        this.a = context0;
        this.b = executorService0;
    }

    public static j a(Context context0, Intent intent0, boolean z) {
        T t0;
        if(Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        Object object0 = o.c;
        __monitor_enter(object0);
        try {
            if(o.d == null) {
                o.d = new T(context0);
            }
            t0 = o.d;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        if(z) {
            if(C.a().c(context0)) {
                Object object1 = O.b;
                __monitor_enter(object1);
                try {
                    if(O.c == null) {
                        a a0 = new a(context0, 1, "wake:com.google.firebase.iid.WakeLockHolder");
                        O.c = a0;
                        a0.setReferenceCounted(true);
                    }
                    boolean z1 = intent0.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    intent0.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                    if(!z1) {
                        O.c.acquire(O.a);
                    }
                    t0.b(intent0).addOnCompleteListener(new g(intent0, 27));
                }
                catch(Throwable throwable1) {
                    __monitor_exit(object1);
                    throw throwable1;
                }
                __monitor_exit(object1);
                return m.forResult(-1);
            }
            t0.b(intent0);
            return m.forResult(-1);
        }
        return t0.b(intent0).continueWith(new b(0), new androidx.glance.session.m(14));
    }

    public j process(Intent intent0) {
        String s = intent0.getStringExtra("gcm.rawData64");
        if(s != null) {
            intent0.putExtra("rawData", Base64.decode(s, 0));
            intent0.removeExtra("gcm.rawData64");
        }
        return this.startMessagingService(this.a, intent0);
    }

    public static void reset() {
        __monitor_enter(o.c);
        o.d = null;
        __monitor_exit(o.c);
    }

    public static void setServiceConnection(T t0) {
        __monitor_enter(o.c);
        o.d = t0;
        __monitor_exit(o.c);
    }

    @SuppressLint({"InlinedApi"})
    public j startMessagingService(Context context0, Intent intent0) {
        boolean z = false;
        boolean z1 = context0.getApplicationInfo().targetSdkVersion >= 26;
        if((intent0.getFlags() & 0x10000000) != 0) {
            z = true;
        }
        if(z1 && !z) {
            return o.a(context0, intent0, false);
        }
        t t0 = new t(5, context0, intent0);
        j j0 = m.call(this.b, t0);
        n n0 = new n(context0, intent0, z);
        return j0.continueWithTask(this.b, n0);
    }
}

