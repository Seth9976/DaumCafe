package androidx.compose.runtime.livedata;

import androidx.compose.runtime.Y;
import androidx.lifecycle.S;

public final class b implements Y {
    public final S a;
    public final androidx.lifecycle.Y b;

    public b(S s0, androidx.lifecycle.Y y0) {
        this.a = s0;
        this.b = y0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.removeObserver(this.b);
    }
}

