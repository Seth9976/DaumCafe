package androidx.compose.foundation.pager;

import U7.l;
import U7.r;
import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval;

public final class n implements LazyLayoutIntervalContent.Interval {
    public static final int $stable;
    public final l a;
    public final r b;

    public n(l l0, r r0) {
        super();
        this.a = l0;
        this.b = r0;
    }

    public final r getItem() {
        return this.b;
    }

    @Override  // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent$Interval
    public l getKey() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent$Interval
    public l getType() {
        return LazyLayoutIntervalContent.Interval.super.getType();
    }
}

