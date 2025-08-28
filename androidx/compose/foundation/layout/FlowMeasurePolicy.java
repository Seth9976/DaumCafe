package androidx.compose.foundation.layout;

import U7.l;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.layout.w0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.d;
import g0.j;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.Lambda;

public final class FlowMeasurePolicy implements FlowLineMeasurePolicy, w0 {
    public final boolean a;
    public final s b;
    public final A c;
    public final float d;
    public final c0 e;
    public final float f;
    public final int g;
    public final int h;
    public final FlowLayoutOverflowState i;
    public final Lambda j;
    public final Lambda k;
    public final Lambda l;
    public final Lambda m;

    public FlowMeasurePolicy(boolean z, s s0, A a0, float f, c0 c00, float f1, int v, int v1, FlowLayoutOverflowState flowLayoutOverflowState0, kotlin.jvm.internal.s s1) {
        super();
        this.a = z;
        this.b = s0;
        this.c = a0;
        this.d = f;
        this.e = c00;
        this.f = f1;
        this.g = v;
        this.h = v1;
        this.i = flowLayoutOverflowState0;
        FlowMeasurePolicy.maxMainAxisIntrinsicItemSize.1 flowMeasurePolicy$maxMainAxisIntrinsicItemSize$10 = this.isHorizontal() ? FlowMeasurePolicy.maxMainAxisIntrinsicItemSize.1.INSTANCE : FlowMeasurePolicy.maxMainAxisIntrinsicItemSize.2.INSTANCE;
        this.j = flowMeasurePolicy$maxMainAxisIntrinsicItemSize$10;
        FlowMeasurePolicy.maxCrossAxisIntrinsicItemSize.1 flowMeasurePolicy$maxCrossAxisIntrinsicItemSize$10 = this.isHorizontal() ? FlowMeasurePolicy.maxCrossAxisIntrinsicItemSize.1.INSTANCE : FlowMeasurePolicy.maxCrossAxisIntrinsicItemSize.2.INSTANCE;
        this.k = flowMeasurePolicy$maxCrossAxisIntrinsicItemSize$10;
        FlowMeasurePolicy.minCrossAxisIntrinsicItemSize.1 flowMeasurePolicy$minCrossAxisIntrinsicItemSize$10 = this.isHorizontal() ? FlowMeasurePolicy.minCrossAxisIntrinsicItemSize.1.INSTANCE : FlowMeasurePolicy.minCrossAxisIntrinsicItemSize.2.INSTANCE;
        this.l = flowMeasurePolicy$minCrossAxisIntrinsicItemSize$10;
        FlowMeasurePolicy.minMainAxisIntrinsicItemSize.1 flowMeasurePolicy$minMainAxisIntrinsicItemSize$10 = this.isHorizontal() ? FlowMeasurePolicy.minMainAxisIntrinsicItemSize.1.INSTANCE : FlowMeasurePolicy.minMainAxisIntrinsicItemSize.2.INSTANCE;
        this.m = flowMeasurePolicy$minMainAxisIntrinsicItemSize$10;
    }

    public final boolean component1() {
        return this.a;
    }

    public final s component2() {
        return this.b;
    }

    public final A component3() {
        return this.c;
    }

    public final c0 component5() {
        return this.e;
    }

    public final FlowMeasurePolicy copy-QuyCDyQ(boolean z, s s0, A a0, float f, c0 c00, float f1, int v, int v1, FlowLayoutOverflowState flowLayoutOverflowState0) {
        return new FlowMeasurePolicy(z, s0, a0, f, c00, f1, v, v1, flowLayoutOverflowState0, null);
    }

    public static FlowMeasurePolicy copy-QuyCDyQ$default(FlowMeasurePolicy flowMeasurePolicy0, boolean z, s s0, A a0, float f, c0 c00, float f1, int v, int v1, FlowLayoutOverflowState flowLayoutOverflowState0, int v2, Object object0) {
        boolean z1 = (v2 & 1) == 0 ? z : flowMeasurePolicy0.a;
        s s1 = (v2 & 2) == 0 ? s0 : flowMeasurePolicy0.b;
        A a1 = (v2 & 4) == 0 ? a0 : flowMeasurePolicy0.c;
        float f2 = (v2 & 8) == 0 ? f : flowMeasurePolicy0.d;
        c0 c01 = (v2 & 16) == 0 ? c00 : flowMeasurePolicy0.e;
        float f3 = (v2 & 0x20) == 0 ? f1 : flowMeasurePolicy0.f;
        int v3 = (v2 & 0x40) == 0 ? v : flowMeasurePolicy0.g;
        int v4 = (v2 & 0x80) == 0 ? v1 : flowMeasurePolicy0.h;
        return (v2 & 0x100) == 0 ? flowMeasurePolicy0.copy-QuyCDyQ(z1, s1, a1, f2, c01, f3, v3, v4, flowLayoutOverflowState0) : flowMeasurePolicy0.copy-QuyCDyQ(z1, s1, a1, f2, c01, f3, v3, v4, flowMeasurePolicy0.i);
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public long createConstraints-xF2OJ5Q(int v, int v1, int v2, int v3, boolean z) {
        return FlowLineMeasurePolicy.super.createConstraints-xF2OJ5Q(v, v1, v2, v3, z);
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public int crossAxisSize(N0 n00) {
        return FlowLineMeasurePolicy.super.crossAxisSize(n00);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof FlowMeasurePolicy)) {
            return false;
        }
        if(this.a != ((FlowMeasurePolicy)object0).a) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.b, ((FlowMeasurePolicy)object0).b)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.c, ((FlowMeasurePolicy)object0).c)) {
            return false;
        }
        if(!j.equals-impl0(this.d, ((FlowMeasurePolicy)object0).d)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.e, ((FlowMeasurePolicy)object0).e)) {
            return false;
        }
        if(!j.equals-impl0(this.f, ((FlowMeasurePolicy)object0).f)) {
            return false;
        }
        if(this.g != ((FlowMeasurePolicy)object0).g) {
            return false;
        }
        return this.h == ((FlowMeasurePolicy)object0).h ? kotlin.jvm.internal.A.areEqual(this.i, ((FlowMeasurePolicy)object0).i) : false;
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public c0 getCrossAxisAlignment() {
        return this.e;
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public int getCrossAxisPosition(N0 n00, V0 v00, int v, LayoutDirection layoutDirection0, int v1) {
        return FlowLineMeasurePolicy.super.getCrossAxisPosition(n00, v00, v, layoutDirection0, v1);
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public s getHorizontalArrangement() {
        return this.b;
    }

    public final q getMaxCrossAxisIntrinsicItemSize() {
        return this.k;
    }

    public final q getMaxMainAxisIntrinsicItemSize() {
        return this.j;
    }

    public final q getMinCrossAxisIntrinsicItemSize() {
        return this.l;
    }

    public final q getMinMainAxisIntrinsicItemSize() {
        return this.m;
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public A getVerticalArrangement() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.i.hashCode() + j0.c(this.h, j0.c(this.g, j0.b(this.f, (this.e.hashCode() + j0.b(this.d, (this.c.hashCode() + (this.b.hashCode() + Boolean.hashCode(this.a) * 0x1F) * 0x1F) * 0x1F, 0x1F)) * 0x1F, 0x1F), 0x1F), 0x1F);
    }

    public final int intrinsicCrossAxisSize(List list0, int v, int v1, int v2, int v3, int v4, FlowLayoutOverflowState flowLayoutOverflowState0) {
        return androidx.collection.s.getFirst-impl(FlowLayoutKt.a(list0, ((q)this.m), ((q)this.l), v, v1, v2, v3, v4, flowLayoutOverflowState0));
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public boolean isHorizontal() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public int mainAxisSize(N0 n00) {
        return FlowLineMeasurePolicy.super.mainAxisSize(n00);
    }

    @Override  // androidx.compose.ui.layout.w0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        List list1 = (List)s0.getOrNull(list0, 1);
        J j0 = null;
        J j1 = list1 == null ? null : ((J)s0.firstOrNull(list1));
        List list2 = (List)s0.getOrNull(list0, 2);
        if(list2 != null) {
            j0 = (J)s0.firstOrNull(list2);
        }
        long v1 = d.Constraints$default(0, v, 0, 0, 13, null);
        this.i.setOverflowMeasurables--hBUhpc$foundation_layout_release(j1, j0, this.isHorizontal(), v1);
        float f = this.d;
        if(this.isHorizontal()) {
            List list3 = (List)s0.firstOrNull(list0);
            if(list3 == null) {
                list3 = h0.emptyList();
            }
            return this.intrinsicCrossAxisSize(list3, v, k0.roundToPx-0680j_4(f), k0.roundToPx-0680j_4(this.f), this.g, this.h, this.i);
        }
        List list4 = (List)s0.firstOrNull(list0);
        if(list4 == null) {
            list4 = h0.emptyList();
        }
        return this.maxIntrinsicMainAxisSize(list4, v, k0.roundToPx-0680j_4(f));
    }

    public final int maxIntrinsicMainAxisSize(List list0, int v, int v1) {
        return FlowLayoutKt.access$maxIntrinsicMainAxisSize(list0, ((q)this.j), v, v1, this.g);
    }

    @Override  // androidx.compose.ui.layout.w0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        List list1 = (List)s0.getOrNull(list0, 1);
        J j0 = null;
        J j1 = list1 == null ? null : ((J)s0.firstOrNull(list1));
        List list2 = (List)s0.getOrNull(list0, 2);
        if(list2 != null) {
            j0 = (J)s0.firstOrNull(list2);
        }
        long v1 = d.Constraints$default(0, 0, 0, v, 7, null);
        this.i.setOverflowMeasurables--hBUhpc$foundation_layout_release(j1, j0, this.isHorizontal(), v1);
        float f = this.d;
        if(this.isHorizontal()) {
            List list3 = (List)s0.firstOrNull(list0);
            if(list3 == null) {
                list3 = h0.emptyList();
            }
            return this.maxIntrinsicMainAxisSize(list3, v, k0.roundToPx-0680j_4(f));
        }
        List list4 = (List)s0.firstOrNull(list0);
        if(list4 == null) {
            list4 = h0.emptyList();
        }
        return this.intrinsicCrossAxisSize(list4, v, k0.roundToPx-0680j_4(f), k0.roundToPx-0680j_4(this.f), this.g, this.h, this.i);
    }

    @Override  // androidx.compose.ui.layout.w0
    public o0 measure-3p2s80s(q0 q00, List list0, long v) {
        if(this.h != 0 && this.g != 0 && !list0.isEmpty()) {
            FlowLayoutOverflowState flowLayoutOverflowState0 = this.i;
            if(c.getMaxHeight-impl(v) != 0 || flowLayoutOverflowState0.getType$foundation_layout_release() == FlowLayoutOverflow.OverflowType.Visible) {
                Object object0 = s0.first(list0);
                if(((List)object0).isEmpty()) {
                    return q0.layout$default(q00, 0, 0, null, androidx.compose.foundation.layout.FlowMeasurePolicy.measure.2.INSTANCE, 4, null);
                }
                List list1 = (List)s0.getOrNull(list0, 1);
                m0 m00 = null;
                m0 m01 = list1 == null ? null : ((m0)s0.firstOrNull(list1));
                List list2 = (List)s0.getOrNull(list0, 2);
                if(list2 != null) {
                    m00 = (m0)s0.firstOrNull(list2);
                }
                flowLayoutOverflowState0.setItemCount$foundation_layout_release(((List)object0).size());
                this.i.setOverflowMeasurables--hBUhpc$foundation_layout_release(this, m01, m00, v);
                Iterator iterator0 = ((List)object0).iterator();
                long v1 = androidx.compose.foundation.layout.N0.constructor-impl(v, (this.isHorizontal() ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical));
                return FlowLayoutKt.breakDownItems-di9J0FM(q00, this, iterator0, this.d, this.f, v1, this.g, this.h, this.i);
            }
        }
        return q0.layout$default(q00, 0, 0, null, androidx.compose.foundation.layout.FlowMeasurePolicy.measure.1.INSTANCE, 4, null);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.layout.FlowMeasurePolicy.measure.1 extends Lambda implements l {
            public static final androidx.compose.foundation.layout.FlowMeasurePolicy.measure.1 INSTANCE;

            static {
                androidx.compose.foundation.layout.FlowMeasurePolicy.measure.1.INSTANCE = new androidx.compose.foundation.layout.FlowMeasurePolicy.measure.1();
            }

            public androidx.compose.foundation.layout.FlowMeasurePolicy.measure.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
            }
        }


        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.layout.FlowMeasurePolicy.measure.2 extends Lambda implements l {
            public static final androidx.compose.foundation.layout.FlowMeasurePolicy.measure.2 INSTANCE;

            static {
                androidx.compose.foundation.layout.FlowMeasurePolicy.measure.2.INSTANCE = new androidx.compose.foundation.layout.FlowMeasurePolicy.measure.2();
            }

            public androidx.compose.foundation.layout.FlowMeasurePolicy.measure.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
            }
        }

    }

    @Override  // androidx.compose.ui.layout.w0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        List list1 = (List)s0.getOrNull(list0, 1);
        J j0 = null;
        J j1 = list1 == null ? null : ((J)s0.firstOrNull(list1));
        List list2 = (List)s0.getOrNull(list0, 2);
        if(list2 != null) {
            j0 = (J)s0.firstOrNull(list2);
        }
        long v1 = d.Constraints$default(0, v, 0, 0, 13, null);
        this.i.setOverflowMeasurables--hBUhpc$foundation_layout_release(j1, j0, this.isHorizontal(), v1);
        float f = this.f;
        float f1 = this.d;
        if(this.isHorizontal()) {
            List list3 = (List)s0.firstOrNull(list0);
            if(list3 == null) {
                list3 = h0.emptyList();
            }
            return this.intrinsicCrossAxisSize(list3, v, k0.roundToPx-0680j_4(f1), k0.roundToPx-0680j_4(f), this.g, this.h, this.i);
        }
        List list4 = (List)s0.firstOrNull(list0);
        if(list4 == null) {
            list4 = h0.emptyList();
        }
        return this.minIntrinsicMainAxisSize(list4, v, k0.roundToPx-0680j_4(f1), k0.roundToPx-0680j_4(f), this.g, this.h, this.i);
    }

    public final int minIntrinsicMainAxisSize(List list0, int v, int v1, int v2, int v3, int v4, FlowLayoutOverflowState flowLayoutOverflowState0) {
        return FlowLayoutKt.access$minIntrinsicMainAxisSize(list0, ((q)this.m), ((q)this.l), v, v1, v2, v3, v4, flowLayoutOverflowState0);
    }

    @Override  // androidx.compose.ui.layout.w0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        List list1 = (List)s0.getOrNull(list0, 1);
        J j0 = null;
        J j1 = list1 == null ? null : ((J)s0.firstOrNull(list1));
        List list2 = (List)s0.getOrNull(list0, 2);
        if(list2 != null) {
            j0 = (J)s0.firstOrNull(list2);
        }
        long v1 = d.Constraints$default(0, 0, 0, v, 7, null);
        this.i.setOverflowMeasurables--hBUhpc$foundation_layout_release(j1, j0, this.isHorizontal(), v1);
        float f = this.f;
        float f1 = this.d;
        if(this.isHorizontal()) {
            List list3 = (List)s0.firstOrNull(list0);
            if(list3 == null) {
                list3 = h0.emptyList();
            }
            return this.minIntrinsicMainAxisSize(list3, v, k0.roundToPx-0680j_4(f1), k0.roundToPx-0680j_4(f), this.g, this.h, this.i);
        }
        List list4 = (List)s0.firstOrNull(list0);
        if(list4 == null) {
            list4 = h0.emptyList();
        }
        return this.intrinsicCrossAxisSize(list4, v, k0.roundToPx-0680j_4(f1), k0.roundToPx-0680j_4(f), this.g, this.h, this.i);
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public o0 placeHelper(N0[] arr_n0, q0 q00, int v, int[] arr_v, int v1, int v2, int[] arr_v1, int v3, int v4, int v5) {
        return FlowLineMeasurePolicy.super.placeHelper(arr_n0, q00, v, arr_v, v1, v2, arr_v1, v3, v4, v5);
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public void populateMainAxisPositions(int v, int[] arr_v, int[] arr_v1, q0 q00) {
        FlowLineMeasurePolicy.super.populateMainAxisPositions(v, arr_v, arr_v1, q00);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("FlowMeasurePolicy(isHorizontal=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", horizontalArrangement=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", verticalArrangement=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", mainAxisSpacing=");
        j0.w(this.d, ", crossAxisAlignment=", stringBuilder0);
        stringBuilder0.append(this.e);
        stringBuilder0.append(", crossAxisArrangementSpacing=");
        j0.w(this.f, ", maxItemsInMainAxis=", stringBuilder0);
        stringBuilder0.append(this.g);
        stringBuilder0.append(", maxLines=");
        stringBuilder0.append(this.h);
        stringBuilder0.append(", overflow=");
        stringBuilder0.append(this.i);
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }
}

