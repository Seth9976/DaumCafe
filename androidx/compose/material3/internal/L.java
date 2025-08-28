package androidx.compose.material3.internal;

import androidx.compose.material3.S2;
import androidx.compose.runtime.Y;

public final class l implements Y {
    public final S2 a;

    public l(S2 s20) {
        this.a = s20;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.onDispose();
    }
}

