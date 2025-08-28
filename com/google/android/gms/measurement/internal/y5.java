package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import u4.s;
import y4.i;

public final class y5 implements Runnable {
    public final String b;
    public final String c;
    public final Bundle d;
    public final z5 e;

    public y5(z5 z50, String s, String s1, Bundle bundle0) {
        super();
        this.b = s;
        this.c = s1;
        this.d = bundle0;
        this.e = z50;
    }

    @Override
    public final void run() {
        H5 h50 = this.e.a.zzq();
        long v = ((i)this.e.a.zzb()).currentTimeMillis();
        zzbe zzbe0 = (zzbe)s.checkNotNull(h50.i(this.c, this.d, "auto", v, false));
        this.e.a.k(zzbe0, this.b);
    }
}

