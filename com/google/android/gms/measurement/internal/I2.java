package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.measurement.a0;
import com.google.android.gms.internal.measurement.c0;

public final class i2 implements ServiceConnection {
    public final String b;
    public final j2 c;

    public i2(j2 j20, String s) {
        super();
        this.c = j20;
        this.b = s;
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        D2 d20 = this.c.a;
        if(iBinder0 == null) {
            d20.zzj().zzu().zza("Install Referrer connection returned with null binder");
            return;
        }
        try {
            a0 a00 = c0.zza(iBinder0);
            if(a00 == null) {
                d20.zzj().zzu().zza("Install Referrer Service implementation was not found");
                return;
            }
            d20.zzj().zzp().zza("Install Referrer Service connected");
            d20.zzl().zzb(new m2(this, a00, this));
            return;
        }
        catch(RuntimeException runtimeException0) {
        }
        d20.zzj().zzu().zza("Exception occurred while calling Install Referrer API", runtimeException0);
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName0) {
        this.c.a.zzj().zzp().zza("Install Referrer Service disconnected");
    }
}

