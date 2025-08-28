package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

public final class q0 extends w0 {
    public final AtomicReference a;
    public boolean b;

    public q0() {
        super();
        this.a = new AtomicReference();
    }

    public static Object zza(Bundle bundle0, Class class0) {
        if(bundle0 != null) {
            Object object0 = bundle0.get("r");
            if(object0 != null) {
                try {
                    return class0.cast(object0);
                }
                catch(ClassCastException classCastException0) {
                    Log.w("AM", String.format("Unexpected object type. Expected, Received: %s, %s", class0.getCanonicalName(), object0.getClass().getCanonicalName()), classCastException0);
                    throw classCastException0;
                }
            }
        }
        return null;
    }

    public final Bundle zza(long v) {
        AtomicReference atomicReference0 = this.a;
        __monitor_enter(atomicReference0);
        try {
            if(!this.b) {
                try {
                    this.a.wait(v);
                    goto label_10;
                }
                catch(InterruptedException unused_ex) {
                }
                goto label_5;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(atomicReference0);
            throw throwable0;
        }
    label_5:
        __monitor_exit(atomicReference0);
        return null;
    label_10:
        __monitor_exit(atomicReference0);
        return (Bundle)this.a.get();
    }

    @Override  // com.google.android.gms.internal.measurement.w0
    public final void zza(Bundle bundle0) {
        AtomicReference atomicReference0 = this.a;
        __monitor_enter(atomicReference0);
        try {
            this.a.set(bundle0);
            this.b = true;
            goto label_8;
        }
        catch(Throwable throwable0) {
            try {
                this.a.notify();
                throw throwable0;
            label_8:
                this.a.notify();
                goto label_13;
            }
            catch(Throwable throwable1) {
            }
        }
        __monitor_exit(atomicReference0);
        throw throwable1;
    label_13:
        __monitor_exit(atomicReference0);
    }

    public final Long zzb(long v) {
        return (Long)q0.zza(this.zza(v), Long.class);
    }

    public final String zzc(long v) {
        return (String)q0.zza(this.zza(v), String.class);
    }
}

