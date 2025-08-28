package androidx.compose.foundation.lazy.staggeredgrid;

import U7.l;
import U7.q;
import U7.r;
import androidx.compose.foundation.lazy.layout.h;
import androidx.compose.foundation.lazy.layout.i0;
import androidx.compose.foundation.lazy.layout.v;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;

public final class LazyStaggeredGridIntervalContent extends v implements LazyStaggeredGridScope {
    public static final int $stable = 8;
    public final i0 a;
    public final z b;

    public LazyStaggeredGridIntervalContent(l l0) {
        super();
        this.a = new i0();
        this.b = new z(this.getIntervals());
        l0.invoke(this);
    }

    @Override  // androidx.compose.foundation.lazy.layout.v
    public h getIntervals() {
        return this.getIntervals();
    }

    public i0 getIntervals() {
        return this.a;
    }

    public final z getSpanProvider() {
        return this.b;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope
    public void item(Object object0, Object object1, F f0, q q0) {
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent.item.3.1 lazyStaggeredGridIntervalContent$item$3$10 = null;
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent.item.1.1 lazyStaggeredGridIntervalContent$item$1$10 = object0 == null ? null : new l() {
            final Object $key;

            {
                this.$key = object0;
                super(1);
            }

            public final Object invoke(int v) {
                return this.$key;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent.item.2 lazyStaggeredGridIntervalContent$item$20 = new l() {
            final Object $contentType;

            {
                this.$contentType = object0;
                super(1);
            }

            public final Object invoke(int v) {
                return this.$contentType;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        if(f0 != null) {
            lazyStaggeredGridIntervalContent$item$3$10 = new l() {
                final F $span;

                {
                    this.$span = f0;
                    super(1);
                }

                public final F invoke(int v) {
                    return this.$span;
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((Number)object0).intValue());
                }
            };
        }
        this.items(1, lazyStaggeredGridIntervalContent$item$1$10, lazyStaggeredGridIntervalContent$item$20, lazyStaggeredGridIntervalContent$item$3$10, b.composableLambdaInstance(0x273583E4, true, new r() {
            final q $content;

            {
                this.$content = q0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((androidx.compose.foundation.lazy.staggeredgrid.h)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.staggeredgrid.h h0, int v, o o0, int v1) {
                if((v1 & 6) == 0) {
                    v1 |= (((s)o0).changed(h0) ? 4 : 2);
                }
                if((v1 & 0x83) == 130 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$content.invoke(h0, o0, ((int)(v1 & 14)));
            }
        }));
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope
    public void items(int v, l l0, l l1, l l2, r r0) {
        this.getIntervals().addInterval(v, new e(l0, l1, l2, r0));
    }
}

