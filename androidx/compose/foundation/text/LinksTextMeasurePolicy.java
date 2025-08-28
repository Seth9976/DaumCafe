package androidx.compose.foundation.text;

import U7.a;
import U7.l;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import g0.u;
import java.util.List;
import kotlin.L;
import kotlin.Pair;

public final class LinksTextMeasurePolicy implements n0 {
    public final a a;

    public LinksTextMeasurePolicy(a a0) {
        super();
        this.a = a0;
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.maxIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.maxIntrinsicWidth(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public o0 measure-3p2s80s(q0 q00, List list0, long v) {
        return q0.layout$default(q00, c.getMaxWidth-impl(v), c.getMaxHeight-impl(v), null, new l(this) {
            final List $measurables;

            {
                this.$measurables = list0;
                LinksTextMeasurePolicy.this = linksTextMeasurePolicy0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                List list0 = BasicTextKt.access$measureWithTextRangeMeasureConstraints(this.$measurables, LinksTextMeasurePolicy.this.a);
                if(list0 != null) {
                    int v = list0.size();
                    for(int v1 = 0; v1 < v; ++v1) {
                        Pair pair0 = (Pair)list0.get(v1);
                        a a0 = (a)pair0.component2();
                        M0.place-70tqf50$default(m00, ((N0)pair0.component1()), (a0 == null ? u.Companion.getZero-nOcc-ac() : ((u)a0.invoke()).unbox-impl()), 0.0f, 2, null);
                    }
                }
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.minIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.minIntrinsicWidth(k0, list0, v);
    }
}

