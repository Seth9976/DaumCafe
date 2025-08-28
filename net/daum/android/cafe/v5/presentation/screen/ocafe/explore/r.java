package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import U7.a;
import androidx.compose.foundation.pager.PagerState;

public final class r implements a {
    public final int b;
    public final Object c;

    public r(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        return this.b == 0 ? ((C)this.c).tabsSize() : ((PagerState)this.c).getPageCount();
    }
}

