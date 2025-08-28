package androidx.compose.animation;

import U7.l;
import U7.p;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.layout.I0;
import androidx.compose.ui.w;
import g0.e;

public final class h implements I0 {
    public static final int $stable;
    public final D0 b;

    public h(boolean z) {
        super();
        this.b = S1.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
    }

    @Override  // androidx.compose.ui.layout.I0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.layout.I0
    public boolean any(l l0) {
        return super.any(l0);
    }

    @Override  // androidx.compose.ui.layout.I0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.layout.I0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final boolean isTarget() {
        return ((Boolean)this.b.getValue()).booleanValue();
    }

    @Override  // androidx.compose.ui.layout.I0
    public Object modifyParentData(e e0, Object object0) {
        return this;
    }

    public final void setTarget(boolean z) {
        this.b.setValue(Boolean.valueOf(z));
    }

    @Override  // androidx.compose.ui.layout.I0
    public w then(w w0) {
        return super.then(w0);
    }
}

