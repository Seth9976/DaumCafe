package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.t0;

public final class z2 implements Runnable {
    public final t0 b;
    public final zzbe c;
    public final String d;
    public final AppMeasurementDynamiteService e;

    public z2(AppMeasurementDynamiteService appMeasurementDynamiteService0, t0 t00, zzbe zzbe0, String s) {
        super();
        this.b = t00;
        this.c = zzbe0;
        this.d = s;
        this.e = appMeasurementDynamiteService0;
    }

    @Override
    public final void run() {
        this.e.a.zzr().zza(this.b, this.c, this.d);
    }
}

