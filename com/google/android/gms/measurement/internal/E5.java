package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.A6;

public final class e5 implements Runnable {
    public final f5 b;

    public e5(f5 f50) {
        super();
        this.b = f50;
    }

    @Override
    public final void run() {
        f5 f50 = this.b;
        ((b5)f50.d.b).zzt();
        b5 b50 = (b5)f50.d.b;
        b50.zzj().zzc().zza("Application going to the background");
        b50.zzk().zzn.zza(true);
        b50.zzt();
        b50.d = true;
        if(!b50.zze().zzv()) {
            b50.f.c.a();
            b50.zza(false, false, f50.c);
        }
        boolean z = A6.zza();
        long v = f50.b;
        if(z && b50.zze().zza(D.zzcd)) {
            b50.zzj().zzn().zza("Application backgrounded at: timestamp_millis", v);
            return;
        }
        b50.zzm().k("auto", "_ab", new Bundle(), v);
    }
}

