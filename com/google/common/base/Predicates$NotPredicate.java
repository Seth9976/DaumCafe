package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

class Predicates.NotPredicate implements k0, Serializable {
    final k0 predicate;
    private static final long serialVersionUID;

    public Predicates.NotPredicate(k0 k00) {
        super();
        this.predicate = (k0)j0.checkNotNull(k00);
    }

    @Override  // com.google.common.base.k0
    public boolean apply(Object object0) {
        return !this.predicate.apply(object0);
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.k0
    public boolean equals(Object object0) {
        return object0 instanceof Predicates.NotPredicate ? this.predicate.equals(((Predicates.NotPredicate)object0).predicate) : false;
    }

    @Override
    public int hashCode() {
        return ~this.predicate.hashCode();
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.predicate);
        return a.i(s.length() + 16, "Predicates.not(", s, ")");
    }
}

