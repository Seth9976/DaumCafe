package androidx.compose.foundation.lazy.staggeredgrid;

import U7.l;
import U7.q;
import U7.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public interface LazyStaggeredGridScope {
    void item(Object arg1, Object arg2, F arg3, q arg4);

    static void item$default(LazyStaggeredGridScope lazyStaggeredGridScope0, Object object0, Object object1, F f0, q q0, int v, Object object2) {
        if(object2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if((v & 1) != 0) {
            object0 = null;
        }
        if((v & 2) != 0) {
            object1 = null;
        }
        if((v & 4) != 0) {
            f0 = null;
        }
        ((LazyStaggeredGridIntervalContent)lazyStaggeredGridScope0).item(object0, object1, f0, q0);
    }

    void items(int arg1, l arg2, l arg3, l arg4, r arg5);

    static void items$default(LazyStaggeredGridScope lazyStaggeredGridScope0, int v, l l0, l l1, l l2, r r0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if((v1 & 4) != 0) {
            l1 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope.items.1.INSTANCE;
        }
        ((LazyStaggeredGridIntervalContent)lazyStaggeredGridScope0).items(v, ((v1 & 2) == 0 ? l0 : null), l1, ((v1 & 8) == 0 ? l2 : null), r0);

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope.items.1 extends Lambda implements l {
            public static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope.items.1 INSTANCE;

            static {
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope.items.1.INSTANCE = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope.items.1();
            }

            public androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope.items.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }

            public final Void invoke(int v) {
                return null;
            }
        }

    }
}

