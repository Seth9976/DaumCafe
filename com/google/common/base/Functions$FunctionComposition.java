package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

class Functions.FunctionComposition implements Q, Serializable {
    private final Q f;
    private final Q g;
    private static final long serialVersionUID;

    public Functions.FunctionComposition(Q q0, Q q1) {
        super();
        this.g = (Q)j0.checkNotNull(q0);
        this.f = (Q)j0.checkNotNull(q1);
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        Object object1 = this.f.apply(object0);
        return this.g.apply(object1);
    }

    // 去混淆评级： 低(30)
    @Override  // com.google.common.base.Q
    public boolean equals(Object object0) {
        return object0 instanceof Functions.FunctionComposition && this.f.equals(((Functions.FunctionComposition)object0).f) && this.g.equals(((Functions.FunctionComposition)object0).g);
    }

    @Override
    public int hashCode() {
        return this.f.hashCode() ^ this.g.hashCode();
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.g);
        String s1 = String.valueOf(this.f);
        return a.n(s, s1.length() + (s.length() + 2), "(", s1, ")");
    }
}

