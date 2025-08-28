package androidx.compose.material3;

import U7.l;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.s;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.Ref.IntRef;

public final class AlertDialogKt.AlertDialogFlowRow.1.1 implements n0 {
    public final float a;
    public final float b;

    public AlertDialogKt.AlertDialogFlowRow.1.1(float f, float f1) {
        super();
        this.a = f;
        this.b = f1;
    }

    public static final void a(ArrayList arrayList0, Ref.IntRef ref$IntRef0, q0 q00, float f, ArrayList arrayList1, ArrayList arrayList2, Ref.IntRef ref$IntRef1, ArrayList arrayList3, Ref.IntRef ref$IntRef2, Ref.IntRef ref$IntRef3) {
        if(!arrayList0.isEmpty()) {
            int v = ref$IntRef0.element;
            ref$IntRef0.element = q00.roundToPx-0680j_4(f) + v;
        }
        arrayList0.add(0, s0.toList(arrayList1));
        arrayList2.add(ref$IntRef1.element);
        arrayList3.add(ref$IntRef0.element);
        ref$IntRef0.element += ref$IntRef1.element;
        ref$IntRef2.element = Math.max(ref$IntRef2.element, ref$IntRef3.element);
        arrayList1.clear();
        ref$IntRef3.element = 0;
        ref$IntRef1.element = 0;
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
        int v4;
        N0 n01;
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        Ref.IntRef ref$IntRef1 = new Ref.IntRef();
        ArrayList arrayList3 = new ArrayList();
        Ref.IntRef ref$IntRef2 = new Ref.IntRef();
        Ref.IntRef ref$IntRef3 = new Ref.IntRef();
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; v2 = v4 + 1) {
            N0 n00 = ((m0)list0.get(v2)).measure-BRTryo0(v);
            float f = this.a;
            if(arrayList3.isEmpty()) {
                v4 = v2;
                n01 = n00;
            }
            else {
                int v3 = ref$IntRef2.element;
                if(n00.getWidth() + (q00.roundToPx-0680j_4(f) + v3) > c.getMaxWidth-impl(v)) {
                    n01 = n00;
                    v4 = v2;
                    AlertDialogKt.AlertDialogFlowRow.1.1.a(arrayList0, ref$IntRef1, q00, this.b, arrayList3, arrayList1, ref$IntRef3, arrayList2, ref$IntRef0, ref$IntRef2);
                }
            }
            if(!arrayList3.isEmpty()) {
                int v5 = ref$IntRef2.element;
                ref$IntRef2.element = q00.roundToPx-0680j_4(f) + v5;
            }
            arrayList3.add(n01);
            ref$IntRef2.element = n01.getWidth() + ref$IntRef2.element;
            ref$IntRef3.element = Math.max(ref$IntRef3.element, n01.getHeight());
        }
        if(!arrayList3.isEmpty()) {
            AlertDialogKt.AlertDialogFlowRow.1.1.a(arrayList0, ref$IntRef1, q00, this.b, arrayList3, arrayList1, ref$IntRef3, arrayList2, ref$IntRef0, ref$IntRef2);
        }
        int v6 = Math.max(ref$IntRef0.element, c.getMinWidth-impl(v));
        return q0.layout$default(q00, v6, Math.max(ref$IntRef1.element, c.getMinHeight-impl(v)), null, new l(q00, this.a, v6, arrayList2) {
            final List $crossAxisPositions;
            final int $mainAxisLayoutSize;
            final float $mainAxisSpacing;
            final List $sequences;
            final q0 $this_Layout;

            {
                this.$sequences = list0;
                this.$this_Layout = q00;
                this.$mainAxisSpacing = f;
                this.$mainAxisLayoutSize = v;
                this.$crossAxisPositions = list1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                List list0 = this.$sequences;
                q0 q00 = this.$this_Layout;
                float f = this.$mainAxisSpacing;
                int v = this.$mainAxisLayoutSize;
                List list1 = this.$crossAxisPositions;
                int v1 = list0.size();
                for(int v2 = 0; v2 < v1; ++v2) {
                    List list2 = (List)list0.get(v2);
                    int v3 = list2.size();
                    int[] arr_v = new int[v3];
                    for(int v4 = 0; v4 < v3; ++v4) {
                        arr_v[v4] = ((N0)list2.get(v4)).getWidth() + (v4 >= h0.getLastIndex(list2) ? 0 : q00.roundToPx-0680j_4(f));
                    }
                    s s0 = Arrangement.INSTANCE.getEnd();
                    int[] arr_v1 = new int[v3];
                    for(int v5 = 0; v5 < v3; ++v5) {
                        arr_v1[v5] = 0;
                    }
                    int[] arr_v2 = arr_v1;
                    s0.arrange(q00, v, arr_v, q00.getLayoutDirection(), arr_v1);
                    int v6 = list2.size();
                    for(int v7 = 0; v7 < v6; ++v7) {
                        M0.place$default(m00, ((N0)list2.get(v7)), arr_v2[v7], ((Number)list1.get(v2)).intValue(), 0.0f, 4, null);
                    }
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

