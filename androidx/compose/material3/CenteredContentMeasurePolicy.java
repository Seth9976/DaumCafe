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
import kotlin.jvm.internal.Ref.IntRef;

public final class CenteredContentMeasurePolicy implements n0 {
    public CenteredContentMeasurePolicy() {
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
        int v14;
        ArrayList arrayList0;
        int v1 = c.getMaxWidth-impl(v);
        int v2 = c.getMinHeight-impl(v);
        int v3 = list0.size();
        if(v3 < 1) {
            return q0.layout$default(q00, v1, v2, null, androidx.compose.material3.CenteredContentMeasurePolicy.measure.1.INSTANCE, 4, null);
        }
        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        if(!c.getHasBoundedWidth-impl(v)) {
            arrayList0 = new ArrayList(list0.size());
            int v5 = list0.size();
            for(int v4 = 0; v4 < v5; ++v4) {
                arrayList0.add(((m0)list0.get(v4)).measure-BRTryo0(d.constrain-N9IONVI(v, c.Companion.fixedHeight-OenEA2s(v2))));
            }
            return q0.layout$default(q00, v1, v2, null, new l(arrayList0) {
                final Ref.IntRef $barHorizontalPadding;
                final List $itemsPlaceables;

                {
                    this.$barHorizontalPadding = ref$IntRef0;
                    this.$itemsPlaceables = list0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((M0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(M0 m00) {
                    int v = this.$barHorizontalPadding.element;
                    List list0 = this.$itemsPlaceables;
                    int v1 = list0.size();
                    for(int v2 = 0; v2 < v1; ++v2) {
                        Object object0 = list0.get(v2);
                        M0.placeRelative$default(m00, ((N0)object0), v, 0, 0.0f, 4, null);
                        v += ((N0)object0).getWidth();
                    }
                }
            }, 4, null);
        }
        int v6 = ExpressiveNavigationBarKt.access$calculateCenteredContentHorizontalPadding(v3, v1);
        ref$IntRef0.element = v6;
        int v7 = (v1 - v6 * 2) / v3;
        int v8 = list0.size();
        for(int v9 = 0; v9 < v8; ++v9) {
            int v10 = ((m0)list0.get(v9)).maxIntrinsicHeight(v7);
            if(v2 < v10) {
                v2 = B.coerceAtMost(v10, c.getMaxHeight-impl(v));
            }
        }
        arrayList0 = new ArrayList(list0.size());
        int v11 = list0.size();
        for(int v12 = 0; v12 < v11; v12 = e.d(((m0)object0), d.constrain-N9IONVI(v, c.Companion.fixed-JhjzzOo(v14, v2)), arrayList0, v12, 1)) {
            Object object0 = list0.get(v12);
            int v13 = ((m0)object0).maxIntrinsicWidth(c.getMinHeight-impl(v));
            if(v7 < v13) {
                v14 = B.coerceAtMost(v13, v1 / v3);
                ref$IntRef0.element -= (v14 - v7) / 2;
            }
            else {
                v14 = v7;
            }
        }
        return q0.layout$default(q00, v1, v2, null, new l(arrayList0) {
            final Ref.IntRef $barHorizontalPadding;
            final List $itemsPlaceables;

            {
                this.$barHorizontalPadding = ref$IntRef0;
                this.$itemsPlaceables = list0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                int v = this.$barHorizontalPadding.element;
                List list0 = this.$itemsPlaceables;
                int v1 = list0.size();
                for(int v2 = 0; v2 < v1; ++v2) {
                    Object object0 = list0.get(v2);
                    M0.placeRelative$default(m00, ((N0)object0), v, 0, 0.0f, 4, null);
                    v += ((N0)object0).getWidth();
                }
            }
        }, 4, null);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.CenteredContentMeasurePolicy.measure.1 extends Lambda implements l {
            public static final androidx.compose.material3.CenteredContentMeasurePolicy.measure.1 INSTANCE;

            static {
                androidx.compose.material3.CenteredContentMeasurePolicy.measure.1.INSTANCE = new androidx.compose.material3.CenteredContentMeasurePolicy.measure.1();
            }

            public androidx.compose.material3.CenteredContentMeasurePolicy.measure.1() {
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

