package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import androidx.compose.foundation.pager.PagerState;

public final class a implements U7.a {
    public final int b;
    public final PagerState c;

    public a(PagerState pagerState0, int v) {
        this.b = v;
        this.c = pagerState0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                float f1 = (float)this.c.getCurrentPage();
                return (float)(this.c.getCurrentPageOffsetFraction() + f1);
            }
            case 1: {
                float f2 = (float)this.c.getCurrentPage();
                return (float)(this.c.getCurrentPageOffsetFraction() + f2);
            }
            default: {
                float f = (float)this.c.getCurrentPage();
                return (float)(this.c.getCurrentPageOffsetFraction() + f);
            }
        }
    }
}

