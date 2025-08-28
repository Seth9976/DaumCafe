package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

public final class s extends m {
    public final ArrayList d;
    public final ArrayList e;
    public final V2 f;

    public s(s s0) {
        super(s0.b);
        ArrayList arrayList0 = new ArrayList(s0.d.size());
        this.d = arrayList0;
        arrayList0.addAll(s0.d);
        ArrayList arrayList1 = new ArrayList(s0.e.size());
        this.e = arrayList1;
        arrayList1.addAll(s0.e);
        this.f = s0.f;
    }

    public s(String s, List list0, List list1, V2 v20) {
        super(s);
        this.d = new ArrayList();
        this.f = v20;
        if(!list0.isEmpty()) {
            for(Object object0: list0) {
                String s1 = ((r)object0).zzf();
                this.d.add(s1);
            }
        }
        this.e = new ArrayList(list1);
    }

    @Override  // com.google.android.gms.internal.measurement.m
    public final r zza(V2 v20, List list0) {
        V2 v21 = this.f.zza();
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.d;
            if(v >= arrayList0.size()) {
                break;
            }
            if(v < list0.size()) {
                v21.zza(((String)arrayList0.get(v)), v20.zza(((r)list0.get(v))));
            }
            else {
                v21.zza(((String)arrayList0.get(v)), r.zzc);
            }
        }
        for(Object object0: this.e) {
            r r0 = (r)object0;
            r r1 = v21.zza(r0);
            if(r1 instanceof u) {
                r1 = v21.zza(r0);
            }
            if(r1 instanceof k) {
                return ((k)r1).zza();
            }
            if(false) {
                break;
            }
        }
        return r.zzc;
    }

    @Override  // com.google.android.gms.internal.measurement.m
    public final r zzc() {
        return new s(this);
    }
}

