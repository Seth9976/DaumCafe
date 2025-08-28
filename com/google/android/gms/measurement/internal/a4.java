package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.t0;
import u4.s;

public final class A4 implements Runnable {
    public final zzo b;
    public final t0 c;
    public final s4 d;

    public A4(s4 s40, zzo zzo0, t0 t00) {
        super();
        this.b = zzo0;
        this.c = t00;
        this.d = s40;
    }

    @Override
    public final void run() {
        String s;
        s4 s40;
        t0 t00;
        try {
            zzo zzo0 = this.b;
            t00 = this.c;
            s40 = this.d;
            s = null;
            if(s40.zzk().h().zzh()) {
                I1 i10 = s40.d;
                if(i10 != null) {
                    s.checkNotNull(zzo0);
                    s = i10.zzb(zzo0);
                    if(s != null) {
                        s40.zzm().i(s);
                        s40.zzk().zze.zza(s);
                    }
                    s40.i();
                    goto label_13;
                }
                goto label_15;
            }
            goto label_18;
        }
        catch(RemoteException remoteException0) {
            goto label_23;
        }
        catch(Throwable throwable0) {
            s40.zzq().zza(t00, s);
            throw throwable0;
        }
    label_13:
        s40.zzq().zza(t00, s);
        return;
        try {
        label_15:
            s40.zzj().zzg().zza("Failed to get app instance id");
        }
        catch(RemoteException remoteException0) {
            goto label_23;
        }
        catch(Throwable throwable0) {
            s40.zzq().zza(t00, s);
            throw throwable0;
        }
        s40.zzq().zza(t00, null);
        return;
        try {
            try {
            label_18:
                s40.zzj().zzv().zza("Analytics storage consent denied; will not get app instance id");
                s40.zzm().i(null);
                s40.zzk().zze.zza(null);
                goto label_29;
            }
            catch(RemoteException remoteException0) {
            }
        label_23:
            s40.zzj().zzg().zza("Failed to get app instance id", remoteException0);
        }
        catch(Throwable throwable0) {
            s40.zzq().zza(t00, s);
            throw throwable0;
        }
        s40.zzq().zza(t00, s);
        return;
    label_29:
        s40.zzq().zza(t00, null);
    }
}

