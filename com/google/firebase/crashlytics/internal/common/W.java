package com.google.firebase.crashlytics.internal.common;

import N4.i;
import N4.j;

public final class w implements i {
    public final j b;
    public final B c;

    public w(B b0, j j0) {
        super();
        this.c = b0;
        this.b = j0;
    }

    public j then(Boolean boolean0) {
        v v0 = new v(this, boolean0);
        return this.c.e.submitTask(v0);
    }

    @Override  // N4.i
    public j then(Object object0) {
        return this.then(((Boolean)object0));
    }
}

