package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.Y;

public final class g0 implements Y {
    public final LazySaveableStateHolder a;
    public final Object b;

    public g0(LazySaveableStateHolder lazySaveableStateHolder0, Object object0) {
        this.a = lazySaveableStateHolder0;
        this.b = object0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.c.add(this.b);
    }
}

