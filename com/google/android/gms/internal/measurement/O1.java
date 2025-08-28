package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

public final class o1 {
    public final D a;
    public final V2 b;
    public final V2 c;
    public final z4 d;

    public o1() {
        super();
        D d0 = new D();
        this.a = d0;
        V2 v20 = new V2(null, d0);
        this.c = v20;
        this.b = v20.zza();
        z4 z40 = new z4();
        this.d = z40;
        v20.zzc("require", new i7(z40));
        z40.zza("internal.platform", T0.zza);
        v20.zzc("runtime.counter", new j(0.0));
    }

    public final r zza(V2 v20, m2[] arr_m2) {
        r r0 = r.zzc;
        for(int v = 0; v < arr_m2.length; ++v) {
            r0 = G3.zza(arr_m2[v]);
            w2.zza(this.c);
            if(r0 instanceof u || r0 instanceof s) {
                r0 = this.a.zza(v20, r0);
            }
        }
        return r0;
    }

    public final void zza(String s, Callable callable0) {
        this.d.zza(s, callable0);
    }
}

