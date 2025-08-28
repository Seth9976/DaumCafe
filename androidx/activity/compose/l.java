package androidx.activity.compose;

import androidx.compose.runtime.Y;

public final class l implements Y {
    public final k a;

    public l(k k0) {
        this.a = k0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.remove();
    }
}

