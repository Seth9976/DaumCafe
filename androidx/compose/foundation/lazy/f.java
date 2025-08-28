package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.gestures.S;
import androidx.compose.foundation.lazy.layout.j;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public final class f implements j {
    public static final int $stable;
    public final LazyListState a;

    public f(LazyListState lazyListState0) {
        super();
        this.a = lazyListState0;
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public float calculateDistanceTo(int v) {
        Object object0;
        o o0 = (o)this.a.getLayoutInfo();
        if(o0.getVisibleItemsInfo().isEmpty()) {
            return 0.0f;
        }
        List list0 = o0.getVisibleItemsInfo();
        int v1 = list0.size();
        for(int v3 = 0; true; ++v3) {
            object0 = null;
            if(v3 >= v1) {
                break;
            }
            Object object1 = list0.get(v3);
            if(((p)(((k)object1))).getIndex() == v) {
                object0 = object1;
                break;
            }
        }
        if(((k)object0) == null) {
            List list1 = o0.getVisibleItemsInfo();
            int v4 = list1.size();
            int v5 = 0;
            for(int v2 = 0; v2 < v4; ++v2) {
                v5 += ((p)(((k)list1.get(v2)))).getSize();
            }
            return ((float)((v - this.getFirstVisibleItemIndex()) * (o0.getMainAxisItemSpacing() + v5 / list1.size()))) - ((float)this.getFirstVisibleItemScrollOffset());
        }
        return (float)((p)(((k)object0))).getOffset();
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public int getFirstVisibleItemIndex() {
        return this.a.getFirstVisibleItemIndex();
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public int getFirstVisibleItemScrollOffset() {
        return this.a.getFirstVisibleItemScrollOffset();
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public int getItemCount() {
        return ((o)this.a.getLayoutInfo()).getTotalItemsCount();
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public int getLastVisibleItemIndex() {
        k k0 = (k)s0.lastOrNull(((o)this.a.getLayoutInfo()).getVisibleItemsInfo());
        return k0 == null ? 0 : ((p)k0).getIndex();
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public Object scroll(U7.p p0, d d0) {
        Object object0 = S.scroll$default(this.a, null, p0, d0, 1, null);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public void snapToItem(J j0, int v, int v1) {
        this.a.snapToItemIndexInternal$foundation_release(v, v1, true);
    }
}

