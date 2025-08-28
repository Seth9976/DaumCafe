package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import u4.s;

public final class z4 implements Runnable {
    public final zzo b;
    public final s4 c;

    public z4(s4 s40, zzo zzo0) {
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
            s40.zzj().zzg().zza("Discarding data. Failed to send app launch");
            return;
        }
        try {
            s.checkNotNull(zzo0);
            i10.zzc(zzo0);
            s40.zzh().zzac();
            s40.c(i10, null, zzo0);
            s40.i();
        }
        catch(RemoteException remoteException0) {
            s40.zzj().zzg().zza("Failed to send app launch to the service", remoteException0);
        }
    }
}

