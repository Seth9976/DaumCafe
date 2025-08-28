package com.google.android.datatransport.runtime.dagger.internal;

import h3.a;

public final class c implements b, a {
    public final Object a;
    public static final c b;

    static {
        c.b = new c(null);
    }

    public c(Object object0) {
        super();
        this.a = object0;
    }

    public static b create(Object object0) {
        return new c(e.checkNotNull(object0, "instance cannot be null"));
    }

    public static b createNullable(Object object0) {
        return object0 == null ? c.b : new c(object0);
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b, h3.a
    public Object get() {
        return this.a;
    }
}

