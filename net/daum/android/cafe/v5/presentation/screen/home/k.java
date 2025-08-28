package net.daum.android.cafe.v5.presentation.screen.home;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.W2;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.h;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.b0;
import net.daum.android.cafe.v5.presentation.screen.otable.home.latest.D;
import net.daum.android.cafe.v5.presentation.screen.otable.home.latest.G;

public final class k implements p {
    public final int b;
    public final l c;
    public final h d;
    public final h e;
    public final int f;
    public final Object g;
    public final Object h;
    public final Object i;

    public k(HomeQuickIconsItem homeQuickIconsItem0, l l0, l l1, a a0, l l2, l l3, int v) {
        this.b = 1;
        super();
        this.g = homeQuickIconsItem0;
        this.c = l0;
        this.d = l1;
        this.h = a0;
        this.e = l2;
        this.i = l3;
        this.f = v;
    }

    public k(s s0, W2 w20, LazyListState lazyListState0, l l0, l l1, l l2, int v) {
        this.b = 0;
        super();
        this.g = s0;
        this.h = w20;
        this.i = lazyListState0;
        this.c = l0;
        this.d = l1;
        this.e = l2;
        this.f = v;
    }

    public k(G g0, CafeScrollableState cafeScrollableState0, b b0, a a0, a a1, l l0, int v) {
        this.b = 2;
        super();
        this.g = g0;
        this.h = cafeScrollableState0;
        this.i = b0;
        this.d = a0;
        this.e = a1;
        this.c = l0;
        this.f = v;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.home.l.HomeScreen(((s)this.g), ((W2)this.h), ((LazyListState)this.i), this.c, ((l)this.d), ((l)this.e), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                b0.HomeQuickIconsListItem(((HomeQuickIconsItem)this.g), this.c, ((l)this.d), ((a)this.h), ((l)this.e), ((l)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                D.OtableLatestPostScreen(((G)this.g), ((CafeScrollableState)this.h), ((b)this.i), ((a)this.d), ((a)this.e), this.c, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
                return L.INSTANCE;
            }
        }
    }
}

