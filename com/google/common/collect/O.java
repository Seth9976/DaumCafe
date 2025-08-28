package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

public class o extends E4 {
    public final AbstractMapBasedMultimap c;

    public o(AbstractMapBasedMultimap abstractMapBasedMultimap0, Map map0) {
        this.c = abstractMapBasedMultimap0;
        super(map0);
    }

    @Override  // com.google.common.collect.E4
    public void clear() {
        S2.b(this.iterator());
    }

    @Override
    public boolean containsAll(Collection collection0) {
        return this.b.keySet().containsAll(collection0);
    }

    @Override
    public boolean equals(Object object0) {
        return this == object0 || this.b.keySet().equals(object0);
    }

    @Override
    public int hashCode() {
        return this.b.keySet().hashCode();
    }

    @Override  // com.google.common.collect.E4
    public Iterator iterator() {
        return new n(this, this.b.entrySet().iterator());
    }

    @Override  // com.google.common.collect.E4
    public boolean remove(Object object0) {
        Collection collection0 = (Collection)this.b.remove(object0);
        if(collection0 != null) {
            int v = collection0.size();
            collection0.clear();
            AbstractMapBasedMultimap.access$220(this.c, v);
            return v > 0;
        }
        return false;
    }
}

