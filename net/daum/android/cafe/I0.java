package net.daum.android.cafe;

import android.view.View;
import dagger.internal.d;
import k7.g;

public final class i0 implements K0 {
    public final F a;
    public final s b;
    public View c;

    public i0(F f0, n n0, k k0, s s0) {
        super();
        this.a = f0;
        this.b = s0;
    }

    @Override  // net.daum.android.cafe.K0
    public g build() {
        return this.build();
    }

    public L0 build() {
        d.checkBuilderRequirement(this.c, View.class);
        return new j0(this.a, this.b);
    }

    @Override  // net.daum.android.cafe.K0
    public n7.g view(View view0) {
        return this.view(view0);
    }

    public i0 view(View view0) {
        this.c = (View)d.checkNotNull(view0);
        return this;
    }
}

