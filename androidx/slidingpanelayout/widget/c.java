package androidx.slidingpanelayout.widget;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class c implements h {
    public final h b;
    public final FoldingFeatureObserver c;

    public c(h h0, FoldingFeatureObserver foldingFeatureObserver0) {
        this.b = h0;
        this.c = foldingFeatureObserver0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        FoldingFeatureObserver.registerLayoutStateChangeCallback.1.invokeSuspend..inlined.mapNotNull.1.2 foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$20 = new FoldingFeatureObserver.registerLayoutStateChangeCallback.1.invokeSuspend..inlined.mapNotNull.1.2(i0, this.c);
        Object object0 = this.b.collect(foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

