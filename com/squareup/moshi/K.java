package com.squareup.moshi;

import java.lang.reflect.Method;

public final class k extends n {
    public final Method a;
    public final Object b;
    public final Class c;

    public k(Method method0, Object object0, Class class0) {
        super();
        this.a = method0;
        this.b = object0;
        this.c = class0;
    }

    @Override  // com.squareup.moshi.n
    public Object newInstance() {
        return this.a.invoke(this.b, this.c);
    }

    @Override
    public String toString() {
        return this.c.getName();
    }
}

