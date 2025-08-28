package androidx.compose.foundation.layout;

import B.e;
import U7.l;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.d;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.IntRef;

public final class BoxMeasurePolicy implements n0 {
    public final g a;
    public final boolean b;

    public BoxMeasurePolicy(g g0, boolean z) {
        super();
        this.a = g0;
        this.b = z;
    }

    public final BoxMeasurePolicy copy(g g0, boolean z) {
        return new BoxMeasurePolicy(g0, z);
    }

    public static BoxMeasurePolicy copy$default(BoxMeasurePolicy boxMeasurePolicy0, g g0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            g0 = boxMeasurePolicy0.a;
        }
        if((v & 2) != 0) {
            z = boxMeasurePolicy0.b;
        }
        return boxMeasurePolicy0.copy(g0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof BoxMeasurePolicy)) {
            return false;
        }
        return A.areEqual(this.a, ((BoxMeasurePolicy)object0).a) ? this.b == ((BoxMeasurePolicy)object0).b : false;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a.hashCode() * 0x1F;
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
        int v4;
        int v3;
        if(list0.isEmpty()) {
            return q0.layout$default(q00, c.getMinWidth-impl(v), c.getMinHeight-impl(v), null, androidx.compose.foundation.layout.BoxMeasurePolicy.measure.1.INSTANCE, 4, null);
        }
        long v1 = this.b ? v : c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 10, null);
        if(list0.size() == 1) {
            Object object0 = list0.get(0);
            if(!BoxKt.access$getMatchesParentSize(((m0)object0))) {
                N0 n00 = ((m0)object0).measure-BRTryo0(v1);
                v3 = Math.max(c.getMinWidth-impl(v), n00.getWidth());
                v4 = Math.max(c.getMinHeight-impl(v), n00.getHeight());
                return q0.layout$default(q00, v3, v4, null, new l(((m0)object0), q00, v3, v4, this) {
                    final int $boxHeight;
                    final int $boxWidth;
                    final m0 $measurable;
                    final N0 $placeable;
                    final q0 $this_measure;

                    {
                        this.$placeable = n00;
                        this.$measurable = m00;
                        this.$this_measure = q00;
                        this.$boxWidth = v;
                        this.$boxHeight = v1;
                        BoxMeasurePolicy.this = boxMeasurePolicy0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((M0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(M0 m00) {
                        LayoutDirection layoutDirection0 = this.$this_measure.getLayoutDirection();
                        g g0 = BoxMeasurePolicy.this.a;
                        BoxKt.access$placeInBox(m00, this.$placeable, this.$measurable, layoutDirection0, this.$boxWidth, this.$boxHeight, g0);
                    }
                }, 4, null);
            }
            v3 = c.getMinWidth-impl(v);
            v4 = c.getMinHeight-impl(v);
            return q0.layout$default(q00, v3, v4, null, new l(((m0)object0), q00, v3, v4, this) {
                final int $boxHeight;
                final int $boxWidth;
                final m0 $measurable;
                final N0 $placeable;
                final q0 $this_measure;

                {
                    this.$placeable = n00;
                    this.$measurable = m00;
                    this.$this_measure = q00;
                    this.$boxWidth = v;
                    this.$boxHeight = v1;
                    BoxMeasurePolicy.this = boxMeasurePolicy0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((M0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(M0 m00) {
                    LayoutDirection layoutDirection0 = this.$this_measure.getLayoutDirection();
                    g g0 = BoxMeasurePolicy.this.a;
                    BoxKt.access$placeInBox(m00, this.$placeable, this.$measurable, layoutDirection0, this.$boxWidth, this.$boxHeight, g0);
                }
            }, 4, null);
        }
        N0[] arr_n0 = new N0[list0.size()];
        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        ref$IntRef0.element = c.getMinWidth-impl(v);
        Ref.IntRef ref$IntRef1 = new Ref.IntRef();
        ref$IntRef1.element = c.getMinHeight-impl(v);
        int v5 = list0.size();
        boolean z = false;
        for(int v6 = 0; v6 < v5; ++v6) {
            m0 m00 = (m0)list0.get(v6);
            if(BoxKt.access$getMatchesParentSize(m00)) {
                z = true;
            }
            else {
                N0 n01 = m00.measure-BRTryo0(v1);
                arr_n0[v6] = n01;
                ref$IntRef0.element = Math.max(ref$IntRef0.element, n01.getWidth());
                ref$IntRef1.element = Math.max(ref$IntRef1.element, n01.getHeight());
            }
        }
        if(z) {
            long v7 = d.Constraints((ref$IntRef0.element == 0x7FFFFFFF ? 0 : ref$IntRef0.element), ref$IntRef0.element, (ref$IntRef1.element == 0x7FFFFFFF ? 0 : ref$IntRef1.element), ref$IntRef1.element);
            int v8 = list0.size();
            for(int v2 = 0; v2 < v8; ++v2) {
                m0 m01 = (m0)list0.get(v2);
                if(BoxKt.access$getMatchesParentSize(m01)) {
                    arr_n0[v2] = m01.measure-BRTryo0(v7);
                }
            }
        }
        return q0.layout$default(q00, ref$IntRef0.element, ref$IntRef1.element, null, new l(list0, q00, ref$IntRef0, ref$IntRef1, this) {
            final Ref.IntRef $boxHeight;
            final Ref.IntRef $boxWidth;
            final List $measurables;
            final N0[] $placeables;
            final q0 $this_measure;

            {
                this.$placeables = arr_n0;
                this.$measurables = list0;
                this.$this_measure = q00;
                this.$boxWidth = ref$IntRef0;
                this.$boxHeight = ref$IntRef1;
                BoxMeasurePolicy.this = boxMeasurePolicy0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                N0[] arr_n0 = this.$placeables;
                List list0 = this.$measurables;
                q0 q00 = this.$this_measure;
                Ref.IntRef ref$IntRef0 = this.$boxWidth;
                Ref.IntRef ref$IntRef1 = this.$boxHeight;
                BoxMeasurePolicy boxMeasurePolicy0 = BoxMeasurePolicy.this;
                int v = 0;
                for(int v1 = 0; v < arr_n0.length; ++v1) {
                    N0 n00 = arr_n0[v];
                    A.checkNotNull(n00, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                    BoxKt.access$placeInBox(m00, n00, ((m0)list0.get(v1)), q00.getLayoutDirection(), ref$IntRef0.element, ref$IntRef1.element, boxMeasurePolicy0.a);
                    ++v;
                }
            }
        }, 4, null);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.layout.BoxMeasurePolicy.measure.1 extends Lambda implements l {
            public static final androidx.compose.foundation.layout.BoxMeasurePolicy.measure.1 INSTANCE;

            static {
                androidx.compose.foundation.layout.BoxMeasurePolicy.measure.1.INSTANCE = new androidx.compose.foundation.layout.BoxMeasurePolicy.measure.1();
            }

            public androidx.compose.foundation.layout.BoxMeasurePolicy.measure.1() {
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

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.minIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.minIntrinsicWidth(k0, list0, v);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("BoxMeasurePolicy(alignment=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", propagateMinConstraints=");
        return e.s(stringBuilder0, this.b, ')');
    }
}

