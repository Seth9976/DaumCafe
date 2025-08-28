package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.e0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;

public abstract class v {
    public static final e0 rememberLazyListSemanticState(LazyListState lazyListState0, boolean z, o o0, int v) {
        int v1 = 0;
        int v2 = ((v & 14 ^ 6) <= 4 || !((s)o0).changed(lazyListState0)) && (v & 6) != 4 ? 0 : 1;
        if((v & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(z) || (v & 0x30) == 0x20) {
            v1 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((v2 | v1) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = e.LazyLayoutSemanticState(lazyListState0, z);
            ((s)o0).updateRememberedValue(object0);
        }
        return (e0)object0;
    }
}

