package androidx.compose.ui.platform;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class e {
    public e(s s0) {
        super();
    }

    public final f getInstance() {
        if(f.access$getLineInstance$cp() == null) {
            f.access$setLineInstance$cp(new f(null));
        }
        f f0 = f.access$getLineInstance$cp();
        A.checkNotNull(f0, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
        return f0;
    }
}

