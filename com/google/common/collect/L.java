package com.google.common.collect;

import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public class l extends S4 {
    public final transient Map e;
    public final AbstractMapBasedMultimap f;

    public l(AbstractMapBasedMultimap abstractMapBasedMultimap0, Map map0) {
        this.f = abstractMapBasedMultimap0;
        super();
        this.e = map0;
    }

    public final Map.Entry b(Map.Entry map$Entry0) {
        Object object0 = map$Entry0.getKey();
        Collection collection0 = (Collection)map$Entry0.getValue();
        return T4.immutableEntry(object0, this.f.wrapCollection(object0, collection0));
    }

    @Override
    public void clear() {
        AbstractMapBasedMultimap abstractMapBasedMultimap0 = this.f;
        if(this.e == abstractMapBasedMultimap0.map) {
            abstractMapBasedMultimap0.clear();
            return;
        }
        S2.b(new k(this));
    }

    @Override
    public boolean containsKey(Object object0) {
        return T4.g(this.e, object0);
    }

    @Override  // com.google.common.collect.S4
    public final Set createEntrySet() {
        return new j(this);
    }

    @Override
    public boolean equals(Object object0) {
        return this == object0 || this.e.equals(object0);
    }

    @Override
    public Object get(Object object0) {
        return this.get(object0);
    }

    public Collection get(Object object0) {
        Collection collection0 = (Collection)T4.h(this.e, object0);
        return collection0 == null ? null : this.f.wrapCollection(object0, collection0);
    }

    @Override
    public int hashCode() {
        return this.e.hashCode();
    }

    @Override  // com.google.common.collect.S4
    public Set keySet() {
        return this.f.keySet();
    }

    @Override
    public Object remove(Object object0) {
        return this.remove(object0);
    }

    public Collection remove(Object object0) {
        Collection collection0 = (Collection)this.e.remove(object0);
        if(collection0 == null) {
            return null;
        }
        Collection collection1 = this.f.createCollection();
        collection1.addAll(collection0);
        AbstractMapBasedMultimap.access$220(this.f, collection0.size());
        collection0.clear();
        return collection1;
    }

    @Override
    public int size() {
        return this.e.size();
    }

    @Override
    public String toString() {
        return this.e.toString();
    }
}

