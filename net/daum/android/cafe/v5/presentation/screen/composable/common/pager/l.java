package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.j;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.h;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.b0;

public final class l implements p {
    public final int b;
    public final float c;
    public final int d;
    public final int e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final h k;

    public l(w w0, List list0, PagerState pagerState0, O0 o00, j j0, float f, q q0, int v, int v1) {
        this.b = 0;
        super();
        this.f = w0;
        this.g = list0;
        this.h = pagerState0;
        this.i = o00;
        this.j = j0;
        this.c = f;
        this.k = q0;
        this.d = v;
        this.e = v1;
    }

    public l(HomeQuickIconsItem homeQuickIconsItem0, float f, int v, U7.l l0, U7.l l1, a a0, U7.l l2, U7.l l3, int v1) {
        this.b = 1;
        super();
        this.f = homeQuickIconsItem0;
        this.c = f;
        this.d = v;
        this.g = l0;
        this.h = l1;
        this.i = a0;
        this.j = l2;
        this.k = l3;
        this.e = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            ((Integer)object1).intValue();
            b0.i(((HomeQuickIconsItem)this.f), this.c, this.d, ((U7.l)this.g), ((U7.l)this.h), ((a)this.i), ((U7.l)this.j), ((U7.l)this.k), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
            return L.INSTANCE;
        }
        ((Integer)object1).intValue();
        CafeHorizontalPagerKt.CafeHorizontalPagerWithIndicator-PfoAEA0(((w)this.f), ((List)this.g), ((PagerState)this.h), ((O0)this.i), ((j)this.j), this.c, ((q)this.k), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
        return L.INSTANCE;
    }
}

