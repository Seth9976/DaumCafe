package com.google.common.reflect;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicInteger;

public final class m extends n {
    public final TypeVariable c;

    public m(AtomicInteger atomicInteger0, TypeVariable typeVariable0) {
        this.c = typeVariable0;
        super(atomicInteger0);
    }

    @Override  // com.google.common.reflect.n
    public final TypeVariable b(Type[] arr_type) {
        LinkedHashSet linkedHashSet0 = new LinkedHashSet(Arrays.asList(arr_type));
        linkedHashSet0.addAll(Arrays.asList(this.c.getBounds()));
        if(linkedHashSet0.size() > 1) {
            linkedHashSet0.remove(Object.class);
        }
        return super.b(((Type[])linkedHashSet0.toArray(new Type[0])));
    }
}

