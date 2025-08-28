package com.google.common.base;

import java.io.Serializable;
import java.util.List;

class Predicates.OrPredicate implements k0, Serializable {
    private final List components;
    private static final long serialVersionUID;

    private Predicates.OrPredicate(List list0) {
        super();
        this.components = list0;
    }

    public Predicates.OrPredicate(List list0, l0 l00) {
        this(list0);
    }

    @Override  // com.google.common.base.k0
    public boolean apply(Object object0) {
        for(int v = 0; v < this.components.size(); ++v) {
            if(((k0)this.components.get(v)).apply(object0)) {
                return true;
            }
        }
        return false;
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.k0
    public boolean equals(Object object0) {
        return object0 instanceof Predicates.OrPredicate ? this.components.equals(((Predicates.OrPredicate)object0).components) : false;
    }

    @Override
    public int hashCode() {
        return this.components.hashCode() + 0x53C91CF;
    }

    @Override
    public String toString() {
        return m0.a("or", this.components);
    }
}

