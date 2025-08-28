package com.google.android.gms.internal.measurement;

import java.util.Comparator;

public final class l3 implements Comparator {
    @Override
    public final int compare(Object object0, Object object1) {
        p3 p30 = (p3)((zzhu)object0).iterator();
        p3 p31 = (p3)((zzhu)object1).iterator();
        while(((m3)p30).hasNext() && ((m3)p31).hasNext()) {
            int v = zzhu.zza(((m3)p30).zza()).compareTo(zzhu.zza(((m3)p31).zza()));
            if(v != 0) {
                return v;
            }
            if(false) {
                break;
            }
        }
        return ((zzhu)object0).zzb().compareTo(((zzhu)object1).zzb());
    }
}

