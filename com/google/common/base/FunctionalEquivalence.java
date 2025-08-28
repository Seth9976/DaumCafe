package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

final class FunctionalEquivalence extends P implements Serializable {
    private final Q function;
    private final P resultEquivalence;
    private static final long serialVersionUID;

    public FunctionalEquivalence(Q q0, P p0) {
        super();
        this.function = (Q)j0.checkNotNull(q0);
        this.resultEquivalence = (P)j0.checkNotNull(p0);
    }

    @Override  // com.google.common.base.P
    public boolean doEquivalent(Object object0, Object object1) {
        Object object2 = this.function.apply(object0);
        Object object3 = this.function.apply(object1);
        return this.resultEquivalence.equivalent(object2, object3);
    }

    @Override  // com.google.common.base.P
    public int doHash(Object object0) {
        Object object1 = this.function.apply(object0);
        return this.resultEquivalence.hash(object1);
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return object0 == this ? true : object0 instanceof FunctionalEquivalence && (this.function.equals(((FunctionalEquivalence)object0).function) && this.resultEquivalence.equals(((FunctionalEquivalence)object0).resultEquivalence));
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.function, this.resultEquivalence});
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.resultEquivalence);
        String s1 = String.valueOf(this.function);
        return a.n(s, s1.length() + (s.length() + 13), ".onResultOf(", s1, ")");
    }
}

