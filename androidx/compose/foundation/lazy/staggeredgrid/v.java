package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.e0;
import androidx.compose.foundation.lazy.layout.f0;
import androidx.compose.ui.semantics.b;
import g0.A;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public final class v implements e0 {
    public final LazyStaggeredGridState a;

    public v(LazyStaggeredGridState lazyStaggeredGridState0) {
        super();
        this.a = lazyStaggeredGridState0;
    }

    @Override  // androidx.compose.foundation.lazy.layout.e0
    public b collectionInfo() {
        return new b(-1, -1);
    }

    @Override  // androidx.compose.foundation.lazy.layout.e0
    public int getContentPadding() {
        int v = ((r)this.a.getLayoutInfo()).getBeforeContentPadding();
        return ((r)this.a.getLayoutInfo()).getAfterContentPadding() + v;
    }

    @Override  // androidx.compose.foundation.lazy.layout.e0
    public float getMaxScrollOffset() {
        return f0.estimatedLazyMaxScrollOffset(this.a.getFirstVisibleItemIndex(), this.a.getFirstVisibleItemScrollOffset(), this.a.getCanScrollForward());
    }

    @Override  // androidx.compose.foundation.lazy.layout.e0
    public float getScrollOffset() {
        return f0.estimatedLazyScrollOffset(this.a.getFirstVisibleItemIndex(), this.a.getFirstVisibleItemScrollOffset());
    }

    @Override  // androidx.compose.foundation.lazy.layout.e0
    public int getViewport() {
        return ((r)this.a.getLayoutInfo()).getOrientation() == Orientation.Vertical ? A.getHeight-impl(((r)this.a.getLayoutInfo()).getViewportSize-YbymL2g()) : A.getWidth-impl(((r)this.a.getLayoutInfo()).getViewportSize-YbymL2g());
    }

    @Override  // androidx.compose.foundation.lazy.layout.e0
    public Object scrollToItem(int v, d d0) {
        Object object0 = LazyStaggeredGridState.scrollToItem$default(this.a, v, 0, d0, 2, null);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

