package androidx.compose.ui.platform;

import kotlin.coroutines.m;
import kotlin.jvm.internal.s;

public final class g0 {
    public g0(s s0) {
        super();
    }

    public final m getCurrentThread() {
        if(j0.access$isMainThread()) {
            return this.getMain();
        }
        m m0 = (m)i0.access$getCurrentThread$cp().get();
        if(m0 == null) {
            throw new IllegalStateException("no AndroidUiDispatcher for this thread");
        }
        return m0;
    }

    public final m getMain() {
        return (m)i0.access$getMain$delegate$cp().getValue();
    }
}

