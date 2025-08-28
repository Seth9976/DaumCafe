package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.t0;

public final class c5 implements Runnable {
    public final t0 b;
    public final String c;
    public final String d;
    public final AppMeasurementDynamiteService e;

    public c5(AppMeasurementDynamiteService appMeasurementDynamiteService0, t0 t00, String s, String s1) {
        super();
        this.b = t00;
        this.c = s;
        this.d = s1;
        this.e = appMeasurementDynamiteService0;
    }

    @Override
    public final void run() {
        s4 s40 = this.e.a.zzr();
        s40.zzt();
        s40.zzu();
        zzo zzo0 = s40.j(false);
        s40.e(new K4(s40, this.c, this.d, zzo0, this.b));
    }
}

