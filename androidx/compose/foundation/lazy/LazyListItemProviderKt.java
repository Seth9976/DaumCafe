package androidx.compose.foundation.lazy;

import U7.a;
import U7.l;
import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.reflect.u;

public abstract class LazyListItemProviderKt {
    public static final a rememberLazyListItemProviderLambda(LazyListState lazyListState0, l l0, o o0, int v) {
        a2 a20 = N1.rememberUpdatedState(l0, o0, v >> 3 & 14);
        boolean z = (v & 14 ^ 6) > 4 && ((s)o0).changed(lazyListState0) || (v & 6) == 4;
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            c c0 = new c();
            a2 a21 = N1.derivedStateOf(N1.referentialEqualityPolicy(), new a(a20) {
                final a2 $latestContent;

                {
                    this.$latestContent = a20;
                    super(0);
                }

                public final LazyListIntervalContent invoke() {
                    return new LazyListIntervalContent(((l)this.$latestContent.getValue()));
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            });
            object0 = new PropertyReference0Impl(N1.derivedStateOf(N1.referentialEqualityPolicy(), new a(a21, lazyListState0, c0) {
                final a2 $intervalContentState;
                final c $scope;
                final LazyListState $state;

                {
                    this.$intervalContentState = a20;
                    this.$state = lazyListState0;
                    this.$scope = c0;
                    super(0);
                }

                public final LazyListItemProviderImpl invoke() {
                    LazyListIntervalContent lazyListIntervalContent0 = (LazyListIntervalContent)this.$intervalContentState.getValue();
                    NearestRangeKeyIndexMap nearestRangeKeyIndexMap0 = new NearestRangeKeyIndexMap(this.$state.getNearestRange$foundation_release(), lazyListIntervalContent0);
                    return new LazyListItemProviderImpl(this.$state, lazyListIntervalContent0, this.$scope, nearestRangeKeyIndexMap0);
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

