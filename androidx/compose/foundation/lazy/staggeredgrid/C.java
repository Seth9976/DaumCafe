package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.t;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;

public abstract class c {
    public static final t rememberLazyStaggeredGridBeyondBoundsState(LazyStaggeredGridState lazyStaggeredGridState0, o o0, int v) {
        boolean z = ((s)o0).changed(lazyStaggeredGridState0);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new d(lazyStaggeredGridState0);
            ((s)o0).updateRememberedValue(object0);
        }
        return (d)object0;
    }
}

