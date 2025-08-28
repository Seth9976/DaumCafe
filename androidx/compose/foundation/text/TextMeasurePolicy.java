package androidx.compose.foundation.text;

import O.l;
import U7.a;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import g0.d;
import g0.u;
import g0.v;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Pair;

public final class TextMeasurePolicy implements n0 {
    public final a a;
    public final a b;

    public TextMeasurePolicy(a a0, a a1) {
        super();
        this.a = a0;
        this.b = a1;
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
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v1 = list0.size();
        for(int v3 = 0; v3 < v1; ++v3) {
            Object object0 = list0.get(v3);
            if(!(((m0)object0).getParentData() instanceof androidx.compose.foundation.text.m0)) {
                arrayList0.add(object0);
            }
        }
        List list1 = (List)this.b.invoke();
        ArrayList arrayList1 = null;
        if(list1 != null) {
            ArrayList arrayList2 = new ArrayList(list1.size());
            int v4 = list1.size();
            for(int v5 = 0; v5 < v4; ++v5) {
                l l0 = (l)list1.get(v5);
                Pair pair0 = l0 == null ? null : new Pair(((m0)arrayList0.get(v5)).measure-BRTryo0(d.Constraints$default(0, ((int)(((float)Math.floor(l0.getWidth())))), 0, ((int)(((float)Math.floor(l0.getHeight())))), 5, null)), u.box-impl(v.IntOffset(Math.round(l0.getLeft()), Math.round(l0.getTop()))));
                if(pair0 != null) {
                    arrayList2.add(pair0);
                }
            }
            arrayList1 = arrayList2;
        }
        ArrayList arrayList3 = new ArrayList(list0.size());
        int v6 = list0.size();
        for(int v2 = 0; v2 < v6; ++v2) {
            Object object1 = list0.get(v2);
            if(((m0)object1).getParentData() instanceof androidx.compose.foundation.text.m0) {
                arrayList3.add(object1);
            }
        }
        return q0.layout$default(q00, c.getMaxWidth-impl(v), c.getMaxHeight-impl(v), null, new U7.l(BasicTextKt.access$measureWithTextRangeMeasureConstraints(arrayList3, this.a)) {
            final List $inlineContentToPlace;
            final List $linksToPlace;

            {
                this.$inlineContentToPlace = list0;
                this.$linksToPlace = list1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                List list0 = this.$inlineContentToPlace;
                if(list0 != null) {
                    int v1 = list0.size();
                    for(int v2 = 0; v2 < v1; ++v2) {
                        Pair pair0 = (Pair)list0.get(v2);
                        M0.place-70tqf50$default(m00, ((N0)pair0.component1()), ((u)pair0.component2()).unbox-impl(), 0.0f, 2, null);
                    }
                }
                List list1 = this.$linksToPlace;
                if(list1 != null) {
                    int v3 = list1.size();
                    for(int v = 0; v < v3; ++v) {
                        Pair pair1 = (Pair)list1.get(v);
                        a a0 = (a)pair1.component2();
                        M0.place-70tqf50$default(m00, ((N0)pair1.component1()), (a0 == null ? u.Companion.getZero-nOcc-ac() : ((u)a0.invoke()).unbox-impl()), 0.0f, 2, null);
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

