package androidx.compose.foundation.lazy.staggeredgrid;

import U7.p;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.S;
import androidx.compose.foundation.lazy.layout.j;
import g0.A;
import g0.u;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public final class b implements j {
    public static final int $stable = 8;
    public final LazyStaggeredGridState a;

    public b(LazyStaggeredGridState lazyStaggeredGridState0) {
        super();
        this.a = lazyStaggeredGridState0;
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public float calculateDistanceTo(int v) {
        Object object0;
        LazyStaggeredGridState lazyStaggeredGridState0 = this.a;
        r r0 = (r)lazyStaggeredGridState0.getLayoutInfo();
        if(r0.getVisibleItemsInfo().isEmpty()) {
            return 0.0f;
        }
        List list0 = r0.getVisibleItemsInfo();
        int v1 = list0.size();
        for(int v3 = 0; true; ++v3) {
            object0 = null;
            if(v3 >= v1) {
                break;
            }
            Object object1 = list0.get(v3);
            if(((t)(((f)object1))).getIndex() == v) {
                object0 = object1;
                break;
            }
        }
        if(((f)object0) == null) {
            List list1 = r0.getVisibleItemsInfo();
            int v4 = list1.size();
            int v5 = 0;
            for(int v2 = 0; v2 < v4; ++v2) {
                f f0 = (f)list1.get(v2);
                v5 += (r0.getOrientation() == Orientation.Vertical ? A.getHeight-impl(((t)f0).getSize-YbymL2g()) : A.getWidth-impl(((t)f0).getSize-YbymL2g()));
            }
            int v6 = lazyStaggeredGridState0.getLaneCount$foundation_release();
            return ((float)(r0.getMainAxisItemSpacing() + v5 / list1.size())) * ((float)(v / v6 - this.getFirstVisibleItemIndex() / v6)) - ((float)this.getFirstVisibleItemScrollOffset());
        }
        return r0.getOrientation() == Orientation.Vertical ? ((float)u.getY-impl(((t)(((f)object0))).getOffset-nOcc-ac())) : ((float)u.getX-impl(((t)(((f)object0))).getOffset-nOcc-ac()));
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
        return ((r)this.a.getLayoutInfo()).getTotalItemsCount();
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public int getLastVisibleItemIndex() {
        f f0 = (f)s0.lastOrNull(((r)this.a.getLayoutInfo()).getVisibleItemsInfo());
        return f0 == null ? 0 : ((t)f0).getIndex();
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public Object scroll(p p0, d d0) {
        Object object0 = S.scroll$default(this.a, null, p0, d0, 1, null);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public void snapToItem(J j0, int v, int v1) {
        this.a.snapToItemInternal$foundation_release(v, v1, true);
    }
}

