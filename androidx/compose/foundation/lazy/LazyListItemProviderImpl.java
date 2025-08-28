package androidx.compose.foundation.lazy;

import U7.p;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt;
import androidx.compose.foundation.lazy.layout.N;
import androidx.compose.foundation.lazy.layout.g;
import androidx.compose.foundation.lazy.layout.i0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class LazyListItemProviderImpl implements l {
    public final LazyListState a;
    public final LazyListIntervalContent b;
    public final c c;
    public final N d;

    public LazyListItemProviderImpl(LazyListState lazyListState0, LazyListIntervalContent lazyListIntervalContent0, c c0, N n0) {
        super();
        this.a = lazyListState0;
        this.b = lazyListIntervalContent0;
        this.c = c0;
        this.d = n0;
    }

    @Override  // androidx.compose.foundation.lazy.l
    public void Item(int v, Object object0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xE46FF536);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(object0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(this) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            LazyLayoutPinnableItemKt.LazyLayoutPinnableItem(object0, v, this.a.getPinnedItems$foundation_release(), b.rememberComposableLambda(0xCED7AFC2, true, new p(v) {
                final int $index;

                {
                    LazyListItemProviderImpl.this = lazyListItemProviderImpl0;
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
                    g g0 = ((i0)LazyListItemProviderImpl.this.b.getIntervals()).get(this.$index);
                    ((j)g0.getValue()).getItem().invoke(LazyListItemProviderImpl.this.getItemScope(), ((int)(this.$index - g0.getStartIndex())), o0, 0);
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
                final LazyListItemProviderImpl $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = lazyListItemProviderImpl0;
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
        return object0 instanceof LazyListItemProviderImpl ? A.areEqual(this.b, ((LazyListItemProviderImpl)object0).b) : false;
    }

    @Override  // androidx.compose.foundation.lazy.l
    public Object getContentType(int v) {
        return this.b.getContentType(v);
    }

    @Override  // androidx.compose.foundation.lazy.l
    public List getHeaderIndexes() {
        return this.b.getHeaderIndexes();
    }

    @Override  // androidx.compose.foundation.lazy.l
    public int getIndex(Object object0) {
        return this.getKeyIndexMap().getIndex(object0);
    }

    @Override  // androidx.compose.foundation.lazy.l
    public int getItemCount() {
        return this.b.getItemCount();
    }

    @Override  // androidx.compose.foundation.lazy.l
    public c getItemScope() {
        return this.c;
    }

    @Override  // androidx.compose.foundation.lazy.l
    public Object getKey(int v) {
        Object object0 = this.getKeyIndexMap().getKey(v);
        return object0 == null ? this.b.getKey(v) : object0;
    }

    @Override  // androidx.compose.foundation.lazy.l
    public N getKeyIndexMap() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }
}

