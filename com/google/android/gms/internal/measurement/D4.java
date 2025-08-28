package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class d4 extends f4 {
    public static final Class c;

    static {
        d4.c = Collections.unmodifiableList(Collections.emptyList()).getClass();
    }

    @Override  // com.google.android.gms.internal.measurement.f4
    public final List a(Object object0, long v) {
        return d4.d(10, v, object0);
    }

    @Override  // com.google.android.gms.internal.measurement.f4
    public final void b(long v, Object object0, Object object1) {
        List list0 = (List)i5.r(object1, v);
        List list1 = d4.d(list0.size(), v, object0);
        int v1 = list1.size();
        if(v1 > 0 && list0.size() > 0) {
            list1.addAll(list0);
        }
        if(v1 > 0) {
            list0 = list1;
        }
        i5.c(v, object0, list0);
    }

    @Override  // com.google.android.gms.internal.measurement.f4
    public final void c(Object object0, long v) {
        List list1;
        List list0 = (List)i5.r(object0, v);
        if(list0 instanceof b4) {
            list1 = ((b4)list0).h_();
        }
        else {
            Class class0 = list0.getClass();
            if(d4.c.isAssignableFrom(class0)) {
                return;
            }
            if(list0 instanceof D4 && list0 instanceof Y3) {
                if(((Y3)list0).zzc()) {
                    ((f3)(((Y3)list0))).i_();
                }
                return;
            }
            list1 = Collections.unmodifiableList(list0);
        }
        i5.c(v, object0, list1);
    }

    public static List d(int v, long v1, Object object0) {
        ArrayList arrayList0;
        List list0 = (List)i5.r(object0, v1);
        if(list0.isEmpty()) {
            if(list0 instanceof b4) {
                list0 = new c4(v);
            }
            else if(!(list0 instanceof D4) || !(list0 instanceof Y3)) {
                list0 = new ArrayList(v);
            }
            else {
                list0 = ((Y3)list0).zza(v);
            }
            i5.c(v1, object0, list0);
            return list0;
        }
        Class class0 = list0.getClass();
        if(d4.c.isAssignableFrom(class0)) {
            arrayList0 = new ArrayList(list0.size() + v);
            arrayList0.addAll(list0);
            i5.c(v1, object0, arrayList0);
            return arrayList0;
        }
        if(list0 instanceof a5) {
            arrayList0 = new c4(list0.size() + v);
            ((c4)arrayList0).addAll(((a5)list0));
            i5.c(v1, object0, arrayList0);
            return arrayList0;
        }
        if(list0 instanceof D4 && list0 instanceof Y3 && !((Y3)list0).zzc()) {
            list0 = ((Y3)list0).zza(list0.size() + v);
            i5.c(v1, object0, list0);
        }
        return list0;
    }
}

