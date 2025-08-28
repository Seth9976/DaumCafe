package androidx.compose.foundation.lazy.staggeredgrid;

import U7.p;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt;
import androidx.compose.foundation.lazy.layout.N;
import androidx.compose.foundation.lazy.layout.i0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class LazyStaggeredGridItemProviderImpl implements g {
    public final LazyStaggeredGridState a;
    public final LazyStaggeredGridIntervalContent b;
    public final N c;

    public LazyStaggeredGridItemProviderImpl(LazyStaggeredGridState lazyStaggeredGridState0, LazyStaggeredGridIntervalContent lazyStaggeredGridIntervalContent0, N n0) {
        super();
        this.a = lazyStaggeredGridState0;
        this.b = lazyStaggeredGridIntervalContent0;
        this.c = n0;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.g
    public void Item(int v, Object object0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0x54F8916);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(object0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(this) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            LazyLayoutPinnableItemKt.LazyLayoutPinnableItem(object0, v, this.a.getPinnedItems$foundation_release(), b.rememberComposableLambda(608834466, true, new p(v) {
                final int $index;

                {
                    LazyStaggeredGridItemProviderImpl.this = lazyStaggeredGridItemProviderImpl0;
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
                    androidx.compose.foundation.lazy.layout.g g0 = ((i0)LazyStaggeredGridItemProviderImpl.this.b.getIntervals()).get(this.$index);
                    ((e)g0.getValue()).getItem().invoke(i.INSTANCE, ((int)(this.$index - g0.getStartIndex())), o0, 6);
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
                final LazyStaggeredGridItemProviderImpl $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = lazyStaggeredGridItemProviderImpl0;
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
        return object0 instanceof LazyStaggeredGridItemProviderImpl ? A.areEqual(this.b, ((LazyStaggeredGridItemProviderImpl)object0).b) : false;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.g
    public Object getContentType(int v) {
        return this.b.getContentType(v);
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.g
    public int getIndex(Object object0) {
        return this.getKeyIndexMap().getIndex(object0);
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.g
    public int getItemCount() {
        return this.b.getItemCount();
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.g
    public Object getKey(int v) {
        Object object0 = this.getKeyIndexMap().getKey(v);
        return object0 == null ? this.b.getKey(v) : object0;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.g
    public N getKeyIndexMap() {
        return this.c;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.g
    public z getSpanProvider() {
        return this.b.getSpanProvider();
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }
}

