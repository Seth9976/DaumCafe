package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.i0;
import g0.A;
import g0.g;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.W;

public abstract class LazyStaggeredGridMeasureResultKt {
    public static final r a;

    static {
        int[] arr_v = new int[0];
        s s0 = new s();
        long v = A.Companion.getZero-YbymL2g();
        LazyStaggeredGridMeasureResultKt.a = new r(arr_v, arr_v, 0.0f, s0, false, false, false, new y(arr_v, arr_v), new z(new i0()), g.Density$default(1.0f, 0.0f, 2, null), 0, h0.emptyList(), v, 0, 0, 0, 0, 0, W.CoroutineScope(EmptyCoroutineContext.INSTANCE), null);
    }

    public static final f findVisibleItem(l l0, int v) {
        if(((r)l0).getVisibleItemsInfo().isEmpty()) {
            return null;
        }
        int v1 = ((t)(((f)s0.first(((r)l0).getVisibleItemsInfo())))).getIndex();
        return v > ((t)(((f)s0.last(((r)l0).getVisibleItemsInfo())))).getIndex() || v1 > v ? null : ((f)s0.getOrNull(((r)l0).getVisibleItemsInfo(), h0.binarySearch$default(((r)l0).getVisibleItemsInfo(), 0, 0, new U7.l(v) {
            final int $itemIndex;

            {
                this.$itemIndex = v;
                super(1);
            }

            public final Integer invoke(f f0) {
                return (int)(((t)f0).getIndex() - this.$itemIndex);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((f)object0));
            }
        }, 3, null)));
    }

    public static final r getEmptyLazyStaggeredGridLayoutInfo() {
        return LazyStaggeredGridMeasureResultKt.a;
    }

    public static void getEmptyLazyStaggeredGridLayoutInfo$annotations() {
    }
}

