package com.google.common.collect;

import com.google.common.base.Q;
import com.google.common.base.j0;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

public final class m0 extends AbstractCollection {
    public final Collection b;
    public final Q c;

    public m0(Collection collection0, Q q0) {
        super();
        this.b = (Collection)j0.checkNotNull(collection0);
        this.c = (Q)j0.checkNotNull(q0);
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return S2.transform(this.b.iterator(), this.c);
    }

    @Override
    public int size() {
        return this.b.size();
    }
}

