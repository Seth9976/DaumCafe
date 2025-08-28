package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;
import u4.s;

public final class x4 implements Runnable {
    public final AtomicReference b;
    public final zzo c;
    public final s4 d;

    public x4(s4 s40, AtomicReference atomicReference0, zzo zzo0) {
        super();
        this.b = atomicReference0;
        this.c = zzo0;
        this.d = s40;
    }

    @Override
    public final void run() {
        AtomicReference atomicReference0 = this.b;
        __monitor_enter(atomicReference0);
        try {
            if(this.d.zzk().h().zzh()) {
                s4 s40 = this.d;
                I1 i10 = s40.d;
                if(i10 != null) {
                    s.checkNotNull(this.c);
                    String s = i10.zzb(this.c);
                    this.b.set(s);
                    String s1 = (String)this.b.get();
                    if(s1 != null) {
                        this.d.zzm().i(s1);
                        this.d.zzk().zze.zza(s1);
                    }
                    this.d.i();
                    goto label_26;
                }
                s40.zzj().zzg().zza("Failed to get app instance id");
                goto label_16;
            }
            goto label_19;
        }
        catch(RemoteException remoteException0) {
            goto label_25;
        }
        catch(Throwable throwable0) {
            goto label_30;
        }
        try {
        label_16:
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
            label_19:
                this.d.zzj().zzv().zza("Analytics storage consent denied; will not get app instance id");
                this.d.zzm().i(null);
                this.d.zzk().zze.zza(null);
                this.b.set(null);
                goto label_32;
            }
            catch(RemoteException remoteException0) {
            label_25:
                this.d.zzj().zzg().zza("Failed to get app instance id", remoteException0);
            }
        }
        catch(Throwable throwable0) {
            goto label_30;
        }
        try {
        label_26:
            this.b.notify();
        }
        catch(Throwable throwable1) {
            __monitor_exit(atomicReference0);
            throw throwable1;
        }
        __monitor_exit(atomicReference0);
        return;
        try {
        label_30:
            this.b.notify();
            throw throwable0;
        label_32:
            this.b.notify();
        }
        catch(Throwable throwable1) {
            __monitor_exit(atomicReference0);
            throw throwable1;
        }
        __monitor_exit(atomicReference0);
    }
}

