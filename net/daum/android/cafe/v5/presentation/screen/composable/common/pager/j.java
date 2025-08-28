package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import U7.a;
import U7.l;
import androidx.compose.foundation.pager.PagerState;
import kotlin.L;
import kotlinx.coroutines.V;

public final class j implements a {
    public final l b;
    public final Object c;
    public final V d;
    public final PagerState e;
    public final int f;

    public j(l l0, Object object0, V v0, PagerState pagerState0, int v1) {
        super();
        this.b = l0;
        this.c = object0;
        this.d = v0;
        this.e = pagerState0;
        this.f = v1;
    }

    @Override  // U7.a
    public final Object invoke() {
        this.b.invoke(this.c);
        net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt.CafeHorizontalPagerWithScrollableTabs.3.1.1.1.1.1 cafeHorizontalPagerKt$CafeHorizontalPagerWithScrollableTabs$3$1$1$1$1$10 = new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt.CafeHorizontalPagerWithScrollableTabs.3.1.1.1.1.1(this.e, this.f, null);
        kotlinx.coroutines.l.launch$default(this.d, null, null, cafeHorizontalPagerKt$CafeHorizontalPagerWithScrollableTabs$3$1$1$1$1$10, 3, null);
        return L.INSTANCE;
    }
}

