package androidx.compose.foundation.lazy.grid;

import U7.p;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.S;
import androidx.compose.foundation.lazy.layout.j;
import g0.A;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public final class g implements j {
    public static final int $stable;
    public final LazyGridState a;

    public g(LazyGridState lazyGridState0) {
        super();
        this.a = lazyGridState0;
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public float calculateDistanceTo(int v) {
        Object object0;
        LazyGridState lazyGridState0 = this.a;
        u u0 = (u)lazyGridState0.getLayoutInfo();
        if(u0.getVisibleItemsInfo().isEmpty()) {
            return 0.0f;
        }
        List list0 = u0.getVisibleItemsInfo();
        int v1 = list0.size();
        boolean z = false;
        for(int v2 = 0; true; ++v2) {
            object0 = null;
            if(v2 >= v1) {
                break;
            }
            Object object1 = list0.get(v2);
            if(((v)(((m)object1))).getIndex() == v) {
                object0 = object1;
                break;
            }
        }
        if(((m)object0) == null) {
            int v3 = lazyGridState0.getSlotsPerLine$foundation_release();
            int v4 = 1;
            boolean z1 = u0.getOrientation() == Orientation.Vertical;
            List list1 = u0.getVisibleItemsInfo();
            LazyGridAnimateScrollScope.calculateLineAverageMainAxisSize.lineOf.1 lazyGridAnimateScrollScope$calculateLineAverageMainAxisSize$lineOf$10 = new LazyGridAnimateScrollScope.calculateLineAverageMainAxisSize.lineOf.1(z1, list1);
            int v5 = 0;
            int v6 = 0;
            int v7 = 0;
            while(v5 < list1.size()) {
                int v8 = ((Number)lazyGridAnimateScrollScope$calculateLineAverageMainAxisSize$lineOf$10.invoke(v5)).intValue();
                if(v8 == -1) {
                    ++v5;
                }
                else {
                    int v9 = 0;
                    while(v5 < list1.size() && ((Number)lazyGridAnimateScrollScope$calculateLineAverageMainAxisSize$lineOf$10.invoke(v5)).intValue() == v8) {
                        v9 = Math.max(v9, (z1 ? A.getHeight-impl(((v)(((m)list1.get(v5)))).getSize-YbymL2g()) : A.getWidth-impl(((v)(((m)list1.get(v5)))).getSize-YbymL2g())));
                        ++v5;
                    }
                    v6 += v9;
                    ++v7;
                }
            }
            int v10 = u0.getMainAxisItemSpacing();
            if(v < this.getFirstVisibleItemIndex()) {
                z = true;
            }
            int v11 = this.getFirstVisibleItemIndex();
            if(z) {
                v4 = -1;
            }
            return ((float)(((v3 - 1) * v4 + (v - v11)) / v3 * (v10 + v6 / v7))) - ((float)this.getFirstVisibleItemScrollOffset());
        }
        return u0.getOrientation() == Orientation.Vertical ? ((float)g0.u.getY-impl(((v)(((m)object0))).getOffset-nOcc-ac())) : ((float)g0.u.getX-impl(((v)(((m)object0))).getOffset-nOcc-ac()));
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
        return ((u)this.a.getLayoutInfo()).getTotalItemsCount();
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public int getLastVisibleItemIndex() {
        m m0 = (m)s0.lastOrNull(((u)this.a.getLayoutInfo()).getVisibleItemsInfo());
        return m0 == null ? 0 : ((v)m0).getIndex();
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public Object scroll(p p0, d d0) {
        Object object0 = S.scroll$default(this.a, null, p0, d0, 1, null);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public void snapToItem(J j0, int v, int v1) {
        this.a.snapToItemIndexInternal$foundation_release(v, v1, true);
    }
}

