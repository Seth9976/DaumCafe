package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import u4.s;

public final class y4 implements Runnable {
    public final zzo b;
    public final s4 c;

    public y4(s4 s40, zzo zzo0) {
        super();
        this.b = zzo0;
        this.c = s40;
    }

    @Override
    public final void run() {
        zzo zzo0 = this.b;
        s4 s40 = this.c;
        I1 i10 = s40.d;
        if(i10 == null) {
            s40.zzj().zzg().zza("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            s.checkNotNull(zzo0);
            i10.zzd(zzo0);
        }
        catch(RemoteException remoteException0) {
            s40.zzj().zzg().zza("Failed to reset data on the service: remote exception", remoteException0);
        }
        s40.i();
    }
}

