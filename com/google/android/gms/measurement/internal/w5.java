package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
import u4.s;

public final class w5 implements Callable {
    public final zzo b;
    public final s5 c;

    public w5(s5 s50, zzo zzo0) {
        super();
        this.b = zzo0;
        this.c = s50;
    }

    @Override
    public final Object call() {
        zzo zzo0 = this.b;
        String s = (String)s.checkNotNull(zzo0.zza);
        s5 s50 = this.c;
        if(s50.y(s).zzh() && f3.zza(zzo0.zzt).zzh()) {
            return s50.b(zzo0).zzy();
        }
        s50.zzj().zzp().zza("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}

