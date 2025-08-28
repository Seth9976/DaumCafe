package androidx.compose.ui.platform;

import java.util.Locale;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class l {
    public l(s s0) {
        super();
    }

    public final m getInstance(Locale locale0) {
        if(m.access$getInstance$cp() == null) {
            m.access$setInstance$cp(new m(locale0, null));
        }
        m m0 = m.access$getInstance$cp();
        A.checkNotNull(m0, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
        return m0;
    }
}

