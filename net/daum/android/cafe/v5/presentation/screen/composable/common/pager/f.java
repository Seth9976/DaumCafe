package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import U7.q;
import U7.r;
import androidx.compose.foundation.pager.u;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class f implements r {
    public final int b;
    public final List c;
    public final q d;

    public f(List list0, q q0, int v) {
        this.b = v;
        this.c = list0;
        this.d = q0;
        super();
    }

    @Override  // U7.r
    public final Object invoke(Object object0, Object object1, Object object2, Object object3) {
        int v = (int)(((Integer)object1));
        ((Integer)object3).intValue();
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((u)object0), "$this$CafeHorizontalPager");
                Object object5 = s0.getOrNull(this.c, v);
                if(object5 == null) {
                    ((s)(((o)object2))).startReplaceGroup(-2135051074);
                }
                else {
                    ((s)(((o)object2))).startReplaceGroup(-2135051073);
                    this.d.invoke(object5, ((s)(((o)object2))), 0);
                }
                ((s)(((o)object2))).endReplaceGroup();
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((u)object0), "$this$CafeHorizontalPager");
                Object object6 = s0.getOrNull(this.c, v % this.c.size());
                if(object6 == null) {
                    ((s)(((o)object2))).startReplaceGroup(0x697339FB);
                }
                else {
                    ((s)(((o)object2))).startReplaceGroup(0x697339FC);
                    this.d.invoke(object6, ((s)(((o)object2))), 0);
                }
                ((s)(((o)object2))).endReplaceGroup();
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((u)object0), "$this$CafeVerticalPager");
                Object object4 = s0.getOrNull(this.c, v % this.c.size());
                if(object4 == null) {
                    ((s)(((o)object2))).startReplaceGroup(0xEA6F366);
                }
                else {
                    ((s)(((o)object2))).startReplaceGroup(0xEA6F367);
                    this.d.invoke(object4, ((s)(((o)object2))), 0);
                }
                ((s)(((o)object2))).endReplaceGroup();
                return L.INSTANCE;
            }
        }
    }
}

