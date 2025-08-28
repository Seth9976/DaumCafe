package androidx.compose.runtime;

import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.internal.h;

public abstract class w {
    public static final g a;

    static {
        w.a = h.persistentCompositionLocalHashMapOf();
    }

    public static final S0 access$getEmptyPersistentCompositionLocalMap$p() {
        return w.a;
    }
}

