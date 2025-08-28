package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.e0;
import androidx.compose.ui.semantics.b;
import g0.A;
import kotlin.L;
import kotlin.coroutines.intrinsics.a;

public final class d implements e0 {
    public final PagerState a;
    public final boolean b;

    public d(PagerState pagerState0, boolean z) {
        super();
        this.a = pagerState0;
        this.b = z;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.foundation.lazy.layout.e0
    public b collectionInfo() {
        return this.b ? new b(this.a.getPageCount(), 1) : new b(1, this.a.getPageCount());
    }

    @Override  // androidx.compose.foundation.lazy.layout.e0
    public int getContentPadding() {
        int v = ((t)this.a.getLayoutInfo()).getBeforeContentPadding();
        return ((t)this.a.getLayoutInfo()).getAfterContentPadding() + v;
    }

    @Override  // androidx.compose.foundation.lazy.layout.e0
    public float getMaxScrollOffset() {
        return (float)PagerStateKt.calculateNewMaxScrollOffset(this.a.getLayoutInfo(), this.a.getPageCount());
    }

    @Override  // androidx.compose.foundation.lazy.layout.e0
    public float getScrollOffset() {
        return (float)x.currentAbsoluteScrollOffset(this.a);
    }

    @Override  // androidx.compose.foundation.lazy.layout.e0
    public int getViewport() {
        return ((t)this.a.getLayoutInfo()).getOrientation() == Orientation.Vertical ? A.getHeight-impl(((t)this.a.getLayoutInfo()).getViewportSize-YbymL2g()) : A.getWidth-impl(((t)this.a.getLayoutInfo()).getViewportSize-YbymL2g());
    }

    @Override  // androidx.compose.foundation.lazy.layout.e0
    public Object scrollToItem(int v, kotlin.coroutines.d d0) {
        Object object0 = PagerState.scrollToPage$default(this.a, v, 0.0f, d0, 2, null);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

