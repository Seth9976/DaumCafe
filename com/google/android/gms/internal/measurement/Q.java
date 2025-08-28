package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;

public class q implements l, r {
    public final HashMap b;

    public q() {
        super();
        this.b = new HashMap();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof q ? this.b.equals(((q)object0).b) : false;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("{");
        HashMap hashMap0 = this.b;
        if(!hashMap0.isEmpty()) {
            for(Object object0: hashMap0.keySet()) {
                stringBuilder0.append(String.format("%s: %s,", ((String)object0), hashMap0.get(((String)object0))));
            }
            stringBuilder0.deleteCharAt(stringBuilder0.lastIndexOf(","));
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.android.gms.internal.measurement.l
    public final r zza(String s) {
        return this.b.containsKey(s) ? ((r)this.b.get(s)) : r.zzc;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public r zza(String s, V2 v20, List list0) {
        return "toString".equals(s) ? new t(this.toString()) : o.zza(this, new t(s), v20, list0);
    }

    public final List zza() {
        return new ArrayList(this.b.keySet());
    }

    @Override  // com.google.android.gms.internal.measurement.l
    public final void zza(String s, r r0) {
        HashMap hashMap0 = this.b;
        if(r0 == null) {
            hashMap0.remove(s);
            return;
        }
        hashMap0.put(s, r0);
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final r zzc() {
        r r0 = new q();
        for(Object object0: this.b.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            Object object1 = map$Entry0.getValue();
            HashMap hashMap0 = r0.b;
            if(object1 instanceof l) {
                hashMap0.put(((String)map$Entry0.getKey()), ((r)map$Entry0.getValue()));
            }
            else {
                hashMap0.put(((String)map$Entry0.getKey()), ((r)map$Entry0.getValue()).zzc());
            }
        }
        return r0;
    }

    @Override  // com.google.android.gms.internal.measurement.l
    public final boolean zzc(String s) {
        return this.b.containsKey(s);
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Boolean zzd() {
        return true;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Double zze() {
        return NaN;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final String zzf() {
        return "[object Object]";
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Iterator zzh() {
        return o.zza(this.b);
    }
}

