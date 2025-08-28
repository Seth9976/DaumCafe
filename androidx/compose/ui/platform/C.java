package androidx.compose.ui.platform;

import java.util.Locale;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c {
    public c(s s0) {
        super();
    }

    public final d getInstance(Locale locale0) {
        if(d.access$getInstance$cp() == null) {
            d.access$setInstance$cp(new d(locale0, null));
        }
        d d0 = d.access$getInstance$cp();
        A.checkNotNull(d0, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator");
        return d0;
    }
}

