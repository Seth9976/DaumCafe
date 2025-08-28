package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.t0;
import u4.s;

public final class u4 implements Runnable {
    public final String b;
    public final String c;
    public final zzo d;
    public final boolean e;
    public final t0 f;
    public final s4 g;

    public u4(s4 s40, String s, String s1, zzo zzo0, boolean z, t0 t00) {
        super();
        this.b = s;
        this.c = s1;
        this.d = zzo0;
        this.e = z;
        this.f = t00;
        this.g = s40;
    }

    @Override
    public final void run() {
        String s1;
        I1 i10;
        zzo zzo0 = this.d;
        String s = this.b;
        t0 t00 = this.f;
        s4 s40 = this.g;
        Bundle bundle0 = new Bundle();
        try {
            i10 = s40.d;
            s1 = this.c;
            if(i10 == null) {
                s40.zzj().zzg().zza("Failed to get user properties; not connected to service", s, s1);
                goto label_9;
            }
            goto label_11;
        }
        catch(RemoteException remoteException0) {
            goto label_16;
        }
        catch(Throwable throwable0) {
            s40.zzq().zza(t00, bundle0);
            throw throwable0;
        }
    label_9:
        s40.zzq().zza(t00, bundle0);
        return;
        try {
            try {
            label_11:
                s.checkNotNull(zzo0);
                bundle0 = H5.zza(i10.zza(s, s1, this.e, zzo0));
                s40.i();
                goto label_22;
            }
            catch(RemoteException remoteException0) {
            }
        label_16:
            s40.zzj().zzg().zza("Failed to get user properties; remote exception", s, remoteException0);
        }
        catch(Throwable throwable0) {
            s40.zzq().zza(t00, bundle0);
            throw throwable0;
        }
        s40.zzq().zza(t00, bundle0);
        return;
    label_22:
        s40.zzq().zza(t00, bundle0);
    }
}

