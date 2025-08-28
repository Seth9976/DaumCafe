package androidx.compose.material3;

import B.e;
import M7.f;
import U7.l;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.layout.w0;
import g0.c;
import g0.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.Ref.IntRef;

public final class TabRowKt.TabRowImpl.1.2.1 implements w0 {
    public final TabRowKt.TabRowImpl.1.scope.1.1 a;

    public TabRowKt.TabRowImpl.1.2.1(TabRowKt.TabRowImpl.1.scope.1.1 tabRowKt$TabRowImpl$1$scope$1$10) {
        super();
        this.a = tabRowKt$TabRowImpl$1$scope$1$10;
    }

    @Override  // androidx.compose.ui.layout.w0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return w0.super.maxIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.w0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        return w0.super.maxIntrinsicWidth(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.w0
    public final o0 measure-3p2s80s(q0 q00, List list0, long v) {
        List list1 = (List)list0.get(0);
        List list2 = (List)list0.get(1);
        List list3 = (List)list0.get(2);
        int v1 = c.getMaxWidth-impl(v);
        int v2 = list1.size();
        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        if(v2 > 0) {
            ref$IntRef0.element = v1 / v2;
        }
        Integer integer0 = 0;
        int v3 = list1.size();
        for(int v4 = 0; v4 < v3; ++v4) {
            integer0 = Math.max(((m0)list1.get(v4)).maxIntrinsicHeight(ref$IntRef0.element), integer0.intValue());
        }
        int v5 = integer0.intValue();
        ArrayList arrayList0 = new ArrayList(v2);
        for(int v6 = 0; v6 < v2; ++v6) {
            float f = ((j)f.maxOf(j.box-impl(j.constructor-impl(q00.toDp-u2uoSUM(Math.min(((m0)list1.get(v6)).maxIntrinsicWidth(v5), ref$IntRef0.element)) - TabKt.getHorizontalTextPadding() * 2.0f)), j.box-impl(24.0f))).unbox-impl();
            arrayList0.add(new A2(j.constructor-impl(q00.toDp-u2uoSUM(ref$IntRef0.element) * ((float)v6)), q00.toDp-u2uoSUM(ref$IntRef0.element), f, null));
        }
        this.a.setTabPositions(arrayList0);
        ArrayList arrayList1 = new ArrayList(list1.size());
        int v7 = list1.size();
        for(int v8 = 0; v8 < v7; v8 = e.d(((m0)list1.get(v8)), c.copy-Zbe2FdA(v, ref$IntRef0.element, ref$IntRef0.element, v5, v5), arrayList1, v8, 1)) {
        }
        ArrayList arrayList2 = new ArrayList(list2.size());
        int v9 = list2.size();
        for(int v10 = 0; v10 < v9; v10 = e.d(((m0)list2.get(v10)), c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 11, null), arrayList2, v10, 1)) {
        }
        ArrayList arrayList3 = new ArrayList(list3.size());
        int v11 = list3.size();
        for(int v12 = 0; v12 < v11; v12 = e.d(((m0)list3.get(v12)), c.copy-Zbe2FdA(v, ref$IntRef0.element, ref$IntRef0.element, 0, v5), arrayList3, v12, 1)) {
        }
        return q0.layout$default(q00, v1, v5, null, new l(arrayList2, arrayList3, ref$IntRef0, v5) {
            final List $dividerPlaceables;
            final List $indicatorPlaceables;
            final List $tabPlaceables;
            final int $tabRowHeight;
            final Ref.IntRef $tabWidth;

            {
                this.$tabPlaceables = list0;
                this.$dividerPlaceables = list1;
                this.$indicatorPlaceables = list2;
                this.$tabWidth = ref$IntRef0;
                this.$tabRowHeight = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                List list0 = this.$tabPlaceables;
                Ref.IntRef ref$IntRef0 = this.$tabWidth;
                int v = list0.size();
                for(int v2 = 0; v2 < v; ++v2) {
                    M0.placeRelative$default(m00, ((N0)list0.get(v2)), v2 * ref$IntRef0.element, 0, 0.0f, 4, null);
                }
                List list1 = this.$dividerPlaceables;
                int v3 = this.$tabRowHeight;
                int v4 = list1.size();
                for(int v5 = 0; v5 < v4; ++v5) {
                    Object object0 = list1.get(v5);
                    M0.placeRelative$default(m00, ((N0)object0), 0, v3 - ((N0)object0).getHeight(), 0.0f, 4, null);
                }
                List list2 = this.$indicatorPlaceables;
                int v6 = this.$tabRowHeight;
                int v7 = list2.size();
                for(int v1 = 0; v1 < v7; ++v1) {
                    Object object1 = list2.get(v1);
                    M0.placeRelative$default(m00, ((N0)object1), 0, v6 - ((N0)object1).getHeight(), 0.0f, 4, null);
                }
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.layout.w0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        return w0.super.minIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.w0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        return w0.super.minIntrinsicWidth(k0, list0, v);
    }
}

