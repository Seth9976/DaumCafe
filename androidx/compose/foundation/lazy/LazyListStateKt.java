package androidx.compose.foundation.lazy;

import U7.a;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.i;
import g0.d;
import g0.g;
import kotlin.collections.h0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.W;

public abstract class LazyListStateKt {
    public static final float a;
    public static final o b;

    static {
        LazyListStateKt.a = 1.0f;
        LazyListStateKt.b = new o(null, 0, false, 0.0f, new y(), 0.0f, false, W.CoroutineScope(EmptyCoroutineContext.INSTANCE), g.Density$default(1.0f, 0.0f, 2, null), d.Constraints$default(0, 0, 0, 0, 15, null), h0.emptyList(), 0, 0, 0, false, Orientation.Vertical, 0, 0, null);
    }

    public static final float access$getDeltaThresholdForScrollAnimation$p() {
        return LazyListStateKt.a;
    }

    public static final o access$getEmptyLazyListMeasureResult$p() {
        return LazyListStateKt.b;
    }

    public static final LazyListState rememberLazyListState(int v, int v1, s s0, androidx.compose.runtime.o o0, int v2, int v3) {
        s s1;
        int v4 = 0;
        int v5 = (v3 & 1) == 0 ? v : 0;
        int v6 = (v3 & 2) == 0 ? v1 : 0;
        if((v3 & 4) == 0) {
            s1 = s0;
        }
        else {
            Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
            if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = t.LazyListPrefetchStrategy$default(0, 1, null);
                ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
            }
            s1 = (s)object0;
        }
        Object[] arr_object = {s1};
        i i0 = LazyListState.Companion.saver$foundation_release(s1);
        int v7 = ((v2 & 14 ^ 6) <= 4 || !((androidx.compose.runtime.s)o0).changed(v5)) && (v2 & 6) != 4 ? 0 : 1;
        int v8 = ((v2 & 0x70 ^ 0x30) <= 0x20 || !((androidx.compose.runtime.s)o0).changed(v6)) && (v2 & 0x30) != 0x20 ? 0 : 1;
        if((v2 & 0x380 ^ 0x180) > 0x100 && ((androidx.compose.runtime.s)o0).changedInstance(s1) || (v2 & 0x180) == 0x100) {
            v4 = 1;
        }
        Object object1 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((v7 | v8 | v4) != 0 || object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object1 = new a(v5, v6, s1) {
                final int $initialFirstVisibleItemIndex;
                final int $initialFirstVisibleItemScrollOffset;
                final s $prefetchStrategy;

                {
                    this.$initialFirstVisibleItemIndex = v;
                    this.$initialFirstVisibleItemScrollOffset = v1;
                    this.$prefetchStrategy = s0;
                    super(0);
                }

                public final LazyListState invoke() {
                    return new LazyListState(this.$initialFirstVisibleItemIndex, this.$initialFirstVisibleItemScrollOffset, this.$prefetchStrategy);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object1);
        }
        return (LazyListState)RememberSaveableKt.rememberSaveable(arr_object, i0, null, ((a)object1), ((androidx.compose.runtime.s)o0), 0, 4);
    }

    public static final LazyListState rememberLazyListState(int v, int v1, androidx.compose.runtime.o o0, int v2, int v3) {
        int v4 = 0;
        if((v3 & 1) != 0) {
            v = 0;
        }
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        i i0 = LazyListState.Companion.getSaver();
        int v5 = ((v2 & 14 ^ 6) <= 4 || !((androidx.compose.runtime.s)o0).changed(v)) && (v2 & 6) != 4 ? 0 : 1;
        if((v2 & 0x70 ^ 0x30) > 0x20 && ((androidx.compose.runtime.s)o0).changed(v1) || (v2 & 0x30) == 0x20) {
            v4 = 1;
        }
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((v5 | v4) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object0 = new a(v, v1) {
                final int $initialFirstVisibleItemIndex;
                final int $initialFirstVisibleItemScrollOffset;

                {
                    this.$initialFirstVisibleItemIndex = v;
                    this.$initialFirstVisibleItemScrollOffset = v1;
                    super(0);
                }

                public final LazyListState invoke() {
                    return new LazyListState(this.$initialFirstVisibleItemIndex, this.$initialFirstVisibleItemScrollOffset);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        return (LazyListState)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((a)object0), ((androidx.compose.runtime.s)o0), 0, 4);
    }
}

