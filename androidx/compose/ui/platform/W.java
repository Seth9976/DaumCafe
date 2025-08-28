package androidx.compose.ui.platform;

import androidx.lifecycle.F;
import androidx.savedstate.k;

public final class w {
    public static final int $stable = 8;
    public final F a;
    public final k b;

    public w(F f0, k k0) {
        super();
        this.a = f0;
        this.b = k0;
    }

    public final F getLifecycleOwner() {
        return this.a;
    }

    public final k getSavedStateRegistryOwner() {
        return this.b;
    }
}

