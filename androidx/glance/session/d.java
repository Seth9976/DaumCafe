package androidx.glance.session;

import U7.a;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build.VERSION;
import android.os.PowerManager;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class d extends BroadcastReceiver {
    public static final int $stable;
    public static final c Companion;
    public final a a;
    public static final List b;
    public static final IntentFilter c;

    static {
        d.Companion = new c(null);
        List list0 = h0.listOf(new String[]{"android.os.action.DEVICE_IDLE_MODE_CHANGED", "android.os.action.LIGHT_DEVICE_IDLE_MODE_CHANGED", "android.os.action.LOW_POWER_STANDBY_ENABLED_CHANGED"});
        d.b = list0;
        IntentFilter intentFilter0 = new IntentFilter();
        for(Object object0: list0) {
            intentFilter0.addAction(((String)object0));
        }
        d.c = intentFilter0;
    }

    public d(a a0) {
        super();
        this.a = a0;
    }

    public static final List access$getEvents$cp() {
        return d.b;
    }

    public static final IntentFilter access$getFilter$cp() {
        return d.c;
    }

    public final void checkIdleStatus$glance_release(Context context0) {
        int v = Build.VERSION.SDK_INT;
        Object object0 = context0.getSystemService("power");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.os.PowerManager");
        boolean z = androidx.glance.session.a.INSTANCE.isIdle(((PowerManager)object0));
        if(v >= 33) {
            z = z || b.INSTANCE.isLightIdleOrLowPowerStandby(((PowerManager)object0));
        }
        if(z) {
            this.a.invoke();
        }
    }

    public final a getOnIdle() {
        return this.a;
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        String s = intent0.getAction();
        if(s0.contains(d.b, s)) {
            this.checkIdleStatus$glance_release(context0);
        }
    }
}

