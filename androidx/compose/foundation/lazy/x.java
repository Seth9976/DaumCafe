package androidx.compose.foundation.lazy;

import U7.l;
import U7.p;
import androidx.compose.ui.layout.P0;
import androidx.compose.ui.layout.Q0;
import androidx.compose.ui.w;

public final class x implements Q0 {
    public final LazyListState b;

    public x(LazyListState lazyListState0) {
        super();
        this.b = lazyListState0;
    }

    @Override  // androidx.compose.ui.layout.Q0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.layout.Q0
    public boolean any(l l0) {
        return super.any(l0);
    }

    @Override  // androidx.compose.ui.layout.Q0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.layout.Q0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    @Override  // androidx.compose.ui.layout.Q0
    public void onRemeasurementAvailable(P0 p00) {
        this.b.l = p00;
    }

    @Override  // androidx.compose.ui.layout.Q0
    public w then(w w0) {
        return super.then(w0);
    }
}

