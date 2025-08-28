package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.t;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;

public abstract class h {
    public static final t rememberLazyGridBeyondBoundsState(LazyGridState lazyGridState0, o o0, int v) {
        boolean z = (v & 14 ^ 6) > 4 && ((s)o0).changed(lazyGridState0) || (v & 6) == 4;
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new i(lazyGridState0);
            ((s)o0).updateRememberedValue(object0);
        }
        return (i)object0;
    }
}

