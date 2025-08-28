package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.t;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;

public abstract class g {
    public static final t rememberLazyListBeyondBoundsState(LazyListState lazyListState0, int v, o o0, int v1) {
        int v2 = 0;
        int v3 = ((v1 & 14 ^ 6) <= 4 || !((s)o0).changed(lazyListState0)) && (v1 & 6) != 4 ? 0 : 1;
        if((v1 & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(v) || (v1 & 0x30) == 0x20) {
            v2 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((v3 | v2) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new h(lazyListState0, v);
            ((s)o0).updateRememberedValue(object0);
        }
        return (h)object0;
    }
}

