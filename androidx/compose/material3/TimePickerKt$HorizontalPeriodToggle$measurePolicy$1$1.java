package androidx.compose.material3;

import B.e;
import G.g0;
import U7.l;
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
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class TimePickerKt.HorizontalPeriodToggle.measurePolicy.1.1 implements n0 {
    public static final TimePickerKt.HorizontalPeriodToggle.measurePolicy.1.1 INSTANCE;

    static {
        TimePickerKt.HorizontalPeriodToggle.measurePolicy.1.1.INSTANCE = new TimePickerKt.HorizontalPeriodToggle.measurePolicy.1.1();  // 初始化器: Ljava/lang/Object;-><init>()V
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
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            m0 m00 = (m0)list0.get(v2);
            if(A.areEqual(P.getLayoutId(m00), "Spacer")) {
                N0 n00 = m00.measure-BRTryo0(c.copy-Zbe2FdA$default(v, 0, q00.roundToPx-0680j_4(g0.INSTANCE.getPeriodSelectorOutlineWidth-D9Ej5fM()), 0, 0, 12, null));
                ArrayList arrayList0 = new ArrayList(list0.size());
                int v3 = list0.size();
                for(int v4 = 0; v4 < v3; ++v4) {
                    Object object0 = list0.get(v4);
                    if(!A.areEqual(P.getLayoutId(((m0)object0)), "Spacer")) {
                        arrayList0.add(object0);
                    }
                }
                ArrayList arrayList1 = new ArrayList(arrayList0.size());
                int v5 = arrayList0.size();
                for(int v6 = 0; v6 < v5; v6 = e.d(((m0)arrayList0.get(v6)), c.copy-Zbe2FdA$default(v, 0, c.getMaxWidth-impl(v) / 2, 0, 0, 12, null), arrayList1, v6, 1)) {
                }
                return q0.layout$default(q00, c.getMaxWidth-impl(v), c.getMaxHeight-impl(v), null, new l(n00) {
                    final List $items;
                    final N0 $spacerPlaceable;

                    {
                        this.$items = list0;
                        this.$spacerPlaceable = n00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((M0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(M0 m00) {
                        M0.place$default(m00, ((N0)this.$items.get(0)), 0, 0, 0.0f, 4, null);
                        M0.place$default(m00, ((N0)this.$items.get(1)), ((N0)this.$items.get(0)).getWidth(), 0, 0.0f, 4, null);
                        int v = ((N0)this.$items.get(0)).getWidth();
                        M0.place$default(m00, this.$spacerPlaceable, v - this.$spacerPlaceable.getWidth() / 2, 0, 0.0f, 4, null);
                    }
                }, 4, null);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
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

