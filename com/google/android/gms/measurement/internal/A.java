package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.z0;

public final class a implements j3 {
    public final z0 a;
    public final AppMeasurementDynamiteService b;

    public a(AppMeasurementDynamiteService appMeasurementDynamiteService0, z0 z00) {
        super();
        this.b = appMeasurementDynamiteService0;
        this.a = z00;
    }

    @Override  // com.google.android.gms.measurement.internal.j3
    public final void onEvent(String s, String s1, Bundle bundle0, long v) {
        try {
            this.a.zza(s, s1, bundle0, v);
        }
        catch(RemoteException remoteException0) {
            D2 d20 = this.b.a;
            if(d20 != null) {
                d20.zzj().zzu().zza("Event listener threw exception", remoteException0);
            }
        }
    }
}

