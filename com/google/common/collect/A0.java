package com.google.common.collect;

import java.util.Iterator;
import java.util.Set;

public abstract class a0 extends D4 {
    public final ImmutableMap b;

    public a0(ImmutableMap immutableMap0) {
        super();
        this.b = immutableMap0;
    }

    @Override  // com.google.common.collect.D4
    public final Iterator a() {
        return new Z(this, this.size(), 0);
    }

    public abstract String b();

    public abstract Object c(int arg1);

    @Override  // com.google.common.collect.D4
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.b.containsKey(object0);
    }

    public abstract Object d(int arg1, Object arg2);

    @Override
    public Object get(Object object0) {
        Integer integer0 = (Integer)this.b.get(object0);
        return integer0 == null ? null : this.c(((int)integer0));
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Set keySet() {
        return this.b.keySet();
    }

    @Override
    public Object put(Object object0, Object object1) {
        ImmutableMap immutableMap0 = this.b;
        Integer integer0 = (Integer)immutableMap0.get(object0);
        if(integer0 == null) {
            throw new IllegalArgumentException(this.b() + " " + object0 + " not in " + immutableMap0.keySet());
        }
        return this.d(((int)integer0), object1);
    }

    @Override
    public Object remove(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.D4
    public int size() {
        return this.b.size();
    }
}

