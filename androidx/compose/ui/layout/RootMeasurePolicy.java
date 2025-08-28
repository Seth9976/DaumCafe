package androidx.compose.ui.layout;

import B.e;
import U7.l;
import androidx.compose.ui.node.V;
import g0.c;
import g0.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class RootMeasurePolicy extends V {
    public static final int $stable;
    public static final RootMeasurePolicy INSTANCE;

    static {
        RootMeasurePolicy.INSTANCE = new RootMeasurePolicy("Undefined intrinsics block and it is required");  // 初始化器: Landroidx/compose/ui/node/V;-><init>(Ljava/lang/String;)V
    }

    @Override  // androidx.compose.ui.node.V
    public o0 measure-3p2s80s(q0 q00, List list0, long v) {
        if(list0.isEmpty()) {
            return q0.layout$default(q00, c.getMinWidth-impl(v), c.getMinHeight-impl(v), null, androidx.compose.ui.layout.RootMeasurePolicy.measure.1.INSTANCE, 4, null);
        }
        if(list0.size() == 1) {
            N0 n00 = ((m0)list0.get(0)).measure-BRTryo0(v);
            return q0.layout$default(q00, d.constrainWidth-K40F9xA(v, n00.getWidth()), d.constrainHeight-K40F9xA(v, n00.getHeight()), null, new l() {
                final N0 $placeable;

                {
                    this.$placeable = n00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((M0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(M0 m00) {
                    M0.placeRelativeWithLayer$default(m00, this.$placeable, 0, 0, 0.0f, null, 12, null);
                }
            }, 4, null);
        }
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v2 = list0.size();
        for(int v3 = 0; v3 < v2; v3 = e.d(((m0)list0.get(v3)), v, arrayList0, v3, 1)) {
        }
        int v4 = arrayList0.size();
        int v5 = 0;
        int v6 = 0;
        for(int v1 = 0; v1 < v4; ++v1) {
            N0 n01 = (N0)arrayList0.get(v1);
            v5 = Math.max(n01.getWidth(), v5);
            v6 = Math.max(n01.getHeight(), v6);
        }
        return q0.layout$default(q00, d.constrainWidth-K40F9xA(v, v5), d.constrainHeight-K40F9xA(v, v6), null, new l() {
            final List $placeables;

            {
                this.$placeables = list0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                List list0 = this.$placeables;
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    M0.placeRelativeWithLayer$default(m00, ((N0)list0.get(v1)), 0, 0, 0.0f, null, 12, null);
                }
            }
        }, 4, null);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.layout.RootMeasurePolicy.measure.1 extends Lambda implements l {
            public static final androidx.compose.ui.layout.RootMeasurePolicy.measure.1 INSTANCE;

            static {
                androidx.compose.ui.layout.RootMeasurePolicy.measure.1.INSTANCE = new androidx.compose.ui.layout.RootMeasurePolicy.measure.1();
            }

            public androidx.compose.ui.layout.RootMeasurePolicy.measure.1() {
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
}

