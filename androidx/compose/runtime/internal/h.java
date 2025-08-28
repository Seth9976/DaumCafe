package androidx.compose.runtime.internal;

import androidx.compose.runtime.R0;
import androidx.compose.runtime.S0;
import kotlin.Pair;
import kotlin.collections.G0;

public abstract class h {
    public static final S0 persistentCompositionLocalHashMapOf(Pair[] arr_pair) {
        R0 r00 = g.Companion.getEmpty().builder();
        G0.putAll(r00, arr_pair);
        return ((e)r00).build();
    }

    public static final g persistentCompositionLocalHashMapOf() {
        return g.Companion.getEmpty();
    }
}

