package androidx.compose.foundation.lazy;

import U7.l;
import U7.q;
import U7.r;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.Lambda;

public interface LazyListScope {
    static void access$item$jd(LazyListScope lazyListScope0, Object object0, q q0) {
        lazyListScope0.super.item(object0, q0);
    }

    static void access$item$jd(LazyListScope lazyListScope0, Object object0, Object object1, q q0) {
        lazyListScope0.super.item(object0, object1, q0);
    }

    static void access$items$jd(LazyListScope lazyListScope0, int v, l l0, l l1, r r0) {
        lazyListScope0.super.items(v, l0, l1, r0);
    }

    static void access$items$jd(LazyListScope lazyListScope0, int v, l l0, r r0) {
        lazyListScope0.super.items(v, l0, r0);
    }

    @f
    default void item(Object object0, q q0) {
        ((LazyListIntervalContent)this).item(object0, null, q0);
    }

    default void item(Object object0, Object object1, q q0) {
        throw new IllegalStateException("The method is not implemented");
    }

    static void item$default(LazyListScope lazyListScope0, Object object0, q q0, int v, Object object1) {
        if(object1 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if((v & 1) != 0) {
            object0 = null;
        }
        ((LazyListIntervalContent)lazyListScope0).item(object0, q0);
    }

    static void item$default(LazyListScope lazyListScope0, Object object0, Object object1, q q0, int v, Object object2) {
        if(object2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if((v & 1) != 0) {
            object0 = null;
        }
        if((v & 2) != 0) {
            object1 = null;
        }
        ((LazyListIntervalContent)lazyListScope0).item(object0, object1, q0);
    }

    default void items(int v, l l0, l l1, r r0) {
        throw new IllegalStateException("The method is not implemented");
    }

    @f
    default void items(int v, l l0, r r0) {
        ((LazyListIntervalContent)this).items(v, l0, androidx.compose.foundation.lazy.LazyListScope.items.2.INSTANCE, r0);

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.lazy.LazyListScope.items.2 extends Lambda implements l {
            public static final androidx.compose.foundation.lazy.LazyListScope.items.2 INSTANCE;

            static {
                androidx.compose.foundation.lazy.LazyListScope.items.2.INSTANCE = new androidx.compose.foundation.lazy.LazyListScope.items.2();
            }

            public androidx.compose.foundation.lazy.LazyListScope.items.2() {
                super(1);
            }

            public final Object invoke(int v) {
                return null;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }

    }

    static void items$default(LazyListScope lazyListScope0, int v, l l0, l l1, r r0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if((v1 & 2) != 0) {
            l0 = null;
        }
        if((v1 & 4) != 0) {
            l1 = androidx.compose.foundation.lazy.LazyListScope.items.1.INSTANCE;
        }
        ((LazyListIntervalContent)lazyListScope0).items(v, l0, l1, r0);

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.lazy.LazyListScope.items.1 extends Lambda implements l {
            public static final androidx.compose.foundation.lazy.LazyListScope.items.1 INSTANCE;

            static {
                androidx.compose.foundation.lazy.LazyListScope.items.1.INSTANCE = new androidx.compose.foundation.lazy.LazyListScope.items.1();
            }

            public androidx.compose.foundation.lazy.LazyListScope.items.1() {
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

    static void items$default(LazyListScope lazyListScope0, int v, l l0, r r0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if((v1 & 2) != 0) {
            l0 = null;
        }
        ((LazyListIntervalContent)lazyListScope0).items(v, l0, r0);
    }

    void stickyHeader(Object arg1, Object arg2, q arg3);

    static void stickyHeader$default(LazyListScope lazyListScope0, Object object0, Object object1, q q0, int v, Object object2) {
        if(object2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stickyHeader");
        }
        if((v & 1) != 0) {
            object0 = null;
        }
        if((v & 2) != 0) {
            object1 = null;
        }
        ((LazyListIntervalContent)lazyListScope0).stickyHeader(object0, object1, q0);
    }
}

