package androidx.slidingpanelayout.widget;

import androidx.window.layout.r;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.i;

public final class b implements i {
    public final FoldingFeatureObserver b;

    public b(FoldingFeatureObserver foldingFeatureObserver0) {
        this.b = foldingFeatureObserver0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        r r0 = (r)object0;
        FoldingFeatureObserver.access$getOnFoldingFeatureChangeListener$p(this.b);
        return a.getCOROUTINE_SUSPENDED() == null ? null : L.INSTANCE;
    }
}

