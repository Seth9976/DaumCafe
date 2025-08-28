package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

public final class m3 extends n3 {
    public int b;
    public final int c;
    public final zzhu d;

    public m3(zzhu zzhu0) {
        super();
        this.d = zzhu0;
        this.b = 0;
        this.c = zzhu0.zzb();
    }

    @Override
    public final boolean hasNext() {
        return this.b < this.c;
    }

    @Override  // com.google.android.gms.internal.measurement.n3
    public final byte zza() {
        int v = this.b;
        if(v >= this.c) {
            throw new NoSuchElementException();
        }
        this.b = v + 1;
        return this.d.zzb(v);
    }
}

