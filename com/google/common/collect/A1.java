package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.base.z;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;

public final class a1 extends y1 {
    public final Object b;

    public a1(Object object0) {
        super();
        this.b = object0;
    }

    @Override  // com.google.common.collect.n1
    public boolean add(Object object0) {
        String s = String.valueOf(this.b);
        throw new IllegalArgumentException(z.k(s.length() + 0x20, "Key does not satisfy predicate: ", s));
    }

    @Override  // com.google.common.collect.n1
    public boolean addAll(Collection collection0) {
        j0.checkNotNull(collection0);
        String s = String.valueOf(this.b);
        throw new IllegalArgumentException(z.k(s.length() + 0x20, "Key does not satisfy predicate: ", s));
    }

    @Override  // com.google.common.collect.y1
    public final Object delegate() {
        return Collections.emptySet();
    }

    @Override  // com.google.common.collect.y1
    public final Collection delegate() {
        return Collections.emptySet();
    }

    @Override  // com.google.common.collect.y1
    public final Set delegate() {
        return Collections.emptySet();
    }
}

