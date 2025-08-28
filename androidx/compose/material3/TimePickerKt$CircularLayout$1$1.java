package androidx.compose.material3;

import B.e;
import U7.l;
import W7.d;
import androidx.compose.animation.j0;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;

public final class TimePickerKt.CircularLayout.1.1 implements n0 {
    public final float a;

    public TimePickerKt.CircularLayout.1.1(float f) {
        super();
        this.a = f;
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
    public final o0 measure-3p2s80s(q0 q00, List list0, long v) {
        Object object3;
        Object object1;
        float f = q00.toPx-0680j_4(this.a);
        long v2 = c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 10, null);
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v3 = list0.size();
        for(int v4 = 0; v4 < v3; ++v4) {
            Object object0 = list0.get(v4);
            if(P.getLayoutId(((m0)object0)) != LayoutId.Selector && P.getLayoutId(((m0)object0)) != LayoutId.InnerCircle) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = new ArrayList(arrayList0.size());
        int v5 = arrayList0.size();
        for(int v6 = 0; v6 < v5; v6 = e.d(((m0)arrayList0.get(v6)), v2, arrayList1, v6, 1)) {
        }
        int v7 = list0.size();
        for(int v8 = 0; true; ++v8) {
            object1 = null;
            if(v8 >= v7) {
                break;
            }
            Object object2 = list0.get(v8);
            if(P.getLayoutId(((m0)object2)) == LayoutId.Selector) {
                object1 = object2;
                break;
            }
        }
        int v9 = list0.size();
        for(int v1 = 0; true; ++v1) {
            object3 = null;
            if(v1 >= v9) {
                break;
            }
            Object object4 = list0.get(v1);
            if(P.getLayoutId(((m0)object4)) == LayoutId.InnerCircle) {
                object3 = object4;
                break;
            }
        }
        float f1 = 6.283185f / ((float)arrayList1.size());
        N0 n00 = ((m0)object1) == null ? null : ((m0)object1).measure-BRTryo0(v2);
        return ((m0)object3) == null ? q0.layout$default(q00, c.getMinWidth-impl(v), c.getMinHeight-impl(v), null, new l(arrayList1, null, v, f, f1) {
            final long $constraints;
            final N0 $innerCirclePlaceable;
            final List $placeables;
            final float $radiusPx;
            final N0 $selectorPlaceable;
            final float $theta;

            {
                this.$selectorPlaceable = n00;
                this.$placeables = list0;
                this.$innerCirclePlaceable = n01;
                this.$constraints = v;
                this.$radiusPx = f;
                this.$theta = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                N0 n00 = this.$selectorPlaceable;
                if(n00 != null) {
                    M0.place$default(m00, n00, 0, 0, 0.0f, 4, null);
                }
                List list0 = this.$placeables;
                long v = this.$constraints;
                float f = this.$radiusPx;
                float f1 = this.$theta;
                int v1 = list0.size();
                for(int v2 = 0; v2 < v1; ++v2) {
                    Object object0 = list0.get(v2);
                    double f2 = ((double)(((float)v2) * f1)) - 1.570796;
                    M0.place$default(m00, ((N0)object0), d.roundToInt(Math.cos(f2) * ((double)f) + ((double)(c.getMaxWidth-impl(v) / 2 - ((N0)object0).getWidth() / 2))), d.roundToInt(Math.sin(f2) * ((double)f) + ((double)(c.getMaxHeight-impl(v) / 2 - ((N0)object0).getHeight() / 2))), 0.0f, 4, null);
                }
                N0 n01 = this.$innerCirclePlaceable;
                if(n01 != null) {
                    M0.place$default(m00, n01, j0.C(this.$innerCirclePlaceable, c.getMinWidth-impl(this.$constraints), 2), j0.g(this.$innerCirclePlaceable, c.getMinHeight-impl(this.$constraints), 2), 0.0f, 4, null);
                }
            }
        }, 4, null) : q0.layout$default(q00, c.getMinWidth-impl(v), c.getMinHeight-impl(v), null, new l(arrayList1, ((m0)object3).measure-BRTryo0(v2), v, f, f1) {
            final long $constraints;
            final N0 $innerCirclePlaceable;
            final List $placeables;
            final float $radiusPx;
            final N0 $selectorPlaceable;
            final float $theta;

            {
                this.$selectorPlaceable = n00;
                this.$placeables = list0;
                this.$innerCirclePlaceable = n01;
                this.$constraints = v;
                this.$radiusPx = f;
                this.$theta = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                N0 n00 = this.$selectorPlaceable;
                if(n00 != null) {
                    M0.place$default(m00, n00, 0, 0, 0.0f, 4, null);
                }
                List list0 = this.$placeables;
                long v = this.$constraints;
                float f = this.$radiusPx;
                float f1 = this.$theta;
                int v1 = list0.size();
                for(int v2 = 0; v2 < v1; ++v2) {
                    Object object0 = list0.get(v2);
                    double f2 = ((double)(((float)v2) * f1)) - 1.570796;
                    M0.place$default(m00, ((N0)object0), d.roundToInt(Math.cos(f2) * ((double)f) + ((double)(c.getMaxWidth-impl(v) / 2 - ((N0)object0).getWidth() / 2))), d.roundToInt(Math.sin(f2) * ((double)f) + ((double)(c.getMaxHeight-impl(v) / 2 - ((N0)object0).getHeight() / 2))), 0.0f, 4, null);
                }
                N0 n01 = this.$innerCirclePlaceable;
                if(n01 != null) {
                    M0.place$default(m00, n01, j0.C(this.$innerCirclePlaceable, c.getMinWidth-impl(this.$constraints), 2), j0.g(this.$innerCirclePlaceable, c.getMinHeight-impl(this.$constraints), 2), 0.0f, 4, null);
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

