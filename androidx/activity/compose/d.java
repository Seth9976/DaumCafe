package androidx.activity.compose;

import androidx.compose.runtime.Y;

public final class d implements Y {
    public final e a;

    public d(e e0) {
        this.a = e0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.remove();
    }
}

