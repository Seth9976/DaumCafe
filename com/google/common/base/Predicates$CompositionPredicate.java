package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

class Predicates.CompositionPredicate implements k0, Serializable {
    final Q f;
    final k0 p;
    private static final long serialVersionUID;

    private Predicates.CompositionPredicate(k0 k00, Q q0) {
        super();
        this.p = (k0)j0.checkNotNull(k00);
        this.f = (Q)j0.checkNotNull(q0);
    }

    public Predicates.CompositionPredicate(k0 k00, Q q0, l0 l00) {
        this(k00, q0);
    }

    @Override  // com.google.common.base.k0
    public boolean apply(Object object0) {
        Object object1 = this.f.apply(object0);
        return this.p.apply(object1);
    }

    // 去混淆评级： 低(30)
    @Override  // com.google.common.base.k0
    public boolean equals(Object object0) {
        return object0 instanceof Predicates.CompositionPredicate && this.f.equals(((Predicates.CompositionPredicate)object0).f) && this.p.equals(((Predicates.CompositionPredicate)object0).p);
    }

    @Override
    public int hashCode() {
        return this.f.hashCode() ^ this.p.hashCode();
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.p);
        String s1 = String.valueOf(this.f);
        return a.n(s, s1.length() + (s.length() + 2), "(", s1, ")");
    }
}

