package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class i implements Iterator {
    public int b;
    public final g c;

    public i(g g0) {
        super();
        this.c = g0;
        this.b = 0;
    }

    @Override
    public final boolean hasNext() {
        return this.b < this.c.zzb();
    }

    @Override
    public final Object next() {
        g g0 = this.c;
        if(this.b >= g0.zzb()) {
            throw new NoSuchElementException("Out of bounds index: " + this.b);
        }
        int v = this.b;
        this.b = v + 1;
        return g0.zza(v);
    }
}

