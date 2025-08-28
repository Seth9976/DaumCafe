package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public final class t4 extends y1 {
    public final v4 b;

    public t4(v4 v40) {
        this.b = v40;
        super();
    }

    @Override  // com.google.common.collect.y1
    public final Object delegate() {
        return this.b.g;
    }

    @Override  // com.google.common.collect.y1
    public final Collection delegate() {
        return this.b.g;
    }

    @Override  // com.google.common.collect.y1
    public final Set delegate() {
        return this.b.g;
    }

    @Override  // com.google.common.collect.n1
    public Iterator iterator() {
        return new S6(this, this.b.g.iterator(), 2);
    }
}

