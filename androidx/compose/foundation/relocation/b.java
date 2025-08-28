package androidx.compose.foundation.relocation;

import O.l;
import kotlin.coroutines.d;

public interface b {
    Object bringIntoView(l arg1, d arg2);

    static Object bringIntoView$default(b b0, l l0, d d0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bringIntoView");
        }
        if((v & 1) != 0) {
            l0 = null;
        }
        return ((BringIntoViewRequesterImpl)b0).bringIntoView(l0, d0);
    }
}

