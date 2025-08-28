package androidx.compose.foundation.pager;

import U7.p;
import androidx.compose.foundation.lazy.layout.J;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt;
import androidx.compose.foundation.lazy.layout.N;
import androidx.compose.foundation.lazy.layout.g;
import androidx.compose.foundation.lazy.layout.i0;
import androidx.compose.foundation.lazy.layout.v;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class PagerLazyLayoutItemProvider implements J {
    public static final int $stable;
    public final PagerState a;
    public final v b;
    public final N c;
    public final androidx.compose.foundation.pager.v d;

    public PagerLazyLayoutItemProvider(PagerState pagerState0, v v0, N n0) {
        super();
        this.a = pagerState0;
        this.b = v0;
        this.c = n0;
        this.d = androidx.compose.foundation.pager.v.INSTANCE;
    }

    @Override  // androidx.compose.foundation.lazy.layout.J
    public void Item(int v, Object object0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(-1201380429);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(object0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(this) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            LazyLayoutPinnableItemKt.LazyLayoutPinnableItem(object0, v, this.a.getPinnedPages$foundation_release(), b.rememberComposableLambda(1142237095, true, new p(v) {
                final int $index;

                {
                    PagerLazyLayoutItemProvider.this = pagerLazyLayoutItemProvider0;
                    this.$index = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    g g0 = ((i0)PagerLazyLayoutItemProvider.this.b.getIntervals()).get(this.$index);
                    ((n)g0.getValue()).getItem().invoke(PagerLazyLayoutItemProvider.this.d, ((int)(this.$index - g0.getStartIndex())), o0, 0);
                }
            }, o1, 54), o1, v2 >> 3 & 14 | 0xC00 | v2 << 3 & 0x70);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, object0, v1) {
                final int $$changed;
                final int $index;
                final Object $key;
                final PagerLazyLayoutItemProvider $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = pagerLazyLayoutItemProvider0;
                    this.$index = v;
                    this.$key = object0;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.Item(this.$index, this.$key, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof PagerLazyLayoutItemProvider ? A.areEqual(this.b, ((PagerLazyLayoutItemProvider)object0).b) : false;
    }

    @Override  // androidx.compose.foundation.lazy.layout.J
    public Object getContentType(int v) {
        return J.super.getContentType(v);
    }

    @Override  // androidx.compose.foundation.lazy.layout.J
    public int getIndex(Object object0) {
        return this.c.getIndex(object0);
    }

    @Override  // androidx.compose.foundation.lazy.layout.J
    public int getItemCount() {
        return this.b.getItemCount();
    }

    @Override  // androidx.compose.foundation.lazy.layout.J
    public Object getKey(int v) {
        Object object0 = this.c.getKey(v);
        return object0 == null ? this.b.getKey(v) : object0;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }
}

