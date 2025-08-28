package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import u4.s;

public final class w4 implements Runnable {
    public final AtomicReference b;
    public final zzo c;
    public final Bundle d;
    public final s4 e;

    public w4(s4 s40, AtomicReference atomicReference0, zzo zzo0, Bundle bundle0) {
        super();
        this.b = atomicReference0;
        this.c = zzo0;
        this.d = bundle0;
        this.e = s40;
    }

    @Override
    public final void run() {
        I1 i10;
        AtomicReference atomicReference0 = this.b;
        __monitor_enter(atomicReference0);
        try {
            s4 s40 = this.e;
            i10 = s40.d;
            if(i10 == null) {
                s40.zzj().zzg().zza("Failed to get trigger URIs; not connected to service");
                goto label_6;
            }
            goto label_9;
        }
        catch(RemoteException remoteException0) {
            goto label_15;
        }
        catch(Throwable throwable0) {
            goto label_18;
        }
        try {
        label_6:
            this.b.notify();
        }
        catch(Throwable throwable1) {
            __monitor_exit(atomicReference0);
            throw throwable1;
        }
        __monitor_exit(atomicReference0);
        return;
        try {
            try {
            label_9:
                s.checkNotNull(this.c);
                List list0 = i10.zza(this.c, this.d);
                this.b.set(list0);
                this.e.i();
            }
            catch(RemoteException remoteException0) {
            label_15:
                this.e.zzj().zzg().zza("Failed to get trigger URIs; remote exception", remoteException0);
            }
            goto label_20;
        }
        catch(Throwable throwable0) {
            try {
            label_18:
                this.b.notify();
                throw throwable0;
            label_20:
                this.b.notify();
                goto label_25;
            }
            catch(Throwable throwable1) {
            }
        }
        __monitor_exit(atomicReference0);
        throw throwable1;
    label_25:
        __monitor_exit(atomicReference0);
    }
}

