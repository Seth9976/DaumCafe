package androidx.compose.foundation.lazy.staggeredgrid;

import U7.l;
import U7.r;
import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval;

public final class e implements LazyLayoutIntervalContent.Interval {
    public static final int $stable;
    public final l a;
    public final l b;
    public final l c;
    public final r d;

    public e(l l0, l l1, l l2, r r0) {
        super();
        this.a = l0;
        this.b = l1;
        this.c = l2;
        this.d = r0;
    }

    public final r getItem() {
        return this.d;
    }

    @Override  // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent$Interval
    public l getKey() {
        return this.a;
    }

    public final l getSpan() {
        return this.c;
    }

    @Override  // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent$Interval
    public l getType() {
        return this.b;
    }
}

