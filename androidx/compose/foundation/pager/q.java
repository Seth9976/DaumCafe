package androidx.compose.foundation.pager;

import U7.l;
import U7.r;
import androidx.compose.foundation.lazy.layout.h;
import androidx.compose.foundation.lazy.layout.i0;
import androidx.compose.foundation.lazy.layout.v;

public final class q extends v {
    public final r a;
    public final l b;
    public final int c;
    public final i0 d;

    public q(r r0, l l0, int v) {
        super();
        this.a = r0;
        this.b = l0;
        this.c = v;
        i0 i00 = new i0();
        i00.addInterval(v, new n(l0, r0));
        this.d = i00;
    }

    @Override  // androidx.compose.foundation.lazy.layout.v
    public h getIntervals() {
        return this.d;
    }

    public final l getKey() {
        return this.b;
    }

    public final r getPageContent() {
        return this.a;
    }

    public final int getPageCount() {
        return this.c;
    }
}

