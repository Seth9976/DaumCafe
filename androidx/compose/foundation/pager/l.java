package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.t;
import androidx.compose.ui.layout.P0;
import androidx.compose.ui.node.LayoutNode;
import kotlin.collections.s0;

public final class l implements t {
    public static final int $stable;
    public final PagerState a;
    public final int b;

    public l(PagerState pagerState0, int v) {
        super();
        this.a = pagerState0;
        this.b = v;
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public int getFirstPlacedIndex() {
        return Math.max(0, this.a.getFirstVisiblePage$foundation_release() - this.b);
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public boolean getHasVisibleItems() {
        return !((androidx.compose.foundation.pager.t)this.a.getLayoutInfo()).getVisiblePagesInfo().isEmpty();
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public int getItemCount() {
        return this.a.getPageCount();
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public int getLastPlacedIndex() {
        return Math.min(this.getItemCount() - 1, ((f)(((g)s0.last(((androidx.compose.foundation.pager.t)this.a.getLayoutInfo()).getVisiblePagesInfo())))).getIndex() + this.b);
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public void remeasure() {
        P0 p00 = this.a.getRemeasurement$foundation_release();
        if(p00 != null) {
            ((LayoutNode)p00).forceRemeasure();
        }
    }
}

