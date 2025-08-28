package com.google.android.gms.internal.measurement;

import com.google.common.base.z;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;

public final class n4 implements o4 {
    @Override  // com.google.android.gms.internal.measurement.o4
    public final int zza(int v, Object object0, Object object1) {
        z.y(object1);
        if(((zzkl)object0).isEmpty()) {
            return 0;
        }
        Iterator iterator0 = ((zzkl)object0).entrySet().iterator();
        if(!iterator0.hasNext()) {
            return 0;
        }
        Object object2 = iterator0.next();
        ((Map.Entry)object2).getKey();
        ((Map.Entry)object2).getValue();
        throw new NoSuchMethodError();
    }

    @Override  // com.google.android.gms.internal.measurement.o4
    public final m4 zza(Object object0) {
        z.y(object0);
        throw new NoSuchMethodError();
    }

    @Override  // com.google.android.gms.internal.measurement.o4
    public final Object zza(Object object0, Object object1) {
        Object object2 = (zzkl)object0;
        if(!((zzkl)object1).isEmpty()) {
            if(!((zzkl)object2).zzd()) {
                object2 = ((zzkl)object2).zzb();
            }
            ((zzkl)object2).zza(((zzkl)object1));
        }
        return object2;
    }

    @Override  // com.google.android.gms.internal.measurement.o4
    public final Object zzb(Object object0) {
        return zzkl.zza().zzb();
    }

    @Override  // com.google.android.gms.internal.measurement.o4
    public final Object zzc(Object object0) {
        ((zzkl)object0).zzc();
        return object0;
    }

    @Override  // com.google.android.gms.internal.measurement.o4
    public final Map zzd(Object object0) [...] // Inlined contents

    @Override  // com.google.android.gms.internal.measurement.o4
    public final Map zze(Object object0) [...] // Inlined contents

    @Override  // com.google.android.gms.internal.measurement.o4
    public final boolean zzf(Object object0) {
        return !((zzkl)object0).zzd();
    }
}

