package androidx.compose.foundation.lazy.grid;

import U7.l;
import U7.p;
import U7.q;
import U7.r;
import androidx.compose.foundation.lazy.layout.h;
import androidx.compose.foundation.lazy.layout.i0;
import androidx.compose.foundation.lazy.layout.v;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.s;
import kotlin.L;

public final class LazyGridIntervalContent extends v implements LazyGridScope {
    public static final int $stable;
    public final LazyGridSpanLayoutProvider a;
    public final i0 b;
    public boolean c;
    public static final p d;

    static {
        new k(null);
        LazyGridIntervalContent.$stable = 8;
        LazyGridIntervalContent.d = LazyGridIntervalContent.Companion.DefaultSpan.1.INSTANCE;
    }

    public LazyGridIntervalContent(l l0) {
        super();
        this.a = new LazyGridSpanLayoutProvider(this);
        this.b = new i0();
        l0.invoke(this);
    }

    public final boolean getHasCustomSpans$foundation_release() {
        return this.c;
    }

    @Override  // androidx.compose.foundation.lazy.layout.v
    public h getIntervals() {
        return this.getIntervals();
    }

    public i0 getIntervals() {
        return this.b;
    }

    public final LazyGridSpanLayoutProvider getSpanLayoutProvider$foundation_release() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.lazy.grid.LazyGridScope
    public void item(Object object0, l l0, Object object1, q q0) {
        i0 i00 = this.getIntervals();
        androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.item.1.1 lazyGridIntervalContent$item$1$10 = object0 == null ? null : new l() {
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
        p p0 = l0 == null ? LazyGridIntervalContent.d : new p() {
            final l $span;

            {
                this.$span = l0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return e.box-impl(this.invoke-_-orMbw(((androidx.compose.foundation.lazy.grid.q)object0), ((Number)object1).intValue()));
            }

            public final long invoke-_-orMbw(androidx.compose.foundation.lazy.grid.q q0, int v) {
                return ((e)this.$span.invoke(q0)).unbox-impl();
            }
        };
        i00.addInterval(1, new j(lazyGridIntervalContent$item$1$10, p0, new l() {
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
        }, b.composableLambdaInstance(0xFDEFEC08, true, new r() {
            final q $content;

            {
                this.$content = q0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((o)object0), ((Number)object1).intValue(), ((androidx.compose.runtime.o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(o o0, int v, androidx.compose.runtime.o o1, int v1) {
                if((v1 & 6) == 0) {
                    v1 |= (((s)o1).changed(o0) ? 4 : 2);
                }
                if((v1 & 0x83) == 130 && ((s)o1).getSkipping()) {
                    ((s)o1).skipToGroupEnd();
                    return;
                }
                this.$content.invoke(o0, o1, ((int)(v1 & 14)));
            }
        })));
        if(l0 != null) {
            this.c = true;
        }
    }

    @Override  // androidx.compose.foundation.lazy.grid.LazyGridScope
    public void items(int v, l l0, p p0, l l1, r r0) {
        this.getIntervals().addInterval(v, new j(l0, (p0 == null ? LazyGridIntervalContent.d : p0), l1, r0));
        if(p0 != null) {
            this.c = true;
        }
    }

    public final void setHasCustomSpans$foundation_release(boolean z) {
        this.c = z;
    }
}

