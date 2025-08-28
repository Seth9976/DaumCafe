package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

public final class t7 extends n1 implements Set {
    public final Collection b;

    public t7(Collection collection0) {
        super();
        this.b = collection0;
    }

    @Override  // com.google.common.collect.n1
    public final Object delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.n1
    public final Collection delegate() {
        return this.b;
    }

    @Override
    public boolean equals(Object object0) {
        return m6.a(this, object0);
    }

    @Override
    public int hashCode() {
        return m6.b(this);
    }
}

