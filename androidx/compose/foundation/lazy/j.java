package androidx.compose.foundation.lazy;

import U7.l;
import U7.r;
import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval;

public final class j implements LazyLayoutIntervalContent.Interval {
    public static final int $stable;
    public final l a;
    public final l b;
    public final r c;

    public j(l l0, l l1, r r0) {
        super();
        this.a = l0;
        this.b = l1;
        this.c = r0;
    }

    public final r getItem() {
        return this.c;
    }

    @Override  // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent$Interval
    public l getKey() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent$Interval
    public l getType() {
        return this.b;
    }
}

