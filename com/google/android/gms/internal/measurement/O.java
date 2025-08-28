package com.google.android.gms.internal.measurement;

import androidx.compose.ui.contentcapture.a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public abstract class o {
    public static r zza(l l0, r r0, V2 v20, List list0) {
        if(l0.zzc(r0.zzf())) {
            r r1 = l0.zza(r0.zzf());
            if(!(r1 instanceof m)) {
                throw new IllegalArgumentException(a.p(r0.zzf(), " is not a function"));
            }
            return ((m)r1).zza(v20, list0);
        }
        if(!"hasOwnProperty".equals(r0.zzf())) {
            throw new IllegalArgumentException(a.D("Object has no function ", r0.zzf()));
        }
        w2.zza("hasOwnProperty", 1, list0);
        return l0.zzc(v20.zza(((r)list0.get(0))).zzf()) ? r.zzh : r.zzi;
    }

    public static Iterator zza(Map map0) {
        return new n(map0.keySet().iterator());
    }
}

