package androidx.compose.foundation.lazy;

import U7.l;
import Z7.B;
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
import kotlin.collections.s0;
import kotlin.collections.v;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

public abstract class LazyListMeasureKt {
    public static final o measureLazyList-x0Ok8Vo(int v, q q0, int v1, int v2, int v3, int v4, int v5, int v6, float f, long v7, boolean z, List list0, A a0, s s0, boolean z1, e e0, D d0, int v8, List list1, boolean z2, boolean z3, n n0, V v9, D0 d00, u0 u00, U7.q q1) {
        int v102;
        p p12;
        v v101;
        float f7;
        int v91;
        int v90;
        int v85;
        int v71;
        Object object4;
        p p7;
        float f6;
        Object object3;
        p p6;
        Object object1;
        int v62;
        List list5;
        k k0;
        int v57;
        ArrayList arrayList1;
        p p4;
        float f4;
        int v44;
        int v42;
        int v41;
        int v40;
        int v39;
        int v36;
        int v33;
        int v32;
        int v14;
        if(v2 < 0) {
            throw new IllegalArgumentException("invalid beforeContentPadding");
        }
        if(v3 < 0) {
            throw new IllegalArgumentException("invalid afterContentPadding");
        }
        if(v <= 0) {
            int v10 = c.getMinWidth-impl(v7);
            int v11 = c.getMinHeight-impl(v7);
            d0.onMeasured(0, v10, v11, new ArrayList(), q0.getKeyIndexMap(), q0, z, z3, 1, z2, 0, 0, v9, u00);
            if(!z3) {
                long v12 = d0.getMinSizeToFitDisappearingItems-YbymL2g();
                if(!g0.A.equals-impl0(v12, g0.A.Companion.getZero-YbymL2g())) {
                    v10 = d.constrainWidth-K40F9xA(v7, g0.A.getWidth-impl(v12));
                    v11 = d.constrainHeight-K40F9xA(v7, g0.A.getHeight-impl(v12));
                }
            }
            Object object0 = q1.invoke(v10, v11, androidx.compose.foundation.lazy.LazyListMeasureKt.measureLazyList.3.INSTANCE);
            List list2 = h0.emptyList();
            return z ? new o(null, 0, false, 0.0f, ((o0)object0), 0.0f, false, v9, e0, q0.getChildConstraints-msEJaDk(), list2, -v2, v1 + v3, 0, z1, Orientation.Vertical, v3, v4, null) : new o(null, 0, false, 0.0f, ((o0)object0), 0.0f, false, v9, e0, q0.getChildConstraints-msEJaDk(), list2, -v2, v1 + v3, 0, z1, Orientation.Horizontal, v3, v4, null);
        }
        int v13 = v5;
        if(v13 >= v) {
            v13 = v - 1;
            v14 = 0;
        }
        else {
            v14 = v6;
        }
        int v15 = Math.round(f);
        int v16 = v14 - v15;
        if(v13 == 0 && v16 < 0) {
            v15 += v16;
            v16 = 0;
        }
        v v17 = new v();
        int v18 = (v4 >= 0 ? 0 : v4) - v2;
        int v19 = v16 + v18;
        int v20 = 0;
        while(v19 < 0 && v13 > 0) {
            p p0 = q.getAndMeasure-0kLqBqw$default(q0, v13 - 1, 0L, 2, null);
            v17.add(0, p0);
            v20 = Math.max(v20, p0.getCrossAxisSize());
            v19 += p0.getMainAxisSizeWithSpacings();
            --v13;
        }
        if(v19 < v18) {
            v15 += v19;
            v19 = v18;
        }
        int v21 = v19 - v18;
        int v22 = v1 + v3;
        int v23 = v13;
        int v24 = B.coerceAtLeast(v22, 0);
        int v25 = -v21;
        int v26 = v23;
        int v27 = 0;
        boolean z4 = false;
        while(v27 < v17.size()) {
            if(v25 >= v24) {
                v17.remove(v27);
                z4 = true;
            }
            else {
                ++v26;
                v25 += ((p)v17.get(v27)).getMainAxisSizeWithSpacings();
                ++v27;
            }
        }
        int v28 = v20;
        boolean z5 = z4;
        int v29 = v26;
        int v30 = v21;
        while(v29 < v && (v25 < v24 || v25 <= 0 || v17.isEmpty())) {
            p p1 = q.getAndMeasure-0kLqBqw$default(q0, v29, 0L, 2, null);
            int v31 = p1.getMainAxisSizeWithSpacings() + v25;
            if(v31 <= v18) {
                v32 = v31;
                if(v29 != v - 1) {
                    v33 = v29 + 1;
                    v30 -= p1.getMainAxisSizeWithSpacings();
                    z5 = true;
                    goto label_74;
                }
            }
            else {
                v32 = v31;
            }
            v17.add(p1);
            v28 = Math.max(v28, p1.getCrossAxisSize());
            v33 = v23;
        label_74:
            ++v29;
            v23 = v33;
            v25 = v32;
        }
        if(v25 < v1) {
            int v34 = v1 - v25;
            int v35 = v25 + v34;
            v36 = v28;
            int v37 = v30 - v34;
            int v38;
            for(v38 = v23; v37 < v2 && v38 > 0; --v38) {
                p p2 = q.getAndMeasure-0kLqBqw$default(q0, v38 - 1, 0L, 2, null);
                v17.add(0, p2);
                v36 = Math.max(v36, p2.getCrossAxisSize());
                v37 += p2.getMainAxisSizeWithSpacings();
            }
            v39 = v29;
            v40 = v34 + v15;
            if(v37 < 0) {
                v40 += v37;
                v41 = v35 + v37;
                v42 = 0;
            }
            else {
                v41 = v35;
                v42 = v37;
            }
        }
        else {
            v39 = v29;
            v41 = v25;
            v36 = v28;
            v40 = v15;
            v42 = v30;
            v38 = v23;
        }
        float f1 = W7.d.getSign(Math.round(f)) != W7.d.getSign(v40) || Math.abs(Math.round(f)) < Math.abs(v40) ? f : ((float)v40);
        float f2 = f - f1;
        float f3 = !z3 || v40 <= v15 || f2 > 0.0f ? 0.0f : ((float)(v40 - v15)) + f2;
        if(v42 < 0) {
            throw new IllegalArgumentException("negative currentFirstItemScrollOffset");
        }
        int v43 = -v42;
        p p3 = (p)v17.first();
        if(v2 > 0 || v4 < 0) {
            int v45 = v17.size();
            p p5 = p3;
            int v46 = 0;
            while(true) {
                if(v46 < v45) {
                    int v47 = ((p)v17.get(v46)).getMainAxisSizeWithSpacings();
                    if(v42 != 0 && v47 <= v42) {
                        f4 = f3;
                        if(v46 == h0.getLastIndex(v17)) {
                            break;
                        }
                        v42 -= v47;
                        ++v46;
                        p5 = (p)v17.get(v46);
                        f3 = f4;
                        continue;
                    }
                }
                f4 = f3;
                break;
            }
            p4 = p5;
            v44 = v42;
        }
        else {
            v44 = v42;
            f4 = f3;
            p4 = p3;
        }
        int v48 = Math.max(0, v38 - v8);
        int v49 = v38 - 1;
        List list3 = null;
        if(v48 <= v49) {
            while(true) {
                if(list3 == null) {
                    list3 = new ArrayList();
                }
                list3.add(q.getAndMeasure-0kLqBqw$default(q0, v49, 0L, 2, null));
                if(v49 == v48) {
                    break;
                }
                --v49;
            }
        }
        int v50 = list1.size() - 1;
        if(v50 >= 0) {
            while(true) {
                int v51 = ((Number)list1.get(v50)).intValue();
                if(v51 < v48) {
                    if(list3 == null) {
                        list3 = new ArrayList();
                    }
                    list3.add(q.getAndMeasure-0kLqBqw$default(q0, v51, 0L, 2, null));
                }
                if(v50 - 1 < 0) {
                    break;
                }
                --v50;
            }
        }
        if(list3 == null) {
            list3 = h0.emptyList();
        }
        int v52 = list3.size();
        int v53 = v36;
        for(int v54 = 0; v54 < v52; ++v54) {
            v53 = Math.max(v53, ((p)list3.get(v54)).getCrossAxisSize());
        }
        int v55 = Math.min(((p)s0.last(v17)).getIndex() + v8, v - 1);
        int v56 = ((p)s0.last(v17)).getIndex() + 1;
        if(v56 <= v55) {
            for(ArrayList arrayList0 = null; true; arrayList0 = arrayList1) {
                if(arrayList0 == null) {
                    arrayList0 = new ArrayList();
                }
                arrayList1 = arrayList0;
                v57 = v43;
                arrayList1.add(q.getAndMeasure-0kLqBqw$default(q0, v56, 0L, 2, null));
                if(v56 == v55) {
                    break;
                }
                ++v56;
                v43 = v57;
            }
        }
        else {
            v57 = v43;
            arrayList1 = null;
        }
        if(!z3 || n0 == null || ((o)n0).getVisibleItemsInfo().isEmpty()) {
            v62 = v41;
            list5 = arrayList1;
        }
        else {
            List list4 = ((o)n0).getVisibleItemsInfo();
            for(int v58 = list4.size() - 1; true; --v58) {
                k0 = null;
                if(-1 >= v58) {
                    break;
                }
                if(((p)(((k)list4.get(v58)))).getIndex() > v55 && (v58 == 0 || ((p)(((k)list4.get(v58 - 1)))).getIndex() <= v55)) {
                    k0 = (k)list4.get(v58);
                    break;
                }
            }
            k k1 = (k)s0.last(((o)n0).getVisibleItemsInfo());
            if(k0 == null) {
                v62 = v41;
                list5 = arrayList1;
            }
            else {
                int v59 = ((p)k0).getIndex();
                int v60 = Math.min(((p)k1).getIndex(), v - 1);
                if(v59 <= v60) {
                    int v61 = v59;
                    list5 = arrayList1;
                    while(true) {
                        v62 = v41;
                        if(list5 == null) {
                            p6 = null;
                        }
                        else {
                            int v63 = list5.size();
                            int v64 = 0;
                            while(true) {
                                object1 = null;
                                if(v64 < v63) {
                                    Object object2 = list5.get(v64);
                                    if(((p)object2).getIndex() == v61) {
                                        object1 = object2;
                                    }
                                    else {
                                        ++v64;
                                        continue;
                                    }
                                }
                                break;
                            }
                            p6 = (p)object1;
                        }
                        if(p6 == null) {
                            if(list5 == null) {
                                list5 = new ArrayList();
                            }
                            list5.add(q.getAndMeasure-0kLqBqw$default(q0, v61, 0L, 2, null));
                        }
                        if(v61 == v60) {
                            break;
                        }
                        ++v61;
                        v41 = v62;
                    }
                }
                else {
                    v62 = v41;
                    list5 = arrayList1;
                }
            }
            float f5 = ((float)(((o)n0).getViewportEndOffset() - ((p)k1).getOffset() - ((p)k1).getSize())) - f1;
            if(f5 > 0.0f) {
                int v65 = ((p)k1).getIndex() + 1;
                int v66 = 0;
                while(v65 < v && ((float)v66) < f5) {
                    if(v65 <= v55) {
                        int v67 = v17.size();
                        int v68 = 0;
                        while(true) {
                            if(v68 < v67) {
                                object3 = v17.get(v68);
                                f6 = f5;
                                if(((p)object3).getIndex() == v65) {
                                    break;
                                }
                                else {
                                    ++v68;
                                    f5 = f6;
                                    continue;
                                }
                            }
                            f6 = f5;
                            object3 = null;
                            break;
                        }
                        p7 = (p)object3;
                    }
                    else {
                        f6 = f5;
                        if(list5 == null) {
                            p7 = null;
                        }
                        else {
                            int v69 = list5.size();
                            int v70 = 0;
                            while(true) {
                                object4 = null;
                                if(v70 < v69) {
                                    Object object5 = list5.get(v70);
                                    if(((p)object5).getIndex() == v65) {
                                        object4 = object5;
                                    }
                                    else {
                                        ++v70;
                                        continue;
                                    }
                                }
                                break;
                            }
                            p7 = (p)object4;
                        }
                    }
                    if(p7 == null) {
                        if(list5 == null) {
                            list5 = new ArrayList();
                        }
                        list5.add(q.getAndMeasure-0kLqBqw$default(q0, v65, 0L, 2, null));
                        ++v65;
                        v71 = ((p)s0.last(list5)).getMainAxisSizeWithSpacings();
                    }
                    else {
                        ++v65;
                        v71 = p7.getMainAxisSizeWithSpacings();
                    }
                    v66 += v71;
                    f5 = f6;
                }
            }
        }
        if(list5 != null && ((p)s0.last(list5)).getIndex() > v55) {
            v55 = ((p)s0.last(list5)).getIndex();
        }
        int v72 = list1.size();
        for(int v73 = 0; v73 < v72; ++v73) {
            int v74 = ((Number)list1.get(v73)).intValue();
            if(v74 > v55) {
                if(list5 == null) {
                    list5 = new ArrayList();
                }
                list5.add(q.getAndMeasure-0kLqBqw$default(q0, v74, 0L, 2, null));
            }
        }
        if(list5 == null) {
            list5 = h0.emptyList();
        }
        int v75 = list5.size();
        int v76 = v53;
        for(int v77 = 0; v77 < v75; ++v77) {
            v76 = Math.max(v76, ((p)list5.get(v77)).getCrossAxisSize());
        }
        int v78 = !kotlin.jvm.internal.A.areEqual(p4, v17.first()) || !list3.isEmpty() || !list5.isEmpty() ? 0 : 1;
        int v79 = d.constrainWidth-K40F9xA(v7, (z ? v76 : v62));
        if(z) {
            v76 = v62;
        }
        int v80 = d.constrainHeight-K40F9xA(v7, v76);
        int v81 = z ? v80 : v79;
        boolean z6 = v62 < Math.min(v81, v1);
        if(z6 && v57 != 0) {
            throw new IllegalStateException("non-zero itemsScrollOffset");
        }
        ArrayList arrayList2 = new ArrayList(list5.size() + (list3.size() + v17.size()));
        if(z6) {
            if(!list3.isEmpty() || !list5.isEmpty()) {
                throw new IllegalArgumentException("no extra items");
            }
            int v82 = v17.size();
            int[] arr_v = new int[v82];
            for(int v83 = 0; v83 < v82; ++v83) {
                arr_v[v83] = ((p)v17.get((z1 ? v82 - v83 - 1 : v83))).getSize();
            }
            int[] arr_v1 = new int[v82];
            for(int v84 = 0; v84 < v82; ++v84) {
                arr_v1[v84] = 0;
            }
            if(z) {
                if(a0 == null) {
                    throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                }
                v85 = v78;
                a0.arrange(e0, v81, arr_v, arr_v1);
            }
            else {
                v85 = v78;
                if(s0 == null) {
                    throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
                }
                s0.arrange(e0, v81, arr_v, LayoutDirection.Ltr, arr_v1);
            }
            Z7.n n1 = b0.getIndices(arr_v1);
            if(z1) {
                n1 = B.reversed(n1);
            }
            int v86 = n1.getFirst();
            int v87 = n1.getLast();
            int v88 = n1.getStep();
            if(v88 > 0 && v86 <= v87 || v88 < 0 && v87 <= v86) {
                while(true) {
                    int v89 = arr_v1[v86];
                    if(z1) {
                        v90 = v82;
                        v91 = v82 - v86 - 1;
                    }
                    else {
                        v90 = v82;
                        v91 = v86;
                    }
                    p p8 = (p)v17.get(v91);
                    if(z1) {
                        v89 = v81 - v89 - p8.getSize();
                    }
                    p8.position(v89, v79, v80);
                    arrayList2.add(p8);
                    if(v86 == v87) {
                        goto label_388;
                    }
                    v86 += v88;
                    v82 = v90;
                }
                throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
            }
        }
        else {
            v85 = v78;
            int v92 = list3.size();
            int v93 = v57;
            for(int v94 = 0; v94 < v92; ++v94) {
                p p9 = (p)list3.get(v94);
                v93 -= p9.getMainAxisSizeWithSpacings();
                p9.position(v93, v79, v80);
                arrayList2.add(p9);
            }
            int v95 = v17.size();
            int v96 = v57;
            for(int v97 = 0; v97 < v95; ++v97) {
                p p10 = (p)v17.get(v97);
                p10.position(v96, v79, v80);
                arrayList2.add(p10);
                v96 += p10.getMainAxisSizeWithSpacings();
            }
            int v98 = list5.size();
            for(int v99 = 0; v99 < v98; ++v99) {
                p p11 = (p)list5.get(v99);
                p11.position(v96, v79, v80);
                arrayList2.add(p11);
                v96 += p11.getMainAxisSizeWithSpacings();
            }
        }
    label_388:
        d0.onMeasured(((int)f1), v79, v80, arrayList2, q0.getKeyIndexMap(), q0, z, z3, 1, z2, v44, v62, v9, u00);
        if(z3) {
            v101 = v17;
            f7 = f1;
        }
        else {
            f7 = f1;
            long v100 = d0.getMinSizeToFitDisappearingItems-YbymL2g();
            v101 = v17;
            if(!g0.A.equals-impl0(v100, g0.A.Companion.getZero-YbymL2g())) {
                v79 = d.constrainWidth-K40F9xA(v7, Math.max(v79, g0.A.getWidth-impl(v100)));
                v80 = d.constrainHeight-K40F9xA(v7, Math.max(v80, g0.A.getHeight-impl(v100)));
            }
        }
        if(list0.isEmpty()) {
            v102 = v39;
            p12 = null;
        }
        else {
            p12 = i.findOrComposeLazyListHeader(arrayList2, q0, list0, v2, v79, v80);
            v102 = v39;
        }
        boolean z7 = v102 < v || v62 > v1;
        Object object6 = q1.invoke(v79, v80, new l(arrayList2, p12, z3, d00) {
            final p $headerItem;
            final boolean $isLookingAhead;
            final D0 $placementScopeInvalidator;
            final List $positionedItems;

            {
                this.$positionedItems = list0;
                this.$headerItem = p0;
                this.$isLookingAhead = z;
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
                p p0 = this.$headerItem;
                boolean z = this.$isLookingAhead;
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    p p1 = (p)list0.get(v1);
                    if(p1 != p0) {
                        p1.place(m00, z);
                    }
                }
                p p2 = this.$headerItem;
                if(p2 != null) {
                    p2.place(m00, this.$isLookingAhead);
                }
                k0.attachToScope-impl(this.$placementScopeInvalidator);
            }
        });
        if(v85 != 0) {
            return z ? new o(p4, v44, z7, f7, ((o0)object6), f4, z5, v9, e0, q0.getChildConstraints-msEJaDk(), arrayList2, -v2, v22, v, z1, Orientation.Vertical, v3, v4, null) : new o(p4, v44, z7, f7, ((o0)object6), f4, z5, v9, e0, q0.getChildConstraints-msEJaDk(), arrayList2, -v2, v22, v, z1, Orientation.Horizontal, v3, v4, null);
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int v103 = arrayList2.size();
        for(int v104 = 0; v104 < v103; ++v104) {
            Object object7 = arrayList2.get(v104);
            p p13 = (p)object7;
            if(p13.getIndex() >= ((p)v101.first()).getIndex() && p13.getIndex() <= ((p)v101.last()).getIndex() || p13 == p12) {
                arrayList3.add(object7);
            }
        }
        return z ? new o(p4, v44, z7, f7, ((o0)object6), f4, z5, v9, e0, q0.getChildConstraints-msEJaDk(), arrayList3, -v2, v22, v, z1, Orientation.Vertical, v3, v4, null) : new o(p4, v44, z7, f7, ((o0)object6), f4, z5, v9, e0, q0.getChildConstraints-msEJaDk(), arrayList3, -v2, v22, v, z1, Orientation.Horizontal, v3, v4, null);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.lazy.LazyListMeasureKt.measureLazyList.3 extends Lambda implements l {
            public static final androidx.compose.foundation.lazy.LazyListMeasureKt.measureLazyList.3 INSTANCE;

            static {
                androidx.compose.foundation.lazy.LazyListMeasureKt.measureLazyList.3.INSTANCE = new androidx.compose.foundation.lazy.LazyListMeasureKt.measureLazyList.3();
            }

            public androidx.compose.foundation.lazy.LazyListMeasureKt.measureLazyList.3() {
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

