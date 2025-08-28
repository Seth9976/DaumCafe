package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

class Predicates.IsEqualToPredicate implements k0, Serializable {
    private static final long serialVersionUID;
    private final Object target;

    private Predicates.IsEqualToPredicate(Object object0) {
        super();
        this.target = object0;
    }

    public Predicates.IsEqualToPredicate(Object object0, l0 l00) {
        this(object0);
    }

    @Override  // com.google.common.base.k0
    public boolean apply(Object object0) {
        return this.target.equals(object0);
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.k0
    public boolean equals(Object object0) {
        return object0 instanceof Predicates.IsEqualToPredicate ? this.target.equals(((Predicates.IsEqualToPredicate)object0).target) : false;
    }

    @Override
    public int hashCode() {
        return this.target.hashCode();
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.target);
        return a.i(s.length() + 20, "Predicates.equalTo(", s, ")");
    }

    public k0 withNarrowedType() {
        return this;
    }
}

