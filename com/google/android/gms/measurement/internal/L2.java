package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.Intent;
import u4.s;

public final class l2 {
    public final k2 a;

    public l2(k2 k20) {
        super();
        s.checkNotNull(k20);
        this.a = k20;
    }

    public final void zza(Context context0, Intent intent0) {
        P1 p10 = D2.zza(context0, null, null).zzj();
        if(intent0 == null) {
            p10.zzu().zza("Receiver called with null intent");
            return;
        }
        String s = intent0.getAction();
        p10.zzp().zza("Local receiver got", s);
        if("com.google.android.gms.measurement.UPLOAD".equals(s)) {
            Intent intent1 = new Intent().setClassName(context0, "com.google.android.gms.measurement.AppMeasurementService");
            intent1.setAction("com.google.android.gms.measurement.UPLOAD");
            p10.zzp().zza("Starting wakeful intent.");
            this.a.doStartService(context0, intent1);
            return;
        }
        if("com.android.vending.INSTALL_REFERRER".equals(s)) {
            p10.zzu().zza("Install Referrer Broadcasts are deprecated");
        }
    }
}

