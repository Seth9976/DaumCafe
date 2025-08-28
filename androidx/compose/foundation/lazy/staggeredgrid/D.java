package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.t;
import androidx.compose.ui.layout.P0;
import androidx.compose.ui.node.LayoutNode;
import kotlin.collections.s0;

public final class d implements t {
    public static final int $stable = 8;
    public final LazyStaggeredGridState a;

    public d(LazyStaggeredGridState lazyStaggeredGridState0) {
        super();
        this.a = lazyStaggeredGridState0;
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public int getFirstPlacedIndex() {
        return this.a.getFirstVisibleItemIndex();
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public boolean getHasVisibleItems() {
        return !((r)this.a.getLayoutInfo()).getVisibleItemsInfo().isEmpty();
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public int getItemCount() {
        return ((r)this.a.getLayoutInfo()).getTotalItemsCount();
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public int getLastPlacedIndex() {
        return ((androidx.compose.foundation.lazy.staggeredgrid.t)(((f)s0.last(((r)this.a.getLayoutInfo()).getVisibleItemsInfo())))).getIndex();
    }

    public final LazyStaggeredGridState getState() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public void remeasure() {
        P0 p00 = this.a.getRemeasurement$foundation_release();
        if(p00 != null) {
            ((LayoutNode)p00).forceRemeasure();
        }
    }
}

