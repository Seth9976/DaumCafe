package com.google.android.gms.measurement.internal;

import java.util.HashMap;
import java.util.concurrent.Callable;

public final class p2 implements Callable {
    public final n2 b;
    public final String c;

    public p2(n2 n20, String s) {
        super();
        this.b = n20;
        this.c = s;
    }

    @Override
    public final Object call() {
        Z1 z10 = this.b.zzh().zzd(this.c);
        Object object0 = new HashMap();
        ((HashMap)object0).put("platform", "android");
        ((HashMap)object0).put("package_name", this.c);
        ((HashMap)object0).put("gmp_version", 84002L);
        if(z10 != null) {
            String s = z10.zzaa();
            if(s != null) {
                ((HashMap)object0).put("app_version", s);
            }
            ((HashMap)object0).put("app_version_int", z10.zzc());
            ((HashMap)object0).put("dynamite_version", z10.zzm());
        }
        return object0;
    }
}

