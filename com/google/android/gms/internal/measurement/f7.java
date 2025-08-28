package com.google.android.gms.internal.measurement;

import java.util.List;

public final class f7 extends m {
    public final b d;

    public f7(b b0) {
        super("internal.registerCallback");
        this.d = b0;
    }

    @Override  // com.google.android.gms.internal.measurement.m
    public final r zza(V2 v20, List list0) {
        w2.zza(this.b, 3, list0);
        String s = v20.zza(((r)list0.get(0))).zzf();
        r r0 = v20.zza(((r)list0.get(1)));
        if(!(r0 instanceof s)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        r r1 = v20.zza(((r)list0.get(2)));
        if(!(r1 instanceof q)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        if(!((q)r1).zzc("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        String s1 = ((q)r1).zza("type").zzf();
        int v = ((q)r1).zzc("priority") ? w2.zzb(((double)((q)r1).zza("priority").zze())) : 1000;
        this.d.zza(s, v, ((s)r0), s1);
        return r.zzc;
    }
}

