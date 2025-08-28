package net.daum.android.cafe;

import androidx.fragment.app.J;
import dagger.internal.d;
import k7.c;

public final class p implements x0 {
    public final F a;
    public final n b;
    public final k c;
    public J d;

    public p(F f0, n n0, k k0) {
        super();
        this.a = f0;
        this.b = n0;
        this.c = k0;
    }

    @Override  // net.daum.android.cafe.x0
    public c build() {
        return this.build();
    }

    public y0 build() {
        d.checkBuilderRequirement(this.d, J.class);
        return new s(this.a, this.b, this.c, this.d);
    }

    @Override  // net.daum.android.cafe.x0
    public n7.c fragment(J j0) {
        return this.fragment(j0);
    }

    public p fragment(J j0) {
        this.d = (J)d.checkNotNull(j0);
        return this;
    }
}

