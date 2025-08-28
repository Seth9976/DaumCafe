package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

class Functions.PredicateFunction implements Q, Serializable {
    private final k0 predicate;
    private static final long serialVersionUID;

    private Functions.PredicateFunction(k0 k00) {
        super();
        this.predicate = (k0)j0.checkNotNull(k00);
    }

    public Functions.PredicateFunction(k0 k00, S s0) {
        this(k00);
    }

    public Boolean apply(Object object0) {
        return Boolean.valueOf(this.predicate.apply(object0));
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        return this.apply(object0);
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.Q
    public boolean equals(Object object0) {
        return object0 instanceof Functions.PredicateFunction ? this.predicate.equals(((Functions.PredicateFunction)object0).predicate) : false;
    }

    @Override
    public int hashCode() {
        return this.predicate.hashCode();
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.predicate);
        return a.i(s.length() + 24, "Functions.forPredicate(", s, ")");
    }
}

