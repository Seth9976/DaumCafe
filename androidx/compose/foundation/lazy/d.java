package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.e0;
import androidx.compose.foundation.lazy.layout.f0;
import androidx.compose.ui.semantics.b;
import g0.A;
import kotlin.L;
import kotlin.coroutines.intrinsics.a;

public final class d implements e0 {
    public final LazyListState a;
    public final boolean b;

    public d(LazyListState lazyListState0, boolean z) {
        super();
        this.a = lazyListState0;
        this.b = z;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.foundation.lazy.layout.e0
    public b collectionInfo() {
        return this.b ? new b(-1, 1) : new b(1, -1);
    }

    @Override  // androidx.compose.foundation.lazy.layout.e0
    public int getContentPadding() {
        int v = ((o)this.a.getLayoutInfo()).getBeforeContentPadding();
        return ((o)this.a.getLayoutInfo()).getAfterContentPadding() + v;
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
        return ((o)this.a.getLayoutInfo()).getOrientation() == Orientation.Vertical ? A.getHeight-impl(((o)this.a.getLayoutInfo()).getViewportSize-YbymL2g()) : A.getWidth-impl(((o)this.a.getLayoutInfo()).getViewportSize-YbymL2g());
    }

    @Override  // androidx.compose.foundation.lazy.layout.e0
    public Object scrollToItem(int v, kotlin.coroutines.d d0) {
        Object object0 = LazyListState.scrollToItem$default(this.a, v, 0, d0, 2, null);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

