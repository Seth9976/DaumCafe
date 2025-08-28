package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import java.util.Collection;

class Predicates.InPredicate implements k0, Serializable {
    private static final long serialVersionUID;
    private final Collection target;

    private Predicates.InPredicate(Collection collection0) {
        super();
        this.target = (Collection)j0.checkNotNull(collection0);
    }

    public Predicates.InPredicate(Collection collection0, l0 l00) {
        this(collection0);
    }

    @Override  // com.google.common.base.k0
    public boolean apply(Object object0) {
        try {
            return this.target.contains(object0);
        }
        catch(NullPointerException | ClassCastException unused_ex) {
            return false;
        }
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.k0
    public boolean equals(Object object0) {
        return object0 instanceof Predicates.InPredicate ? this.target.equals(((Predicates.InPredicate)object0).target) : false;
    }

    @Override
    public int hashCode() {
        return this.target.hashCode();
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.target);
        return a.i(s.length() + 15, "Predicates.in(", s, ")");
    }
}

