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
import kotlin.jvm.internal.Ref.FloatRef;

public final class TabRowKt.ScrollableTabRowImpl.1.2.1 implements w0 {
    public final float a;
    public final TabRowKt.ScrollableTabRowImpl.1.scope.1.1 b;
    public final int c;
    public final ScrollableTabData d;

    public TabRowKt.ScrollableTabRowImpl.1.2.1(float f, TabRowKt.ScrollableTabRowImpl.1.scope.1.1 tabRowKt$ScrollableTabRowImpl$1$scope$1$10, int v, ScrollableTabData scrollableTabData0) {
        super();
        this.a = f;
        this.b = tabRowKt$ScrollableTabRowImpl$1$scope$1$10;
        this.c = v;
        this.d = scrollableTabData0;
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
        float f = this.a;
        int v1 = q00.roundToPx-0680j_4(f);
        int v2 = list1.size();
        int v3 = q00.roundToPx-0680j_4(TabRowKt.access$getScrollableTabRowMinimumTabWidth$p());
        Integer integer0 = 0;
        int v4 = list1.size();
        for(int v5 = 0; v5 < v4; ++v5) {
            integer0 = Math.max(integer0.intValue(), ((m0)list1.get(v5)).maxIntrinsicHeight(0x7FFFFFFF));
        }
        int v6 = integer0.intValue();
        long v7 = c.copy-Zbe2FdA$default(v, v3, 0, v6, v6, 2, null);
        Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
        ref$FloatRef0.element = f;
        ArrayList arrayList0 = new ArrayList(list1.size());
        int v8 = list1.size();
        for(int v9 = 0; v9 < v8; v9 = e.d(((m0)list1.get(v9)), v7, arrayList0, v9, 1)) {
        }
        ArrayList arrayList1 = new ArrayList(v2);
        int v11 = v1 * 2;
        for(int v10 = 0; v10 < v2; ++v10) {
            float f1 = ((j)f.maxOf(j.box-impl(TabRowKt.access$getScrollableTabRowMinimumTabWidth$p()), j.box-impl(q00.toDp-u2uoSUM(((N0)arrayList0.get(v10)).getWidth())))).unbox-impl();
            v11 = q00.roundToPx-0680j_4(f1) + v11;
            float f2 = ((j)f.maxOf(j.box-impl(f1 - TabKt.getHorizontalTextPadding() * 2.0f), j.box-impl(24.0f))).unbox-impl();
            A2 a20 = new A2(ref$FloatRef0.element, f1, f2, null);
            ref$FloatRef0.element += f1;
            arrayList1.add(a20);
        }
        this.b.setTabPositions(arrayList1);
        ArrayList arrayList2 = new ArrayList(list2.size());
        int v12 = list2.size();
        for(int v13 = 0; v13 < v12; v13 = e.d(((m0)list2.get(v13)), c.copy-Zbe2FdA$default(v, v11, v11, 0, 0, 8, null), arrayList2, v13, 1)) {
        }
        ArrayList arrayList3 = new ArrayList(list3.size());
        int v14 = list3.size();
        for(int v15 = 0; v15 < v14; v15 = e.d(((m0)list3.get(v15)), c.copy-Zbe2FdA(v, 0, q00.roundToPx-0680j_4(((A2)arrayList1.get(this.c)).getWidth-D9Ej5fM()), 0, v6), arrayList3, v15, 1)) {
        }
        return q0.layout$default(q00, v11, v6, null, new l(this.a, arrayList0, arrayList2, arrayList3, this.d, q00, v1, arrayList1, this.c, v6) {
            final List $dividerPlaceables;
            final float $edgePadding;
            final List $indicatorPlaceables;
            final int $layoutHeight;
            final Ref.FloatRef $left;
            final int $padding;
            final List $positions;
            final ScrollableTabData $scrollableTabData;
            final int $selectedTabIndex;
            final List $tabPlaceables;
            final q0 $this_Layout;

            {
                this.$left = ref$FloatRef0;
                this.$edgePadding = f;
                this.$tabPlaceables = list0;
                this.$dividerPlaceables = list1;
                this.$indicatorPlaceables = list2;
                this.$scrollableTabData = scrollableTabData0;
                this.$this_Layout = q00;
                this.$padding = v;
                this.$positions = list3;
                this.$selectedTabIndex = v1;
                this.$layoutHeight = v2;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                Ref.FloatRef ref$FloatRef0 = this.$left;
                ref$FloatRef0.element = this.$edgePadding;
                List list0 = this.$tabPlaceables;
                q0 q00 = this.$this_Layout;
                List list1 = this.$positions;
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    M0.placeRelative$default(m00, ((N0)list0.get(v1)), q00.roundToPx-0680j_4(ref$FloatRef0.element), 0, 0.0f, 4, null);
                    float f = ref$FloatRef0.element;
                    ref$FloatRef0.element = j.constructor-impl(((A2)list1.get(v1)).getWidth-D9Ej5fM() + f);
                }
                List list2 = this.$dividerPlaceables;
                int v2 = this.$layoutHeight;
                int v3 = list2.size();
                for(int v4 = 0; v4 < v3; ++v4) {
                    Object object0 = list2.get(v4);
                    M0.placeRelative$default(m00, ((N0)object0), 0, v2 - ((N0)object0).getHeight(), 0.0f, 4, null);
                }
                List list3 = this.$indicatorPlaceables;
                q0 q01 = this.$this_Layout;
                List list4 = this.$positions;
                int v5 = this.$selectedTabIndex;
                int v6 = this.$layoutHeight;
                int v7 = list3.size();
                for(int v8 = 0; v8 < v7; ++v8) {
                    Object object1 = list3.get(v8);
                    M0.placeRelative$default(m00, ((N0)object1), Math.max(0, (q01.roundToPx-0680j_4(((A2)list4.get(v5)).getWidth-D9Ej5fM()) - ((N0)object1).getWidth()) / 2), v6 - ((N0)object1).getHeight(), 0.0f, 4, null);
                }
                this.$scrollableTabData.onLaidOut(this.$this_Layout, this.$padding, this.$positions, this.$selectedTabIndex);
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

