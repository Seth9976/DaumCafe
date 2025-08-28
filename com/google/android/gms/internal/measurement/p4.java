package com.google.android.gms.internal.measurement;

import java.util.Iterator;

public final class P4 extends V4 {
    public final N4 c;

    public P4(N4 n40) {
        this.c = n40;
        super(n40);
    }

    @Override  // com.google.android.gms.internal.measurement.V4
    public final Iterator iterator() {
        return new O4(this.c);
    }
}

