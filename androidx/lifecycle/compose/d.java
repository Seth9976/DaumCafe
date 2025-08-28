package androidx.lifecycle.compose;

import androidx.compose.runtime.Y;
import androidx.lifecycle.C;
import androidx.lifecycle.F;

public final class d implements Y {
    public final F a;
    public final C b;

    public d(F f0, C c0) {
        this.a = f0;
        this.b = c0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.getLifecycle().removeObserver(this.b);
    }
}

