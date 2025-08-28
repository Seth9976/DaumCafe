package com.google.android.gms.internal.measurement;

import com.google.android.gms.measurement.internal.s2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class d7 extends m {
    public final boolean d;
    public final boolean e;
    public final b7 f;

    public d7(b7 b70, boolean z, boolean z1) {
        this.f = b70;
        super("log");
        this.d = z;
        this.e = z1;
    }

    @Override  // com.google.android.gms.internal.measurement.m
    public final r zza(V2 v20, List list0) {
        w2.zzb("log", 1, list0);
        b7 b70 = this.f;
        if(list0.size() == 1) {
            String s = v20.zza(((r)list0.get(0))).zzf();
            List list1 = Collections.emptyList();
            ((s2)b70.d).zza(zzs.zzc, s, list1, this.d, this.e);
            return r.zzc;
        }
        zzs zzs0 = zzs.zza(w2.zzb(((double)v20.zza(((r)list0.get(0))).zze())));
        String s1 = v20.zza(((r)list0.get(1))).zzf();
        if(list0.size() == 2) {
            List list2 = Collections.emptyList();
            ((s2)b70.d).zza(zzs0, s1, list2, this.d, this.e);
            return r.zzc;
        }
        ArrayList arrayList0 = new ArrayList();
        for(int v = 2; v < Math.min(list0.size(), 5); ++v) {
            arrayList0.add(v20.zza(((r)list0.get(v))).zzf());
        }
        ((s2)b70.d).zza(zzs0, s1, arrayList0, this.d, this.e);
        return r.zzc;
    }
}

