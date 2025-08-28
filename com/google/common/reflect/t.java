package com.google.common.reflect;

import java.util.Arrays;

public final class t extends w {
    public final int c;

    public t(int v) {
        this.c = v;
        super();
    }

    @Override  // com.google.common.reflect.w
    public final Iterable c(Object object0) {
        return this.c != 0 ? Arrays.asList(((Class)object0).getInterfaces()) : ((TypeToken)object0).getGenericInterfaces();
    }

    @Override  // com.google.common.reflect.w
    public final Class d(Object object0) {
        return this.c == 0 ? ((TypeToken)object0).getRawType() : ((Class)object0);
    }

    @Override  // com.google.common.reflect.w
    public final Object e(Object object0) {
        return this.c != 0 ? ((Class)object0).getSuperclass() : ((TypeToken)object0).getGenericSuperclass();
    }
}

