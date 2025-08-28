package com.squareup.moshi;

import java.lang.reflect.Method;

public final class m extends n {
    public final Method a;
    public final Class b;

    public m(Method method0, Class class0) {
        super();
        this.a = method0;
        this.b = class0;
    }

    @Override  // com.squareup.moshi.n
    public Object newInstance() {
        return this.a.invoke(null, this.b, Object.class);
    }

    @Override
    public String toString() {
        return this.b.getName();
    }
}

