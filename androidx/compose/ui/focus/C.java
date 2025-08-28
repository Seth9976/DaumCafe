package androidx.compose.ui.focus;

import U7.l;
import androidx.compose.ui.v;
import kotlin.jvm.internal.A;

public final class c extends v implements f {
    public l o;
    public D p;

    public c(l l0) {
        super();
        this.o = l0;
    }

    public final l getOnFocusChanged() {
        return this.o;
    }

    @Override  // androidx.compose.ui.focus.f
    public void onFocusEvent(D d0) {
        if(!A.areEqual(this.p, d0)) {
            this.p = d0;
            this.o.invoke(d0);
        }
    }

    public final void setOnFocusChanged(l l0) {
        this.o = l0;
    }
}

