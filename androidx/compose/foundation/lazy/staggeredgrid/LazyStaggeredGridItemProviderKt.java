package androidx.compose.foundation.lazy.staggeredgrid;

import U7.a;
import U7.l;
import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.reflect.u;

public abstract class LazyStaggeredGridItemProviderKt {
    public static final a rememberStaggeredGridItemProviderLambda(LazyStaggeredGridState lazyStaggeredGridState0, l l0, o o0, int v) {
        a2 a20 = N1.rememberUpdatedState(l0, o0, v >> 3 & 14);
        boolean z = ((s)o0).changed(lazyStaggeredGridState0);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            a2 a21 = N1.derivedStateOf(N1.referentialEqualityPolicy(), new a(a20) {
                final a2 $latestContent;

                {
                    this.$latestContent = a20;
                    super(0);
                }

                public final LazyStaggeredGridIntervalContent invoke() {
                    return new LazyStaggeredGridIntervalContent(((l)this.$latestContent.getValue()));
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            });
            object0 = new PropertyReference0Impl(N1.derivedStateOf(N1.referentialEqualityPolicy(), new a(a21, lazyStaggeredGridState0) {
                final a2 $intervalContentState;
                final LazyStaggeredGridState $state;

                {
                    this.$intervalContentState = a20;
                    this.$state = lazyStaggeredGridState0;
                    super(0);
                }

                public final LazyStaggeredGridItemProviderImpl invoke() {
                    LazyStaggeredGridIntervalContent lazyStaggeredGridIntervalContent0 = (LazyStaggeredGridIntervalContent)this.$intervalContentState.getValue();
                    NearestRangeKeyIndexMap nearestRangeKeyIndexMap0 = new NearestRangeKeyIndexMap(this.$state.getNearestRange$foundation_release(), lazyStaggeredGridIntervalContent0);
                    return new LazyStaggeredGridItemProviderImpl(this.$state, lazyStaggeredGridIntervalContent0, nearestRangeKeyIndexMap0);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            })) {
                {
                    super(object0, a2.class, "value", "getValue()Ljava/lang/Object;", 0);
                }

                @Override  // kotlin.jvm.internal.PropertyReference0Impl
                public Object get() {
                    return ((a2)this.receiver).getValue();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        return (u)object0;
    }
}

