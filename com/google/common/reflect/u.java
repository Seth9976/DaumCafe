package com.google.common.reflect;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.R1;

public final class u extends w {
    public final w c;

    public u(w w0) {
        super();
        this.c = w0;
    }

    @Override  // com.google.common.reflect.w
    public final ImmutableList b(ImmutableCollection immutableCollection0) {
        R1 r10 = ImmutableList.builder();
        for(Object object0: immutableCollection0) {
            if(!this.c.d(object0).isInterface()) {
                r10.add(object0);
            }
        }
        return super.b(r10.build());
    }

    @Override  // com.google.common.reflect.w
    public final Iterable c(Object object0) {
        return ImmutableSet.of();
    }

    @Override  // com.google.common.reflect.w
    public final Class d(Object object0) {
        return this.c.d(object0);
    }

    @Override  // com.google.common.reflect.w
    public final Object e(Object object0) {
        return this.c.e(object0);
    }
}

