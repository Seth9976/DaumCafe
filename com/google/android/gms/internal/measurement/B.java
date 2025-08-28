package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.TreeMap;

public final class b {
    public final TreeMap a;
    public final TreeMap b;

    public b() {
        super();
        this.a = new TreeMap();
        this.b = new TreeMap();
    }

    public final void zza(V2 v20, d d0) {
        m5 m50 = new m5(d0);
        TreeMap treeMap0 = this.a;
        for(Object object0: treeMap0.keySet()) {
            e e0 = (e)d0.zzb().clone();
            r r0 = ((s)treeMap0.get(((Integer)object0))).zza(v20, Collections.singletonList(m50));
            int v = r0 instanceof j ? w2.zzb(((double)r0.zze())) : -1;
            if(v == -1 || v == 2) {
                d0.zzb(e0);
            }
        }
        TreeMap treeMap1 = this.b;
        for(Object object1: treeMap1.keySet()) {
            r r1 = ((s)treeMap1.get(((Integer)object1))).zza(v20, Collections.singletonList(m50));
            if(r1 instanceof j) {
                r1.zze().doubleValue();
            }
        }
    }

    public final void zza(String s, int v, s s1, String s2) {
        TreeMap treeMap0;
        if("create".equals(s2)) {
            treeMap0 = this.b;
        }
        else if("edit".equals(s2)) {
            treeMap0 = this.a;
        }
        else {
            throw new IllegalStateException("Unknown callback type: " + s2);
        }
        if(treeMap0.containsKey(v)) {
            v = ((int)(((Integer)treeMap0.lastKey()))) + 1;
        }
        treeMap0.put(v, s1);
    }
}

