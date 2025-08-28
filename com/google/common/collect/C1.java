package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.base.k0;
import com.google.common.base.m0;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class c1 extends H implements f1 {
    public final U4 b;
    public final k0 c;

    public c1(U4 u40, k0 k00) {
        super();
        this.b = (U4)j0.checkNotNull(u40);
        this.c = (k0)j0.checkNotNull(k00);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.f1
    public void clear() {
        this.keySet().clear();
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.H, com.google.common.collect.f1
    public boolean containsKey(Object object0) {
        return this.b.containsKey(object0) ? this.c.apply(object0) : false;
    }

    @Override  // com.google.common.collect.H
    public final Map createAsMap() {
        return T4.filterKeys(this.b.asMap(), this.c);
    }

    @Override  // com.google.common.collect.H
    public Collection createEntries() {
        return new b1(this);
    }

    @Override  // com.google.common.collect.H
    public final Set createKeySet() {
        return m6.filter(this.b.keySet(), this.c);
    }

    @Override  // com.google.common.collect.H
    public final j5 createKeys() {
        return y5.filter(this.b.keys(), this.c);
    }

    @Override  // com.google.common.collect.H
    public final Collection createValues() {
        return new g1(this);
    }

    @Override  // com.google.common.collect.H
    public final Iterator entryIterator() {
        throw new AssertionError("should never be called");
    }

    @Override  // com.google.common.collect.f1
    public k0 entryPredicate() {
        return m0.compose(this.c, Maps.EntryFunction.KEY);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.f1
    public Collection get(Object object0) {
        boolean z = this.c.apply(object0);
        U4 u40 = this.b;
        if(z) {
            return u40.get(object0);
        }
        return u40 instanceof U5 ? new a1(object0) : new Z0(object0);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.f1
    public Collection removeAll(Object object0) {
        boolean z = this.containsKey(object0);
        U4 u40 = this.b;
        if(z) {
            return u40.removeAll(object0);
        }
        return u40 instanceof U5 ? Collections.emptySet() : Collections.emptyList();
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.f1
    public int size() {
        int v = 0;
        for(Object object0: this.asMap().values()) {
            v += ((Collection)object0).size();
        }
        return v;
    }

    @Override  // com.google.common.collect.f1
    public U4 unfiltered() {
        return this.b;
    }
}

