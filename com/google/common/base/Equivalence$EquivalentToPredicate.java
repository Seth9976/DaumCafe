package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

final class Equivalence.EquivalentToPredicate implements k0, Serializable {
    private final P equivalence;
    private static final long serialVersionUID;
    private final Object target;

    public Equivalence.EquivalentToPredicate(P p0, Object object0) {
        super();
        this.equivalence = (P)j0.checkNotNull(p0);
        this.target = object0;
    }

    @Override  // com.google.common.base.k0
    public boolean apply(Object object0) {
        return this.equivalence.equivalent(object0, this.target);
    }

    // 去混淆评级： 低(40)
    @Override  // com.google.common.base.k0
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof Equivalence.EquivalentToPredicate && (this.equivalence.equals(((Equivalence.EquivalentToPredicate)object0).equivalence) && d0.equal(this.target, ((Equivalence.EquivalentToPredicate)object0).target));
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.equivalence, this.target});
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.equivalence);
        String s1 = String.valueOf(this.target);
        return a.n(s, s1.length() + (s.length() + 15), ".equivalentTo(", s1, ")");
    }
}

