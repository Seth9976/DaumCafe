package androidx.glance.appwidget.lazy;

import U7.l;
import U7.q;
import U7.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public interface LazyVerticalGridScope {
    public static final m Companion = null;
    public static final long UnspecifiedItemId = 0x8000000000000000L;

    static {
        LazyVerticalGridScope.Companion = m.a;
    }

    void item(long arg1, q arg2);

    static void item$default(LazyVerticalGridScope lazyVerticalGridScope0, long v, q q0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if((v1 & 1) != 0) {
            v = 0x8000000000000000L;
        }
        ((LazyVerticalGridKt.applyVerticalGridScope.listScopeImpl.1)lazyVerticalGridScope0).item(v, q0);
    }

    void items(int arg1, l arg2, r arg3);

    static void items$default(LazyVerticalGridScope lazyVerticalGridScope0, int v, l l0, r r0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if((v1 & 2) != 0) {
            l0 = androidx.glance.appwidget.lazy.LazyVerticalGridScope.items.1.INSTANCE;
        }
        ((LazyVerticalGridKt.applyVerticalGridScope.listScopeImpl.1)lazyVerticalGridScope0).items(v, l0, r0);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "invoke", "(I)Ljava/lang/Long;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.appwidget.lazy.LazyVerticalGridScope.items.1 extends Lambda implements l {
            public static final androidx.glance.appwidget.lazy.LazyVerticalGridScope.items.1 INSTANCE;

            static {
                androidx.glance.appwidget.lazy.LazyVerticalGridScope.items.1.INSTANCE = new androidx.glance.appwidget.lazy.LazyVerticalGridScope.items.1();
            }

            public androidx.glance.appwidget.lazy.LazyVerticalGridScope.items.1() {
                super(1);
            }

            public final Long invoke(int v) {
                return 0x8000000000000000L;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }

    }
}

