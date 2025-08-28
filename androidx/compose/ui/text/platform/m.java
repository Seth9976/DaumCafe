package androidx.compose.ui.text.platform;

import V0.u;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import kotlin.jvm.internal.A;

public final class m implements p {
    public a2 a;

    public m() {
        super();
        this.a = u.isConfigured() ? this.a() : null;
    }

    public final a2 a() {
        u u0 = u.get();
        if(u0.getLoadState() == 1) {
            return new r(true);
        }
        D0 d00 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        u0.registerInitCallback(new l(d00, this));
        return d00;
    }

    public static final void access$setLoadState$p(m m0, a2 a20) {
        m0.a = a20;
    }

    @Override  // androidx.compose.ui.text.platform.p
    public a2 getFontLoaded() {
        a2 a20 = this.a;
        if(a20 != null) {
            A.checkNotNull(a20);
            return a20;
        }
        if(u.isConfigured()) {
            a20 = this.a();
            this.a = a20;
            A.checkNotNull(a20);
            return a20;
        }
        return q.access$getFalsey$p();
    }
}

