package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.t;
import androidx.compose.ui.layout.P0;
import androidx.compose.ui.node.LayoutNode;
import kotlin.collections.s0;

public final class i implements t {
    public static final int $stable;
    public final LazyGridState a;

    public i(LazyGridState lazyGridState0) {
        super();
        this.a = lazyGridState0;
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public int getFirstPlacedIndex() {
        return this.a.getFirstVisibleItemIndex();
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public boolean getHasVisibleItems() {
        return !((u)this.a.getLayoutInfo()).getVisibleItemsInfo().isEmpty();
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public int getItemCount() {
        return ((u)this.a.getLayoutInfo()).getTotalItemsCount();
    }

    @Override  // androidx.compose.foundation.lazy.layout.t
    public int getLastPlacedIndex() {
        return ((v)(((m)s0.last(((u)this.a.getLayoutInfo()).getVisibleItemsInfo())))).getIndex();
    }

    public final LazyGridState getState() {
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

