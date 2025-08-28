package androidx.compose.foundation.layout;

import U7.p;
import U7.r;
import androidx.compose.animation.j0;
import androidx.compose.ui.layout.Z0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.j;
import java.util.List;

public final class FlowMeasureLazyPolicy implements FlowLineMeasurePolicy {
    public final boolean a;
    public final s b;
    public final A c;
    public final float d;
    public final c0 e;
    public final float f;
    public final int g;
    public final int h;
    public final int i;
    public final FlowLayoutOverflowState j;
    public final List k;
    public final r l;

    public FlowMeasureLazyPolicy(boolean z, s s0, A a0, float f, c0 c00, float f1, int v, int v1, int v2, FlowLayoutOverflowState flowLayoutOverflowState0, List list0, r r0, kotlin.jvm.internal.s s1) {
        super();
        this.a = z;
        this.b = s0;
        this.c = a0;
        this.d = f;
        this.e = c00;
        this.f = f1;
        this.g = v;
        this.h = v1;
        this.i = v2;
        this.j = flowLayoutOverflowState0;
        this.k = list0;
        this.l = r0;
    }

    public static final r access$getGetComposable$p(FlowMeasureLazyPolicy flowMeasureLazyPolicy0) {
        return flowMeasureLazyPolicy0.l;
    }

    public static final int access$getItemCount$p(FlowMeasureLazyPolicy flowMeasureLazyPolicy0) {
        return flowMeasureLazyPolicy0.g;
    }

    public static final List access$getOverflowComposables$p(FlowMeasureLazyPolicy flowMeasureLazyPolicy0) {
        return flowMeasureLazyPolicy0.k;
    }

    public static final o0 access$measure-0kLqBqw(FlowMeasureLazyPolicy flowMeasureLazyPolicy0, Z0 z00, long v) {
        int v1 = flowMeasureLazyPolicy0.g;
        if(v1 > 0 && flowMeasureLazyPolicy0.h != 0 && flowMeasureLazyPolicy0.i != 0) {
            FlowLayoutOverflowState flowLayoutOverflowState0 = flowMeasureLazyPolicy0.j;
            if(c.getMaxHeight-impl(v) != 0 || flowLayoutOverflowState0.getType$foundation_layout_release() == FlowLayoutOverflow.OverflowType.Visible) {
                O o0 = new O(v1, new FlowMeasureLazyPolicy.measure.measurablesIterator.1(z00, flowMeasureLazyPolicy0));
                flowLayoutOverflowState0.setItemCount$foundation_layout_release(v1);
                flowLayoutOverflowState0.setOverflowMeasurables-VKLhPVY$foundation_layout_release(flowMeasureLazyPolicy0, v, new FlowMeasureLazyPolicy.measure.2(flowMeasureLazyPolicy0, z00));
                long v2 = N0.constructor-impl(v, (flowMeasureLazyPolicy0.isHorizontal() ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical));
                return FlowLayoutKt.breakDownItems-di9J0FM(z00, flowMeasureLazyPolicy0, o0, flowMeasureLazyPolicy0.d, flowMeasureLazyPolicy0.f, v2, flowMeasureLazyPolicy0.i, flowMeasureLazyPolicy0.h, flowMeasureLazyPolicy0.j);
            }
        }
        return q0.layout$default(z00, 0, 0, null, FlowMeasureLazyPolicy.measure.1.INSTANCE, 4, null);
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

    public final FlowMeasureLazyPolicy copy-E4Q9ldg(boolean z, s s0, A a0, float f, c0 c00, float f1, int v, int v1, int v2, FlowLayoutOverflowState flowLayoutOverflowState0, List list0, r r0) {
        return new FlowMeasureLazyPolicy(z, s0, a0, f, c00, f1, v, v1, v2, flowLayoutOverflowState0, list0, r0, null);
    }

    public static FlowMeasureLazyPolicy copy-E4Q9ldg$default(FlowMeasureLazyPolicy flowMeasureLazyPolicy0, boolean z, s s0, A a0, float f, c0 c00, float f1, int v, int v1, int v2, FlowLayoutOverflowState flowLayoutOverflowState0, List list0, r r0, int v3, Object object0) {
        boolean z1 = (v3 & 1) == 0 ? z : flowMeasureLazyPolicy0.a;
        s s1 = (v3 & 2) == 0 ? s0 : flowMeasureLazyPolicy0.b;
        A a1 = (v3 & 4) == 0 ? a0 : flowMeasureLazyPolicy0.c;
        float f2 = (v3 & 8) == 0 ? f : flowMeasureLazyPolicy0.d;
        c0 c01 = (v3 & 16) == 0 ? c00 : flowMeasureLazyPolicy0.e;
        float f3 = (v3 & 0x20) == 0 ? f1 : flowMeasureLazyPolicy0.f;
        int v4 = (v3 & 0x40) == 0 ? v : flowMeasureLazyPolicy0.g;
        int v5 = (v3 & 0x80) == 0 ? v1 : flowMeasureLazyPolicy0.h;
        int v6 = (v3 & 0x100) == 0 ? v2 : flowMeasureLazyPolicy0.i;
        FlowLayoutOverflowState flowLayoutOverflowState1 = (v3 & 0x200) == 0 ? flowLayoutOverflowState0 : flowMeasureLazyPolicy0.j;
        List list1 = (v3 & 0x400) == 0 ? list0 : flowMeasureLazyPolicy0.k;
        return (v3 & 0x800) == 0 ? flowMeasureLazyPolicy0.copy-E4Q9ldg(z1, s1, a1, f2, c01, f3, v4, v5, v6, flowLayoutOverflowState1, list1, r0) : flowMeasureLazyPolicy0.copy-E4Q9ldg(z1, s1, a1, f2, c01, f3, v4, v5, v6, flowLayoutOverflowState1, list1, flowMeasureLazyPolicy0.l);
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public long createConstraints-xF2OJ5Q(int v, int v1, int v2, int v3, boolean z) {
        return FlowLineMeasurePolicy.super.createConstraints-xF2OJ5Q(v, v1, v2, v3, z);
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public int crossAxisSize(androidx.compose.ui.layout.N0 n00) {
        return FlowLineMeasurePolicy.super.crossAxisSize(n00);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof FlowMeasureLazyPolicy)) {
            return false;
        }
        if(this.a != ((FlowMeasureLazyPolicy)object0).a) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.b, ((FlowMeasureLazyPolicy)object0).b)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.c, ((FlowMeasureLazyPolicy)object0).c)) {
            return false;
        }
        if(!j.equals-impl0(this.d, ((FlowMeasureLazyPolicy)object0).d)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.e, ((FlowMeasureLazyPolicy)object0).e)) {
            return false;
        }
        if(!j.equals-impl0(this.f, ((FlowMeasureLazyPolicy)object0).f)) {
            return false;
        }
        if(this.g != ((FlowMeasureLazyPolicy)object0).g) {
            return false;
        }
        if(this.h != ((FlowMeasureLazyPolicy)object0).h) {
            return false;
        }
        if(this.i != ((FlowMeasureLazyPolicy)object0).i) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.j, ((FlowMeasureLazyPolicy)object0).j)) {
            return false;
        }
        return kotlin.jvm.internal.A.areEqual(this.k, ((FlowMeasureLazyPolicy)object0).k) ? kotlin.jvm.internal.A.areEqual(this.l, ((FlowMeasureLazyPolicy)object0).l) : false;
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public c0 getCrossAxisAlignment() {
        return this.e;
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public int getCrossAxisPosition(androidx.compose.ui.layout.N0 n00, V0 v00, int v, LayoutDirection layoutDirection0, int v1) {
        return FlowLineMeasurePolicy.super.getCrossAxisPosition(n00, v00, v, layoutDirection0, v1);
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public s getHorizontalArrangement() {
        return this.b;
    }

    public final p getMeasurePolicy() {
        return new p() {
            {
                FlowMeasureLazyPolicy.this = flowMeasureLazyPolicy0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke-0kLqBqw(((Z0)object0), ((c)object1).unbox-impl());
            }

            public final o0 invoke-0kLqBqw(Z0 z00, long v) {
                return FlowMeasureLazyPolicy.access$measure-0kLqBqw(FlowMeasureLazyPolicy.this, z00, v);
            }
        };
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public A getVerticalArrangement() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.l.hashCode() + j0.i(this.k, (this.j.hashCode() + j0.c(this.i, j0.c(this.h, j0.c(this.g, j0.b(this.f, (this.e.hashCode() + j0.b(this.d, (this.c.hashCode() + (this.b.hashCode() + Boolean.hashCode(this.a) * 0x1F) * 0x1F) * 0x1F, 0x1F)) * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F)) * 0x1F, 0x1F);
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public boolean isHorizontal() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public int mainAxisSize(androidx.compose.ui.layout.N0 n00) {
        return FlowLineMeasurePolicy.super.mainAxisSize(n00);
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public o0 placeHelper(androidx.compose.ui.layout.N0[] arr_n0, q0 q00, int v, int[] arr_v, int v1, int v2, int[] arr_v1, int v3, int v4, int v5) {
        return FlowLineMeasurePolicy.super.placeHelper(arr_n0, q00, v, arr_v, v1, v2, arr_v1, v3, v4, v5);
    }

    @Override  // androidx.compose.foundation.layout.FlowLineMeasurePolicy
    public void populateMainAxisPositions(int v, int[] arr_v, int[] arr_v1, q0 q00) {
        FlowLineMeasurePolicy.super.populateMainAxisPositions(v, arr_v, arr_v1, q00);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("FlowMeasureLazyPolicy(isHorizontal=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", horizontalArrangement=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", verticalArrangement=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", mainAxisSpacing=");
        j0.w(this.d, ", crossAxisAlignment=", stringBuilder0);
        stringBuilder0.append(this.e);
        stringBuilder0.append(", crossAxisArrangementSpacing=");
        j0.w(this.f, ", itemCount=", stringBuilder0);
        stringBuilder0.append(this.g);
        stringBuilder0.append(", maxLines=");
        stringBuilder0.append(this.h);
        stringBuilder0.append(", maxItemsInMainAxis=");
        stringBuilder0.append(this.i);
        stringBuilder0.append(", overflow=");
        stringBuilder0.append(this.j);
        stringBuilder0.append(", overflowComposables=");
        stringBuilder0.append(this.k);
        stringBuilder0.append(", getComposable=");
        stringBuilder0.append(this.l);
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }
}

