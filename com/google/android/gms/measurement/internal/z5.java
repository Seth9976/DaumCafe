package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

public final class z5 implements G5 {
    public final s5 a;

    public z5(s5 s50) {
        super();
        this.a = s50;
    }

    @Override  // com.google.android.gms.measurement.internal.G5
    public final void zza(String s, String s1, Bundle bundle0) {
        boolean z = TextUtils.isEmpty(s);
        s5 s50 = this.a;
        if(z) {
            D2 d20 = s50.l;
            if(d20 != null) {
                d20.zzj().zzg().zza("AppId not known when logging event", s1);
            }
        }
        else {
            s50.zzl().zzb(new y5(this, s, s1, bundle0));
        }
    }
}

