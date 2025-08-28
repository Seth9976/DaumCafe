package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.t;
import androidx.compose.ui.layout.P0;
import androidx.compose.ui.node.LayoutNode;
import kotlin.collections.s0;

public final class h implements t {
    public static final int $stable;
    public final LazyListState a;
    public final int b;

    public h(LazyListState lazyListState0, int v) {
        super();
        this.a = lazyListState0;
        this.b = v;
    }

    public final int getBeyondBoundsItemCount() {
        return this.b;
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public int getFirstPlacedIndex() {
        return Math.max(0, this.a.getFirstVisibleItemIndex() - this.b);
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public boolean getHasVisibleItems() {
        return !((o)this.a.getLayoutInfo()).getVisibleItemsInfo().isEmpty();
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public int getItemCount() {
        return ((o)this.a.getLayoutInfo()).getTotalItemsCount();
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public int getLastPlacedIndex() {
        return Math.min(this.getItemCount() - 1, ((p)(((k)s0.last(((o)this.a.getLayoutInfo()).getVisibleItemsInfo())))).getIndex() + this.b);
    }

    public final LazyListState getState() {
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

