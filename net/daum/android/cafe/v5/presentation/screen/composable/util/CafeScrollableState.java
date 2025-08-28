package net.daum.android.cafe.v5.presentation.screen.composable.util;

import U7.p;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.g;
import androidx.compose.animation.core.h;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.W2;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class CafeScrollableState {
    public static final int $stable = 8;
    public final V a;
    public final LazyListState b;
    public final W2 c;

    public CafeScrollableState(V v0, LazyListState lazyListState0, W2 w20) {
        A.checkNotNullParameter(v0, "coroutineScope");
        A.checkNotNullParameter(lazyListState0, "lazyListState");
        super();
        this.a = v0;
        this.b = lazyListState0;
        this.c = w20;
    }

    public final LazyListState getLazyListState() {
        return this.b;
    }

    public final W2 getTopAppBarState() {
        return this.c;
    }

    public final boolean isScrollToTop() {
        return this.b.getFirstVisibleItemIndex() != 0 || this.b.getFirstVisibleItemScrollOffset() != 0 ? false : (this.c == null ? 0.0f : this.c.getHeightOffset()) == 0.0f;
    }

    public final void scrollTop() {
        net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState.scrollTop.1 cafeScrollableState$scrollTop$10 = new p(null) {
            int I$0;
            Object L$0;
            Object L$1;
            int label;

            {
                CafeScrollableState.this = cafeScrollableState0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState.scrollTop.1(CafeScrollableState.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState.scrollTop.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        if(LazyListState.scrollToItem$default(CafeScrollableState.this.getLazyListState(), 0, 0, this, 2, null) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        W2 w20 = (W2)this.L$1;
                        W2 w21 = (W2)this.L$0;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                W2 w22 = CafeScrollableState.this.getTopAppBarState();
                if(w22 != null) {
                    g g0 = h.AnimationState$default(w22.getHeightOffset(), 0.0f, 0L, 0L, false, 30, null);
                    b b0 = new b(w22, 2);
                    this.L$0 = w22;
                    this.L$1 = null;
                    this.I$0 = 0;
                    this.label = 2;
                    if(SuspendAnimationKt.animateTo$default(g0, O7.a.boxFloat(0.0f), null, false, b0, this, 6, null) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
            }

            private static final L invokeSuspend$lambda$1$lambda$0(W2 w20, androidx.compose.animation.core.d d0) {
                w20.setHeightOffset(((Number)d0.getValue()).floatValue());
                return L.INSTANCE;
            }
        };
        l.launch$default(this.a, null, null, cafeScrollableState$scrollTop$10, 3, null);
    }

    public final void stopScroll() {
        net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState.stopScroll.1 cafeScrollableState$stopScroll$10 = new p(null) {
            int label;

            {
                CafeScrollableState.this = cafeScrollableState0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState.stopScroll.1(CafeScrollableState.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState.stopScroll.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return ScrollExtensionsKt.stopScroll$default(CafeScrollableState.this.getLazyListState(), null, this, 1, null) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        l.launch$default(this.a, null, null, cafeScrollableState$stopScroll$10, 3, null);
    }
}

