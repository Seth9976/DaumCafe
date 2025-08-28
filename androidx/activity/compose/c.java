package androidx.activity.compose;

import androidx.compose.runtime.Y;

public final class c implements Y {
    public final a a;

    public c(a a0) {
        this.a = a0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.unregister();
    }
}

