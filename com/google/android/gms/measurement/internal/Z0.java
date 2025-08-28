package com.google.android.gms.measurement.internal;

import androidx.collection.f;
import u4.s;

public final class z0 implements Runnable {
    public final String b;
    public final long c;
    public final x d;

    public z0(x x0, String s, long v) {
        super();
        this.b = s;
        this.c = v;
        this.d = x0;
    }

    @Override
    public final void run() {
        x x0 = this.d;
        x0.zzt();
        String s = this.b;
        s.checkNotEmpty(s);
        f f0 = x0.c;
        Integer integer0 = (Integer)f0.get(s);
        if(integer0 == null) {
            x0.zzj().zzg().zza("Call to endAdUnitExposure for unknown ad unit id", s);
        }
        else {
            k4 k40 = x0.zzn().zza(false);
            int v = (int)integer0;
            if(v - 1 != 0) {
                f0.put(s, ((int)(v - 1)));
                return;
            }
            f0.remove(s);
            f f1 = x0.b;
            Long long0 = (Long)f1.get(s);
            long v1 = this.c;
            if(long0 == null) {
                x0.zzj().zzg().zza("First ad unit exposure time was never set");
            }
            else {
                f1.remove(s);
                x0.b(s, v1 - ((long)long0), k40);
            }
            if(f0.isEmpty()) {
                long v2 = x0.d;
                if(v2 == 0L) {
                    x0.zzj().zzg().zza("First ad exposure time was never set");
                    return;
                }
                x0.a(v1 - v2, k40);
                x0.d = 0L;
            }
        }
    }
}

