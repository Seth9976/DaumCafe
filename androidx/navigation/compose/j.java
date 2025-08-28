package androidx.navigation.compose;

import androidx.compose.runtime.Y;
import androidx.lifecycle.C;
import androidx.navigation.s;

public final class j implements Y {
    public final s a;
    public final C b;

    public j(s s0, C c0) {
        this.a = s0;
        this.b = c0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.getLifecycle().removeObserver(this.b);
    }
}

