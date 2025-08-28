package com.squareup.moshi;

import java.lang.reflect.Constructor;

public final class j extends n {
    public final Constructor a;
    public final Class b;

    public j(Constructor constructor0, Class class0) {
        super();
        this.a = constructor0;
        this.b = class0;
    }

    @Override  // com.squareup.moshi.n
    public Object newInstance() {
        return this.a.newInstance(null);
    }

    @Override
    public String toString() {
        return this.b.getName();
    }
}

