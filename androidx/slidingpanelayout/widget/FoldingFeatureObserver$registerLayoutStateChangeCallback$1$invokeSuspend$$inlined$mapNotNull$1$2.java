package androidx.slidingpanelayout.widget;

import androidx.window.layout.N;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class FoldingFeatureObserver.registerLayoutStateChangeCallback.1.invokeSuspend..inlined.mapNotNull.1.2 implements i {
    public final i b;
    public final FoldingFeatureObserver c;

    public FoldingFeatureObserver.registerLayoutStateChangeCallback.1.invokeSuspend..inlined.mapNotNull.1.2(i i0, FoldingFeatureObserver foldingFeatureObserver0) {
        this.b = i0;
        this.c = foldingFeatureObserver0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        androidx.slidingpanelayout.widget.FoldingFeatureObserver.registerLayoutStateChangeCallback.1.invokeSuspend..inlined.mapNotNull.1.2.1 foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$10;
        if(d0 instanceof androidx.slidingpanelayout.widget.FoldingFeatureObserver.registerLayoutStateChangeCallback.1.invokeSuspend..inlined.mapNotNull.1.2.1) {
            foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$10 = (androidx.slidingpanelayout.widget.FoldingFeatureObserver.registerLayoutStateChangeCallback.1.invokeSuspend..inlined.mapNotNull.1.2.1)d0;
            int v = foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$10.label;
            if((v & 0x80000000) == 0) {
                foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        FoldingFeatureObserver.registerLayoutStateChangeCallback.1.invokeSuspend..inlined.mapNotNull.1.2.this = foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FoldingFeatureObserver.registerLayoutStateChangeCallback.1.invokeSuspend..inlined.mapNotNull.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    FoldingFeatureObserver.registerLayoutStateChangeCallback.1.invokeSuspend..inlined.mapNotNull.1.2.this = foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FoldingFeatureObserver.registerLayoutStateChangeCallback.1.invokeSuspend..inlined.mapNotNull.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                androidx.window.layout.r r0 = FoldingFeatureObserver.access$getFoldingFeature(this.c, ((N)object0));
                if(r0 != null) {
                    foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$10.label = 1;
                    if(this.b.emit(r0, foldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2$10) == object2) {
                        return object2;
                    }
                }
                return L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

