package androidx.compose.ui.text.platform;

import V0.p;
import androidx.compose.runtime.D0;

public final class l extends p {
    public final D0 a;
    public final m b;

    public l(D0 d00, m m0) {
        this.a = d00;
        this.b = m0;
        super();
    }

    @Override  // V0.p
    public void onFailed(Throwable throwable0) {
        r r0 = q.access$getFalsey$p();
        m.access$setLoadState$p(this.b, r0);
    }

    @Override  // V0.p
    public void onInitialized() {
        this.a.setValue(Boolean.TRUE);
        r r0 = new r(true);
        m.access$setLoadState$p(this.b, r0);
    }
}

