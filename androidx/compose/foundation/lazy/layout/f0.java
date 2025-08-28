package androidx.compose.foundation.lazy.layout;

import U7.a;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;

public abstract class f0 {
    // 去混淆评级： 低(20)
    public static final float estimatedLazyMaxScrollOffset(int v, int v1, boolean z) {
        return z ? ((float)(v * 500 + v1)) + 100.0f : ((float)(v * 500 + v1));
    }

    public static final float estimatedLazyScrollOffset(int v, int v1) [...] // Inlined contents

    public static final w lazyLayoutSemantics(w w0, a a0, e0 e00, Orientation orientation0, boolean z, boolean z1, o o0, int v) {
        return w0.then(new LazyLayoutSemanticsModifier(a0, e00, orientation0, z, z1));
    }
}

