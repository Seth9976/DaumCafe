package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Collection;
import java.util.Set;

public final class y0 extends y1 {
    public final Set b;

    public y0(Set set0) {
        this.b = set0;
        super();
    }

    @Override  // com.google.common.collect.n1
    public boolean contains(Object object0) {
        return object0 != null && n0.c(object0, this.b);
    }

    @Override  // com.google.common.collect.n1
    public boolean containsAll(Collection collection0) {
        return this.standardContainsAll(collection0);
    }

    @Override  // com.google.common.collect.y1
    public final Object delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.y1
    public final Collection delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.y1
    public final Set delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.n1
    public boolean remove(Object object0) {
        if(object0 != null) {
            j0.checkNotNull(this.b);
            try {
                return this.b.remove(object0);
            }
            catch(ClassCastException | NullPointerException unused_ex) {
                return false;
            }
        }
        return false;
    }

    @Override  // com.google.common.collect.n1
    public boolean removeAll(Collection collection0) {
        return this.standardRemoveAll(collection0);
    }
}

