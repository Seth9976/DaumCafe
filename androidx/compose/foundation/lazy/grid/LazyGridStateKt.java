package androidx.compose.foundation.lazy.grid;

import U7.a;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.i;
import g0.e;
import g0.g;
import kotlin.collections.h0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.W;

public abstract class LazyGridStateKt {
    public static final u a;

    static {
        L l0 = new L();
        e e0 = g.Density$default(1.0f, 0.0f, 2, null);
        LazyGridStateKt.a = new u(null, 0, false, 0.0f, l0, false, W.CoroutineScope(EmptyCoroutineContext.INSTANCE), e0, 0, LazyGridStateKt.EmptyLazyGridLayoutInfo.2.INSTANCE, h0.emptyList(), 0, 0, 0, false, Orientation.Vertical, 0, 0);
    }

    public static final u access$getEmptyLazyGridLayoutInfo$p() {
        return LazyGridStateKt.a;
    }

    public static final LazyGridState rememberLazyGridState(int v, int v1, A a0, o o0, int v2, int v3) {
        A a1;
        int v4 = 0;
        int v5 = (v3 & 1) == 0 ? v : 0;
        int v6 = (v3 & 2) == 0 ? v1 : 0;
        if((v3 & 4) == 0) {
            a1 = a0;
        }
        else {
            Object object0 = ((s)o0).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = B.LazyGridPrefetchStrategy$default(0, 1, null);
                ((s)o0).updateRememberedValue(object0);
            }
            a1 = (A)object0;
        }
        Object[] arr_object = {a1};
        i i0 = LazyGridState.Companion.saver$foundation_release(a1);
        int v7 = ((v2 & 14 ^ 6) <= 4 || !((s)o0).changed(v5)) && (v2 & 6) != 4 ? 0 : 1;
        int v8 = ((v2 & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(v6)) && (v2 & 0x30) != 0x20 ? 0 : 1;
        if((v2 & 0x380 ^ 0x180) > 0x100 && ((s)o0).changedInstance(a1) || (v2 & 0x180) == 0x100) {
            v4 = 1;
        }
        Object object1 = ((s)o0).rememberedValue();
        if((v7 | v8 | v4) != 0 || object1 == o.Companion.getEmpty()) {
            object1 = new a(v5, v6, a1) {
                final int $initialFirstVisibleItemIndex;
                final int $initialFirstVisibleItemScrollOffset;
                final A $prefetchStrategy;

                {
                    this.$initialFirstVisibleItemIndex = v;
                    this.$initialFirstVisibleItemScrollOffset = v1;
                    this.$prefetchStrategy = a0;
                    super(0);
                }

                public final LazyGridState invoke() {
                    return new LazyGridState(this.$initialFirstVisibleItemIndex, this.$initialFirstVisibleItemScrollOffset, this.$prefetchStrategy);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object1);
        }
        return (LazyGridState)RememberSaveableKt.rememberSaveable(arr_object, i0, null, ((a)object1), ((s)o0), 0, 4);
    }

    public static final LazyGridState rememberLazyGridState(int v, int v1, o o0, int v2, int v3) {
        int v4 = 0;
        if((v3 & 1) != 0) {
            v = 0;
        }
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        i i0 = LazyGridState.Companion.getSaver();
        int v5 = ((v2 & 14 ^ 6) <= 4 || !((s)o0).changed(v)) && (v2 & 6) != 4 ? 0 : 1;
        if((v2 & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(v1) || (v2 & 0x30) == 0x20) {
            v4 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((v5 | v4) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new a(v, v1) {
                final int $initialFirstVisibleItemIndex;
                final int $initialFirstVisibleItemScrollOffset;

                {
                    this.$initialFirstVisibleItemIndex = v;
                    this.$initialFirstVisibleItemScrollOffset = v1;
                    super(0);
                }

                public final LazyGridState invoke() {
                    return new LazyGridState(this.$initialFirstVisibleItemIndex, this.$initialFirstVisibleItemScrollOffset);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        return (LazyGridState)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((a)object0), ((s)o0), 0, 4);
    }
}

