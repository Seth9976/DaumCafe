package com.google.common.base;

import java.io.Serializable;
import java.util.List;

class Predicates.AndPredicate implements k0, Serializable {
    private final List components;
    private static final long serialVersionUID;

    private Predicates.AndPredicate(List list0) {
        super();
        this.components = list0;
    }

    public Predicates.AndPredicate(List list0, l0 l00) {
        this(list0);
    }

    @Override  // com.google.common.base.k0
    public boolean apply(Object object0) {
        for(int v = 0; v < this.components.size(); ++v) {
            if(!((k0)this.components.get(v)).apply(object0)) {
                return false;
            }
        }
        return true;
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.k0
    public boolean equals(Object object0) {
        return object0 instanceof Predicates.AndPredicate ? this.components.equals(((Predicates.AndPredicate)object0).components) : false;
    }

    @Override
    public int hashCode() {
        return this.components.hashCode() + 306654252;
    }

    @Override
    public String toString() {
        return m0.a("and", this.components);
    }
}

