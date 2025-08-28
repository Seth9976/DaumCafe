package androidx.compose.ui.platform;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class g {
    public g(s s0) {
        super();
    }

    public final h getInstance() {
        if(h.access$getPageInstance$cp() == null) {
            h.access$setPageInstance$cp(new h(null));
        }
        h h0 = h.access$getPageInstance$cp();
        A.checkNotNull(h0, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
        return h0;
    }
}

