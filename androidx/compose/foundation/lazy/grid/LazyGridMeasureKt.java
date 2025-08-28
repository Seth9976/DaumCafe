package androidx.compose.foundation.lazy.grid;

import U7.l;
import U7.q;
import Z7.B;
import Z7.n;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.A;
import androidx.compose.foundation.layout.s;
import androidx.compose.foundation.lazy.layout.D;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.runtime.D0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.d;
import g0.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.v;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

public abstract class LazyGridMeasureKt {
    public static final u measureLazyGrid-OZKpZRA(int v, y y0, w w0, int v1, int v2, int v3, int v4, int v5, int v6, float f, long v7, boolean z, A a0, s s0, boolean z1, e e0, D d0, int v8, List list0, V v9, D0 d00, u0 u00, l l0, q q0) {
        float f3;
        int v74;
        int v73;
        int v55;
        x x6;
        int v53;
        float f2;
        int v46;
        int v42;
        int v41;
        x x5;
        int v37;
        boolean z5;
        int v36;
        boolean z4;
        int v32;
        int v31;
        int v30;
        if(v2 < 0) {
            throw new IllegalArgumentException("negative beforeContentPadding");
        }
        if(v3 < 0) {
            throw new IllegalArgumentException("negative afterContentPadding");
        }
        if(v <= 0) {
            int v10 = c.getMinWidth-impl(v7);
            int v11 = c.getMinHeight-impl(v7);
            d0.onMeasured(0, v10, v11, new ArrayList(), w0.getKeyIndexMap(), w0, z, false, v8, false, 0, 0, v9, u00);
            long v12 = d0.getMinSizeToFitDisappearingItems-YbymL2g();
            if(!g0.A.equals-impl0(v12, g0.A.Companion.getZero-YbymL2g())) {
                v10 = d.constrainWidth-K40F9xA(v7, g0.A.getWidth-impl(v12));
                v11 = d.constrainHeight-K40F9xA(v7, g0.A.getHeight-impl(v12));
            }
            Object object0 = q0.invoke(v10, v11, androidx.compose.foundation.lazy.grid.LazyGridMeasureKt.measureLazyGrid.3.INSTANCE);
            List list1 = h0.emptyList();
            return z ? new u(null, 0, false, 0.0f, ((o0)object0), false, v9, e0, v8, l0, list1, -v2, v1 + v3, 0, z1, Orientation.Vertical, v3, v4) : new u(null, 0, false, 0.0f, ((o0)object0), false, v9, e0, v8, l0, list1, -v2, v1 + v3, 0, z1, Orientation.Horizontal, v3, v4);
        }
        int v13 = Math.round(f);
        int v14 = v6 - v13;
        if(v5 == 0 && v14 < 0) {
            v13 += v14;
            v14 = 0;
        }
        v v15 = new v();
        int v16 = (v4 >= 0 ? 0 : v4) - v2;
        int v17 = v14 + v16;
        int v18 = v5;
        while(v17 < 0 && v18 > 0) {
            --v18;
            x x0 = y0.getAndMeasure(v18);
            v15.add(0, x0);
            v17 += x0.getMainAxisSizeWithSpacings();
        }
        if(v17 < v16) {
            v13 += v17;
            v17 = v16;
        }
        int v19 = v17 - v16;
        int v20 = v1 + v3;
        int v21 = v18;
        int v22 = B.coerceAtLeast(v20, 0);
        int v23 = -v19;
        int v24 = v21;
        int v25 = v19;
        int v26 = 0;
        boolean z2 = false;
        while(v26 < v15.size()) {
            if(v23 >= v22) {
                v15.remove(v26);
                z2 = true;
            }
            else {
                ++v24;
                v23 += ((x)v15.get(v26)).getMainAxisSizeWithSpacings();
                ++v26;
            }
        }
        int v27 = v23;
        boolean z3 = z2;
        int v28 = v24;
        while(v28 < v && (v27 < v22 || v27 <= 0 || v15.isEmpty())) {
            x x1 = y0.getAndMeasure(v28);
            if(x1.isEmpty()) {
                break;
            }
            int v29 = x1.getMainAxisSizeWithSpacings() + v27;
            if(v29 <= v16) {
                v30 = v16;
                v31 = v29;
                if(((androidx.compose.foundation.lazy.grid.v)b0.last(x1.getItems())).getIndex() != v - 1) {
                    v32 = v28 + 1;
                    v25 -= x1.getMainAxisSizeWithSpacings();
                    z4 = true;
                    goto label_69;
                }
            }
            else {
                v30 = v16;
                v31 = v29;
            }
            v15.add(x1);
            z4 = z3;
            v32 = v21;
        label_69:
            ++v28;
            v21 = v32;
            v27 = v31;
            v16 = v30;
            z3 = z4;
        }
        if(v27 < v1) {
            int v33 = v1 - v27;
            int v34 = v27 + v33;
            int v35 = v21;
            v36 = v25 - v33;
            while(v36 < v2 && v35 > 0) {
                x x2 = y0.getAndMeasure(v35 - 1);
                v15.add(0, x2);
                v36 += x2.getMainAxisSizeWithSpacings();
                --v35;
            }
            z5 = z3;
            v13 += v33;
            if(v36 < 0) {
                v13 += v36;
                v37 = v34 + v36;
                v36 = 0;
            }
            else {
                v37 = v34;
            }
        }
        else {
            z5 = z3;
            v37 = v27;
            v36 = v25;
        }
        float f1 = W7.d.getSign(Math.round(f)) != W7.d.getSign(v13) || Math.abs(Math.round(f)) < Math.abs(v13) ? f : ((float)v13);
        if(v36 < 0) {
            throw new IllegalArgumentException("negative initial offset");
        }
        x x3 = (x)v15.first();
        androidx.compose.foundation.lazy.grid.v v38 = (androidx.compose.foundation.lazy.grid.v)b0.firstOrNull(x3.getItems());
        int v39 = v38 == null ? 0 : v38.getIndex();
        x x4 = (x)v15.lastOrNull();
        if(x4 == null) {
        label_113:
            x5 = x3;
            v42 = v36;
            v41 = 0;
        }
        else {
            androidx.compose.foundation.lazy.grid.v[] arr_v = x4.getItems();
            if(arr_v != null) {
                androidx.compose.foundation.lazy.grid.v v40 = (androidx.compose.foundation.lazy.grid.v)b0.lastOrNull(arr_v);
                if(v40 != null) {
                    x5 = x3;
                    v41 = v40.getIndex();
                    v42 = v36;
                    goto label_116;
                }
            }
            goto label_113;
        }
    label_116:
        int v43 = list0.size();
        List list2 = null;
        List list3 = null;
        int v44 = 0;
        while(v44 < v43) {
            int v45 = ((Number)list0.get(v44)).intValue();
            if(v45 < 0 || v45 >= v39) {
                f2 = f1;
                v46 = v39;
            }
            else {
                v46 = v39;
                int v47 = y0.spanOf(v45);
                f2 = f1;
                androidx.compose.foundation.lazy.grid.v v48 = w0.getAndMeasure--hBUhpc(v45, 0, v47, y0.childConstraints-JhjzzOo$foundation_release(0, v47));
                if(list3 == null) {
                    list3 = new ArrayList();
                }
                list3.add(v48);
            }
            ++v44;
            v39 = v46;
            f1 = f2;
        }
        if(list3 == null) {
            list3 = h0.emptyList();
        }
        int v49 = list0.size();
        int v50 = 0;
        while(v50 < v49) {
            int v51 = ((Number)list0.get(v50)).intValue();
            if(v41 + 1 > v51 || v51 >= v) {
                v53 = v49;
            }
            else {
                int v52 = y0.spanOf(v51);
                v53 = v49;
                androidx.compose.foundation.lazy.grid.v v54 = w0.getAndMeasure--hBUhpc(v51, 0, v52, y0.childConstraints-JhjzzOo$foundation_release(0, v52));
                if(list2 == null) {
                    list2 = new ArrayList();
                }
                list2.add(v54);
            }
            ++v50;
            v49 = v53;
        }
        if(list2 == null) {
            list2 = h0.emptyList();
        }
        if(v2 > 0 || v4 < 0) {
            int v56 = v15.size();
            x6 = x5;
            int v57 = v42;
            int v58 = 0;
            while(v58 < v56) {
                int v59 = ((x)v15.get(v58)).getMainAxisSizeWithSpacings();
                if(v57 == 0 || v59 > v57 || v58 == h0.getLastIndex(v15)) {
                    break;
                }
                v57 -= v59;
                ++v58;
                x6 = (x)v15.get(v58);
            }
            v55 = v57;
        }
        else {
            x6 = x5;
            v55 = v42;
        }
        int v60 = z ? c.getMaxWidth-impl(v7) : d.constrainWidth-K40F9xA(v7, v37);
        int v61 = z ? d.constrainHeight-K40F9xA(v7, v37) : c.getMaxHeight-impl(v7);
        int v62 = z ? v61 : v60;
        boolean z6 = v37 < Math.min(v62, v1);
        if(z6 && -v36 != 0) {
            throw new IllegalStateException("non-zero firstLineScrollOffset");
        }
        int v63 = v15.size();
        int v65 = 0;
        for(int v64 = 0; v64 < v63; ++v64) {
            v65 += ((x)v15.get(v64)).getItems().length;
        }
        ArrayList arrayList0 = new ArrayList(v65);
        if(z6) {
            if(!list3.isEmpty() || !list2.isEmpty()) {
                throw new IllegalArgumentException("no items");
            }
            int v66 = v15.size();
            int[] arr_v1 = new int[v66];
            for(int v67 = 0; v67 < v66; ++v67) {
                arr_v1[v67] = ((x)v15.get((z1 ? v66 - v67 - 1 : v67))).getMainAxisSize();
            }
            int[] arr_v2 = new int[v66];
            for(int v68 = 0; v68 < v66; ++v68) {
                arr_v2[v68] = 0;
            }
            if(z) {
                if(a0 == null) {
                    throw new IllegalArgumentException("null verticalArrangement");
                }
                a0.arrange(e0, v62, arr_v1, arr_v2);
                goto label_209;
            }
            else {
                if(s0 == null) {
                    throw new IllegalArgumentException("null horizontalArrangement");
                }
                s0.arrange(e0, v62, arr_v1, LayoutDirection.Ltr, arr_v2);
            label_209:
                n n0 = b0.getIndices(arr_v2);
                if(z1) {
                    n0 = B.reversed(n0);
                }
                int v69 = n0.getFirst();
                int v70 = n0.getLast();
                int v71 = n0.getStep();
                if(v71 > 0 && v69 <= v70 || v71 < 0 && v70 <= v69) {
                    while(true) {
                        int v72 = arr_v2[v69];
                        if(z1) {
                            v73 = v66;
                            v74 = v66 - v69 - 1;
                        }
                        else {
                            v73 = v66;
                            v74 = v69;
                        }
                        x x7 = (x)v15.get(v74);
                        if(z1) {
                            v72 = v62 - v72 - x7.getMainAxisSize();
                        }
                        androidx.compose.foundation.lazy.grid.v[] arr_v3 = x7.position(v72, v60, v61);
                        for(int v75 = 0; v75 < arr_v3.length; ++v75) {
                            arrayList0.add(arr_v3[v75]);
                        }
                        if(v69 == v70) {
                            break;
                        }
                        v69 += v71;
                        v66 = v73;
                    }
                }
                f3 = f1;
            }
        }
        else {
            int v76 = list3.size() - 1;
            if(v76 >= 0) {
                int v77 = -v36;
                while(true) {
                    androidx.compose.foundation.lazy.grid.v v78 = (androidx.compose.foundation.lazy.grid.v)list3.get(v76);
                    v77 -= v78.getMainAxisSizeWithSpacings();
                    v78.position(v77, 0, v60, v61);
                    arrayList0.add(v78);
                    if(v76 - 1 < 0) {
                        break;
                    }
                    --v76;
                }
            }
            int v79 = v15.size();
            int v80 = -v36;
            for(int v81 = 0; v81 < v79; ++v81) {
                x x8 = (x)v15.get(v81);
                androidx.compose.foundation.lazy.grid.v[] arr_v4 = x8.position(v80, v60, v61);
                for(int v82 = 0; v82 < arr_v4.length; ++v82) {
                    arrayList0.add(arr_v4[v82]);
                }
                v80 += x8.getMainAxisSizeWithSpacings();
            }
            int v83 = list2.size();
            for(int v84 = 0; v84 < v83; ++v84) {
                androidx.compose.foundation.lazy.grid.v v85 = (androidx.compose.foundation.lazy.grid.v)list2.get(v84);
                v85.position(v80, 0, v60, v61);
                arrayList0.add(v85);
                v80 += v85.getMainAxisSizeWithSpacings();
            }
            f3 = f1;
        }
        d0.onMeasured(((int)f3), v60, v61, arrayList0, w0.getKeyIndexMap(), w0, z, false, v8, false, v55, v37, v9, u00);
        long v86 = d0.getMinSizeToFitDisappearingItems-YbymL2g();
        if(!g0.A.equals-impl0(v86, g0.A.Companion.getZero-YbymL2g())) {
            v60 = d.constrainWidth-K40F9xA(v7, Math.max(v60, g0.A.getWidth-impl(v86)));
            v61 = d.constrainHeight-K40F9xA(v7, Math.max(v61, g0.A.getHeight-impl(v86)));
        }
        boolean z7 = v41 != v - 1 || v37 > v1;
        o0 o00 = (o0)q0.invoke(v60, v61, new l(arrayList0, d00) {
            final D0 $placementScopeInvalidator;
            final List $positionedItems;

            {
                this.$positionedItems = list0;
                this.$placementScopeInvalidator = d00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                List list0 = this.$positionedItems;
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    ((androidx.compose.foundation.lazy.grid.v)list0.get(v1)).place(m00);
                }
                k0.attachToScope-impl(this.$placementScopeInvalidator);
            }
        });
        if(list3.isEmpty() && list2.isEmpty()) {
            return z ? new u(x6, v55, z7, f3, o00, z5, v9, e0, v8, l0, arrayList0, -v2, v20, v, z1, Orientation.Vertical, v3, v4) : new u(x6, v55, z7, f3, o00, z5, v9, e0, v8, l0, arrayList0, -v2, v20, v, z1, Orientation.Horizontal, v3, v4);
        }
        ArrayList arrayList1 = new ArrayList(arrayList0.size());
        int v87 = arrayList0.size();
        for(int v88 = 0; v88 < v87; ++v88) {
            Object object1 = arrayList0.get(v88);
            int v89 = ((androidx.compose.foundation.lazy.grid.v)object1).getIndex();
            if(v39 <= v89 && v89 <= v41) {
                arrayList1.add(object1);
            }
        }
        return z ? new u(x6, v55, z7, f3, o00, z5, v9, e0, v8, l0, arrayList1, -v2, v20, v, z1, Orientation.Vertical, v3, v4) : new u(x6, v55, z7, f3, o00, z5, v9, e0, v8, l0, arrayList1, -v2, v20, v, z1, Orientation.Horizontal, v3, v4);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.lazy.grid.LazyGridMeasureKt.measureLazyGrid.3 extends Lambda implements l {
            public static final androidx.compose.foundation.lazy.grid.LazyGridMeasureKt.measureLazyGrid.3 INSTANCE;

            static {
                androidx.compose.foundation.lazy.grid.LazyGridMeasureKt.measureLazyGrid.3.INSTANCE = new androidx.compose.foundation.lazy.grid.LazyGridMeasureKt.measureLazyGrid.3();
            }

            public androidx.compose.foundation.lazy.grid.LazyGridMeasureKt.measureLazyGrid.3() {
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

