package com.google.android.gms.measurement.internal;

import A4.b;
import A4.c;

public final class j2 {
    public final D2 a;

    public j2(s5 s50) {
        super();
        this.a = s50.l;
    }

    public final boolean a() {
        D2 d20;
        try {
            d20 = this.a;
            b b0 = c.packageManager(d20.zza());
            if(b0 == null) {
                d20.zzj().zzp().zza("Failed to get PackageManager for Install Referrer Play Store compatibility check");
                return false;
            }
            return b0.getPackageInfo("com.android.vending", 0x80).versionCode >= 80837300;
        }
        catch(Exception exception0) {
        }
        d20.zzj().zzp().zza("Failed to retrieve Play Store version for Install Referrer", exception0);
        return false;
    }
}

