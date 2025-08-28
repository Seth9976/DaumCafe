package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;

public final class i implements a {
    public final int b;
    public final CafeScrollableState c;

    public i(CafeScrollableState cafeScrollableState0, int v) {
        this.b = v;
        this.c = cafeScrollableState0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                return this.c.getLazyListState().getFirstVisibleItemIndex() <= 0 ? false : true;
            }
            case 1: {
                this.c.scrollTop();
                return L.INSTANCE;
            }
            case 2: {
                return Boolean.valueOf(this.c.isScrollToTop());
            }
            case 3: {
                return this.c.getLazyListState().getFirstVisibleItemIndex() <= 0 ? false : true;
            }
            case 4: {
                this.c.scrollTop();
                return L.INSTANCE;
            }
            default: {
                return Boolean.valueOf(this.c.isScrollToTop());
            }
        }
    }
}

