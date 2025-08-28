package com.google.common.util.concurrent;

import com.google.common.base.Q;
import java.lang.reflect.Constructor;
import java.util.Arrays;

public final class c1 implements Q {
    public Boolean apply(Constructor constructor0) {
        return Boolean.valueOf(Arrays.asList(constructor0.getParameterTypes()).contains(String.class));
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        return this.apply(((Constructor)object0));
    }
}

