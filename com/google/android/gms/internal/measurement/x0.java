package com.google.android.gms.internal.measurement;

import u4.s;

public final class X0 extends D0 {
    public final int f;
    public final E0 g;
    public final H0 h;

    public X0(H0 h00, E0 e00, int v) {
        this.f = v;
        this.g = e00;
        this.h = h00;
        super(h00, true);
    }

    @Override  // com.google.android.gms.internal.measurement.D0
    public final void zza() {
        if(this.f != 0) {
            ((s0)s.checkNotNull(this.h.i)).unregisterOnMeasurementEventListener(this.g);
            return;
        }
        ((s0)s.checkNotNull(this.h.i)).registerOnMeasurementEventListener(this.g);
    }
}

