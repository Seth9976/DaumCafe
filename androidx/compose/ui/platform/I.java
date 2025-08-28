package androidx.compose.ui.platform;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class i {
    public i(s s0) {
        super();
    }

    public final j getInstance() {
        if(j.access$getInstance$cp() == null) {
            j.access$setInstance$cp(new j(null));
        }
        j j0 = j.access$getInstance$cp();
        A.checkNotNull(j0, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator");
        return j0;
    }
}

