package androidx.compose.foundation.lazy.grid;

import U7.l;
import U7.p;
import U7.r;
import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval;

public final class j implements LazyLayoutIntervalContent.Interval {
    public static final int $stable;
    public final l a;
    public final p b;
    public final l c;
    public final r d;

    public j(l l0, p p0, l l1, r r0) {
        super();
        this.a = l0;
        this.b = p0;
        this.c = l1;
        this.d = r0;
    }

    public final r getItem() {
        return this.d;
    }

    @Override  // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent$Interval
    public l getKey() {
        return this.a;
    }

    public final p getSpan() {
        return this.b;
    }

    @Override  // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent$Interval
    public l getType() {
        return this.c;
    }
}

