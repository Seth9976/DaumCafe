package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import U7.a;
import U7.l;
import U7.r;
import androidx.compose.foundation.pager.u;
import androidx.compose.runtime.o;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTable;

public final class j0 implements r {
    public final List b;
    public final List c;
    public final l d;
    public final l e;
    public final a f;

    public j0(List list0, List list1, l l0, l l1, a a0) {
        super();
        this.b = list0;
        this.c = list1;
        this.d = l0;
        this.e = l1;
        this.f = a0;
    }

    @Override  // U7.r
    public final Object invoke(Object object0, Object object1, Object object2, Object object3) {
        int v = (int)(((Integer)object1));
        ((Integer)object3).intValue();
        A.checkNotNullParameter(((u)object0), "$this$HomeCafeCenterHorizontalPager");
        l0.HomeRecommendTablePageItem-vc5YOHI(((g0)this.b.get(v)).getTitleBgColor-0d7_KjU(), ((g0)this.b.get(v)).getBgColor-0d7_KjU(), ((HomeRecommendTable)this.c.get(v)), this.d, this.e, this.f, ((o)object2), 0);
        return L.INSTANCE;
    }
}

