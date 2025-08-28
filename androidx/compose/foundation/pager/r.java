package androidx.compose.foundation.pager;

import U7.p;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.gestures.S;
import androidx.compose.foundation.lazy.layout.j;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public final class r implements j {
    public final PagerState a;

    public r(PagerState pagerState0) {
        super();
        this.a = pagerState0;
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public float calculateDistanceTo(int v) {
        Object object0;
        PagerState pagerState0 = this.a;
        List list0 = ((t)pagerState0.getLayoutInfo()).getVisiblePagesInfo();
        int v1 = list0.size();
        for(int v2 = 0; true; ++v2) {
            object0 = null;
            if(v2 >= v1) {
                break;
            }
            Object object1 = list0.get(v2);
            if(((f)(((g)object1))).getIndex() == v) {
                object0 = object1;
                break;
            }
        }
        if(((g)object0) == null) {
            int v3 = pagerState0.getCurrentPage();
            int v4 = pagerState0.getPageSize$foundation_release();
            return ((float)(v - v3)) * ((float)(pagerState0.getPageSpacing$foundation_release() + v4)) - pagerState0.getCurrentPageOffsetFraction() * ((float)pagerState0.getPageSizeWithSpacing$foundation_release());
        }
        return (float)((f)(((g)object0))).getOffset();
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public int getFirstVisibleItemIndex() {
        return this.a.getFirstVisiblePage$foundation_release();
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public int getFirstVisibleItemScrollOffset() {
        return this.a.getFirstVisiblePageOffset$foundation_release();
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public int getItemCount() {
        return this.a.getPageCount();
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public int getLastVisibleItemIndex() {
        return ((f)(((g)s0.last(((t)this.a.getLayoutInfo()).getVisiblePagesInfo())))).getIndex();
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public Object scroll(p p0, d d0) {
        Object object0 = S.scroll$default(this.a, null, p0, d0, 1, null);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // androidx.compose.foundation.lazy.layout.j
    public void snapToItem(J j0, int v, int v1) {
        float f = ((float)v1) / ((float)this.a.getPageSizeWithSpacing$foundation_release());
        this.a.snapToItem$foundation_release(v, f, true);
    }
}

