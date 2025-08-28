package androidx.compose.material3.internal;

import U7.a;
import androidx.compose.runtime.Y;
import androidx.lifecycle.C;
import androidx.lifecycle.F;

public final class b implements Y {
    public final a a;
    public final F b;
    public final C c;

    public b(a a0, F f0, C c0) {
        this.a = a0;
        this.b = f0;
        this.c = c0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.invoke();
        this.b.getLifecycle().removeObserver(this.c);
    }
}

