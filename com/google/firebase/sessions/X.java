package com.google.firebase.sessions;

import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class x implements i {
    public final SessionDatastoreImpl b;

    public x(SessionDatastoreImpl sessionDatastoreImpl0) {
        super();
        this.b = sessionDatastoreImpl0;
    }

    public final Object emit(p p0, d d0) {
        this.b.c.set(p0);
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((p)object0), d0);
    }
}

