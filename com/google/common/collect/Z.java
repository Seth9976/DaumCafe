package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

public final class z extends v implements Set {
    public final AbstractMapBasedMultimap g;

    public z(AbstractMapBasedMultimap abstractMapBasedMultimap0, Object object0, Set set0) {
        this.g = abstractMapBasedMultimap0;
        super(abstractMapBasedMultimap0, object0, set0, null);
    }

    @Override  // com.google.common.collect.v
    public boolean removeAll(Collection collection0) {
        if(collection0.isEmpty()) {
            return false;
        }
        int v = this.size();
        boolean z = m6.c(((Set)this.c), collection0);
        if(z) {
            AbstractMapBasedMultimap.access$212(this.g, this.c.size() - v);
            this.e();
        }
        return z;
    }
}

