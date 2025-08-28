package androidx.compose.foundation.lazy.grid;

import U7.l;
import U7.p;
import U7.q;
import U7.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public interface LazyGridScope {
    void item(Object arg1, l arg2, Object arg3, q arg4);

    static void item$default(LazyGridScope lazyGridScope0, Object object0, l l0, Object object1, q q0, int v, Object object2) {
        if(object2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if((v & 1) != 0) {
            object0 = null;
        }
        if((v & 2) != 0) {
            l0 = null;
        }
        if((v & 4) != 0) {
            object1 = null;
        }
        ((LazyGridIntervalContent)lazyGridScope0).item(object0, l0, object1, q0);
    }

    void items(int arg1, l arg2, p arg3, l arg4, r arg5);

    static void items$default(LazyGridScope lazyGridScope0, int v, l l0, p p0, l l1, r r0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if((v1 & 8) != 0) {
            l1 = androidx.compose.foundation.lazy.grid.LazyGridScope.items.1.INSTANCE;
        }
        ((LazyGridIntervalContent)lazyGridScope0).items(v, ((v1 & 2) == 0 ? l0 : null), ((v1 & 4) == 0 ? p0 : null), l1, r0);

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.lazy.grid.LazyGridScope.items.1 extends Lambda implements l {
            public static final androidx.compose.foundation.lazy.grid.LazyGridScope.items.1 INSTANCE;

            static {
                androidx.compose.foundation.lazy.grid.LazyGridScope.items.1.INSTANCE = new androidx.compose.foundation.lazy.grid.LazyGridScope.items.1();
            }

            public androidx.compose.foundation.lazy.grid.LazyGridScope.items.1() {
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

