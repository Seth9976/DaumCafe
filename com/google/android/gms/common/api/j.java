package com.google.android.gms.common.api;

import u4.s;

public final class j {
    public final a a;
    public final i b;
    public final String c;

    public j(String s, a a0, i i0) {
        super();
        s.checkNotNull(a0, "Cannot construct an Api with a null ClientBuilder");
        s.checkNotNull(i0, "Cannot construct an Api with a null ClientKey");
        this.c = s;
        this.a = a0;
        this.b = i0;
    }

    public final a zaa() {
        return this.a;
    }

    public final c zab() {
        return this.b;
    }

    public final g zac() {
        return this.a;
    }

    public final String zad() {
        return this.c;
    }
}

