package androidx.compose.material3;

import B.e;
import U7.l;
import Z7.B;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import g0.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class EqualWeightContentMeasurePolicy implements n0 {
    public EqualWeightContentMeasurePolicy() {
        super();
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
        int v2 = c.getMaxWidth-impl(v);
        int v3 = c.getMinHeight-impl(v);
        int v4 = list0.size();
        if(v4 < 1) {
            return q0.layout$default(q00, v2, v3, null, androidx.compose.material3.EqualWeightContentMeasurePolicy.measure.1.INSTANCE, 4, null);
        }
        if(!c.getHasBoundedWidth-impl(v)) {
            ArrayList arrayList0 = new ArrayList(list0.size());
            int v5 = list0.size();
            for(int v1 = 0; v1 < v5; ++v1) {
                arrayList0.add(((m0)list0.get(v1)).measure-BRTryo0(d.constrain-N9IONVI(v, c.Companion.fixedHeight-OenEA2s(v3))));
            }
            return q0.layout$default(q00, v2, v3, null, new l() {
                final List $itemsPlaceables;

                {
                    this.$itemsPlaceables = list0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((M0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(M0 m00) {
                    List list0 = this.$itemsPlaceables;
                    int v = list0.size();
                    int v2 = 0;
                    for(int v1 = 0; v1 < v; ++v1) {
                        Object object0 = list0.get(v1);
                        M0.placeRelative$default(m00, ((N0)object0), v2, 0, 0.0f, 4, null);
                        v2 += ((N0)object0).getWidth();
                    }
                }
            }, 4, null);
        }
        int v6 = v2 / v4;
        int v7 = list0.size();
        for(int v8 = 0; v8 < v7; ++v8) {
            int v9 = ((m0)list0.get(v8)).maxIntrinsicHeight(v6);
            if(v3 < v9) {
                v3 = B.coerceAtMost(v9, c.getMaxHeight-impl(v));
            }
        }
        ArrayList arrayList1 = new ArrayList(list0.size());
        int v10 = list0.size();
        for(int v11 = 0; v11 < v10; v11 = e.d(((m0)list0.get(v11)), d.constrain-N9IONVI(v, c.Companion.fixed-JhjzzOo(v6, v3)), arrayList1, v11, 1)) {
        }
        return q0.layout$default(q00, v2, v3, null, new l() {
            final List $itemsPlaceables;

            {
                this.$itemsPlaceables = list0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                List list0 = this.$itemsPlaceables;
                int v = list0.size();
                int v2 = 0;
                for(int v1 = 0; v1 < v; ++v1) {
                    Object object0 = list0.get(v1);
                    M0.placeRelative$default(m00, ((N0)object0), v2, 0, 0.0f, 4, null);
                    v2 += ((N0)object0).getWidth();
                }
            }
        }, 4, null);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.EqualWeightContentMeasurePolicy.measure.1 extends Lambda implements l {
            public static final androidx.compose.material3.EqualWeightContentMeasurePolicy.measure.1 INSTANCE;

            static {
                androidx.compose.material3.EqualWeightContentMeasurePolicy.measure.1.INSTANCE = new androidx.compose.material3.EqualWeightContentMeasurePolicy.measure.1();
            }

            public androidx.compose.material3.EqualWeightContentMeasurePolicy.measure.1() {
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
}

