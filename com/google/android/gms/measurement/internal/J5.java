package com.google.android.gms.measurement.internal;

import u4.s;
import y4.f;
import y4.i;

public final class j5 {
    public final f a;
    public long b;

    public j5(f f0) {
        super();
        s.checkNotNull(f0);
        this.a = f0;
    }

    public final void zza() {
        this.b = 0L;
    }

    public final boolean zza(long v) {
        return Long.compare(this.b, 0L) == 0 ? true : ((i)this.a).elapsedRealtime() - this.b >= 3600000L;
    }

    public final void zzb() {
        this.b = ((i)this.a).elapsedRealtime();
    }
}

