package com.google.common.collect;

import com.google.common.primitives.p;
import java.util.Map.Entry;
import java.util.Map;

public final class M1 {
    public final V1 a;

    public M1() {
        super();
        this.a = ImmutableMap.builder();
    }

    public ImmutableClassToInstanceMap build() {
        ImmutableMap immutableMap0 = this.a.buildOrThrow();
        return immutableMap0.isEmpty() ? ImmutableClassToInstanceMap.of() : new ImmutableClassToInstanceMap(immutableMap0, null);
    }

    public M1 put(Class class0, Object object0) {
        this.a.put(class0, object0);
        return this;
    }

    public M1 putAll(Map map0) {
        for(Object object0: map0.entrySet()) {
            Class class0 = (Class)((Map.Entry)object0).getKey();
            Object object1 = ((Map.Entry)object0).getValue();
            Object object2 = p.wrap(class0).cast(object1);
            this.a.put(class0, object2);
        }
        return this;
    }
}

