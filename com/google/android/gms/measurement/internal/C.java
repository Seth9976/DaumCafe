package com.google.android.gms.measurement.internal;

import androidx.collection.f;
import u4.s;

public final class c implements Runnable {
    public final String b;
    public final long c;
    public final x d;

    public c(x x0, String s, long v) {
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
        long v = this.c;
        if(f0.isEmpty()) {
            x0.d = v;
        }
        Integer integer0 = (Integer)f0.get(s);
        if(integer0 != null) {
            f0.put(s, ((int)(((int)integer0) + 1)));
            return;
        }
        if(f0.size() >= 100) {
            x0.zzj().zzu().zza("Too many ads visible");
            return;
        }
        f0.put(s, 1);
        x0.b.put(s, v);
    }
}

