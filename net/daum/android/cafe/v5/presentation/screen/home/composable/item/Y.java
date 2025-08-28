package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import Sc.a;
import U7.l;
import U7.r;
import androidx.compose.foundation.pager.u;
import androidx.compose.runtime.o;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class y implements r {
    public final List b;
    public final l c;
    public final l d;

    public y(List list0, l l0, l l1) {
        super();
        this.b = list0;
        this.c = l0;
        this.d = l1;
    }

    @Override  // U7.r
    public final Object invoke(Object object0, Object object1, Object object2, Object object3) {
        ((Integer)object3).intValue();
        A.checkNotNullParameter(((u)object0), "$this$HomeCafeCenterHorizontalPager");
        net.daum.android.cafe.v5.presentation.screen.home.composable.item.A.b(((a)this.b.get(((int)(((Integer)object1))))), this.c, this.d, ((o)object2), 0);
        return L.INSTANCE;
    }
}

