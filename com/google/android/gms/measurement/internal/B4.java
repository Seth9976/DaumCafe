package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.t0;

public final class b4 implements Runnable {
    public final t0 b;
    public final String c;
    public final String d;
    public final boolean e;
    public final AppMeasurementDynamiteService f;

    public b4(AppMeasurementDynamiteService appMeasurementDynamiteService0, t0 t00, String s, String s1, boolean z) {
        super();
        this.b = t00;
        this.c = s;
        this.d = s1;
        this.e = z;
        this.f = appMeasurementDynamiteService0;
    }

    @Override
    public final void run() {
        s4 s40 = this.f.a.zzr();
        s40.zzt();
        s40.zzu();
        zzo zzo0 = s40.j(false);
        s40.e(new u4(s40, this.c, this.d, zzo0, this.e, this.b));
    }
}

