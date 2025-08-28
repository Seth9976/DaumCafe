package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.w;
import g0.d;

public abstract class d0 {
    public static final long a;

    static {
        d0.a = d.Constraints$default(0, 0, 0, 0, 5, null);
    }

    public static final long access$getZeroConstraints$p() {
        return d0.a;
    }

    public static final w traversablePrefetchState(w w0, c0 c00) {
        if(c00 != null) {
            w w1 = w0.then(new TraversablePrefetchStateModifierElement(c00));
            return w1 == null ? w0 : w1;
        }
        return w0;
    }
}

