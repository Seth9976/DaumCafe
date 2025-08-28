package androidx.compose.foundation;

import androidx.compose.runtime.Y;

public final class n implements Y {
    public final m a;

    public n(m m0) {
        this.a = m0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        ((BasicTooltipStateImpl)this.a).onDispose();
    }
}

