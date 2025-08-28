package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.t0;

public final class a3 implements Runnable {
    public final t0 b;
    public final AppMeasurementDynamiteService c;

    public a3(AppMeasurementDynamiteService appMeasurementDynamiteService0, t0 t00) {
        super();
        this.b = t00;
        this.c = appMeasurementDynamiteService0;
    }

    @Override
    public final void run() {
        this.c.a.zzr().zza(this.b);
    }
}

