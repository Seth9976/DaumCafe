package com.squareup.moshi;

import java.lang.reflect.Method;

public final class l extends n {
    public final Method a;
    public final Class b;
    public final int c;

    public l(Method method0, Class class0, int v) {
        super();
        this.a = method0;
        this.b = class0;
        this.c = v;
    }

    @Override  // com.squareup.moshi.n
    public Object newInstance() {
        return this.a.invoke(null, this.b, this.c);
    }

    @Override
    public String toString() {
        return this.b.getName();
    }
}

