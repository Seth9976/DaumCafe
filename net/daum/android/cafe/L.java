package net.daum.android.cafe;

import dagger.internal.d;
import k7.b;
import p7.p;

public final class l implements v0 {
    public final F a;
    public p b;

    public l(F f0) {
        super();
        this.a = f0;
    }

    @Override  // net.daum.android.cafe.v0
    public b build() {
        return this.build();
    }

    public w0 build() {
        d.checkBuilderRequirement(this.b, p.class);
        return new n(this.a);
    }

    @Override  // net.daum.android.cafe.v0
    public n7.b savedStateHandleHolder(p p0) {
        return this.savedStateHandleHolder(p0);
    }

    public l savedStateHandleHolder(p p0) {
        this.b = (p)d.checkNotNull(p0);
        return this;
    }
}

