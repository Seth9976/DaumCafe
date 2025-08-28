package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.e0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;

public abstract class w {
    public static final e0 rememberLazyStaggeredGridSemanticState(LazyStaggeredGridState lazyStaggeredGridState0, boolean z, o o0, int v) {
        boolean z1 = ((s)o0).changed(lazyStaggeredGridState0);
        boolean z2 = (v & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(z) || (v & 0x30) == 0x20;
        Object object0 = ((s)o0).rememberedValue();
        if((z2 | z1) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new v(lazyStaggeredGridState0);
            ((s)o0).updateRememberedValue(object0);
        }
        return (v)object0;
    }
}

