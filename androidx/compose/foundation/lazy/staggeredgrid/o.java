package androidx.compose.foundation.lazy.staggeredgrid;

import W7.d;
import Z7.B;
import androidx.compose.foundation.lazy.layout.P;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.q0;
import g0.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.v;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;

public abstract class o {
    public static final int a(int[] arr_v) {
        int v = -1;
        int v1 = 0x80000000;
        for(int v2 = 0; v2 < arr_v.length; ++v2) {
            int v3 = arr_v[v2];
            if(v1 < v3) {
                v = v2;
                v1 = v3;
            }
        }
        return v;
    }

    public static final int b(int[] arr_v, long v) {
        int v1 = (int)(v >> 0x20);
        int v2 = 0x80000000;
        while(v1 < ((int)(v & 0xFFFFFFFFL))) {
            v2 = Math.max(v2, arr_v[v1]);
            ++v1;
        }
        return v2;
    }

    public static final r c(n n0, int v, int[] arr_v, int[] arr_v1, boolean z) {
        int v116;
        int v112;
        boolean z5;
        int v106;
        List list4;
        int[] arr_v23;
        int v100;
        int v99;
        t t11;
        int v95;
        int v93;
        int v89;
        int[] arr_v22;
        List list1;
        int[] arr_v19;
        int v69;
        t t5;
        int v67;
        int[] arr_v18;
        int v65;
        int v62;
        int[] arr_v15;
        int v56;
        int v55;
        int v54;
        int[] arr_v14;
        int v53;
        int[] arr_v13;
        int[] arr_v11;
        int v47;
        LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo1;
        int v41;
        int v40;
        int v38;
        int[] arr_v5;
        int v17;
        t t0;
        int v15;
        int v13;
        int v12;
        int v7;
        P p0 = n0.getMeasureScope();
        int v1 = ((LazyStaggeredGridItemProviderImpl)n0.getItemProvider()).getItemCount();
        if(v1 > 0 && n0.getLaneCount() != 0) {
            int[] arr_v2 = Arrays.copyOf(arr_v, arr_v.length);
            A.checkNotNullExpressionValue(arr_v2, "copyOf(this, size)");
            int[] arr_v3 = Arrays.copyOf(arr_v1, arr_v1.length);
            A.checkNotNullExpressionValue(arr_v3, "copyOf(this, size)");
            int v2 = arr_v2.length - 1;
            if(v2 >= 0) {
                while(true) {
                    if(arr_v2[v2] >= v1 || !n0.getLaneInfo().assignedToLane(arr_v2[v2], v2)) {
                        arr_v2[v2] = n0.getLaneInfo().findPreviousItemIndex(arr_v2[v2], v2);
                    }
                    else {
                        if(arr_v2[v2] >= 0 && !n0.isFullSpan(n0.getItemProvider(), arr_v2[v2])) {
                            n0.getLaneInfo().setLane(arr_v2[v2], v2);
                        }
                        if(v2 - 1 < 0) {
                            break;
                        }
                        --v2;
                    }
                }
            }
            o.e(-v, arr_v3);
            int v3 = n0.getLaneCount();
            v[] arr_v4 = new v[v3];
            for(int v4 = 0; v4 < v3; ++v4) {
                arr_v4[v4] = new v(16);
            }
            o.e(-n0.getBeforeContentPadding(), arr_v3);
            boolean z1 = false;
        alab1:
            while(true) {
                int v5 = arr_v2.length;
                int v6 = 0;
                while(true) {
                    if(v6 >= v5) {
                        goto label_63;
                    }
                    if(arr_v3[v6] >= Math.max(-n0.getMainAxisSpacing(), 0) || arr_v2[v6] <= 0) {
                        ++v6;
                        continue;
                    }
                    v7 = o.a(arr_v2);
                    int v8 = arr_v2[v7];
                    for(int v9 = 0; v9 < arr_v3.length; ++v9) {
                        if(arr_v2[v9] != arr_v2[v7]) {
                            int v10 = arr_v3[v9];
                            int v11 = arr_v3[v7];
                            if(v10 < v11) {
                                arr_v3[v9] = v11;
                            }
                        }
                    }
                    v12 = n0.getLaneInfo().findPreviousItemIndex(v8, v7);
                    if(v12 < 0) {
                        v13 = v1;
                    }
                    else {
                        long v14 = n0.getSpanRange-lOCCd4c(n0.getItemProvider(), v12, v7);
                        v15 = (int)(v14 >> 0x20);
                        int v16 = ((int)(v14 & 0xFFFFFFFFL)) - v15;
                        n0.getLaneInfo().setLane(v12, (v16 == 1 ? v15 : -2));
                        t0 = n0.getMeasuredItemProvider().getAndMeasure-jy6DScQ(v12, v14);
                        v17 = o.b(arr_v3, v14);
                        arr_v5 = v16 == 1 ? null : n0.getLaneInfo().getGaps(v12);
                    label_55:
                        if(v15 >= ((int)(v14 & 0xFFFFFFFFL))) {
                            break;
                        }
                        break alab1;
                    }
                    goto label_65;
                }
            }
            arr_v2[v15] = v12;
            int v18 = t0.getMainAxisSizeWithSpacings() + v17 + (arr_v5 == null ? 0 : arr_v5[v15]);
            arr_v3[v15] = v18;
            if(n0.getMainAxisAvailableSize() + v18 <= 0) {
                z1 = true;
            }
            ++v15;
            goto label_55;
        label_63:
            v13 = v1;
            v7 = -1;
        label_65:
            int v19 = -n0.getBeforeContentPadding();
            int v20 = arr_v3[0];
            if(v20 < v19) {
                v += v20;
                o.e(v19 - v20, arr_v3);
            }
            o.e(n0.getBeforeContentPadding(), arr_v3);
            if(v7 == -1) {
                v7 = b0.indexOf(arr_v2, 0);
            }
            if(v7 != -1 && o.d(arr_v2, n0, arr_v3, v7) && z) {
                n0.getLaneInfo().reset();
                int[] arr_v6 = new int[arr_v2.length];
                for(int v21 = 0; v21 < arr_v2.length; ++v21) {
                    arr_v6[v21] = -1;
                }
                int[] arr_v7 = new int[arr_v3.length];
                for(int v22 = 0; v22 < arr_v3.length; ++v22) {
                    arr_v7[v22] = arr_v3[v7];
                }
                return o.c(n0, v, arr_v6, arr_v7, false);
            }
            int[] arr_v8 = Arrays.copyOf(arr_v2, arr_v2.length);
            A.checkNotNullExpressionValue(arr_v8, "copyOf(this, size)");
            int[] arr_v9 = new int[arr_v3.length];
            for(int v23 = 0; v23 < arr_v3.length; ++v23) {
                arr_v9[v23] = -arr_v3[v23];
            }
            int v24 = n0.getMainAxisSpacing() + v19;
            int v25 = B.coerceAtLeast(n0.getAfterContentPadding() + n0.getMainAxisAvailableSize(), 0);
            int v26 = o.indexOfMinValue$default(arr_v8, 0, 1, null);
            int v27 = 0;
            boolean z2 = z1;
            while(v26 != -1 && v27 < n0.getLaneCount()) {
                int v28 = arr_v8[v26];
                int v29 = o.indexOfMinValue(arr_v8, v28);
                ++v27;
                int v30 = v27;
                if(v28 >= 0) {
                    long v31 = n0.getSpanRange-lOCCd4c(n0.getItemProvider(), v28, v26);
                    t t1 = n0.getMeasuredItemProvider().getAndMeasure-jy6DScQ(v28, v31);
                    int v32 = ((int)(v31 & 0xFFFFFFFFL)) - ((int)(v31 >> 0x20));
                    n0.getLaneInfo().setLane(v28, (v32 == 1 ? ((int)(v31 >> 0x20)) : -2));
                    int v33 = o.b(arr_v9, v31);
                    for(int v34 = (int)(v31 >> 0x20); v34 < ((int)(v31 & 0xFFFFFFFFL)); ++v34) {
                        arr_v9[v34] = t1.getMainAxisSizeWithSpacings() + v33;
                        arr_v8[v34] = v28;
                        arr_v4[v34].addLast(t1);
                    }
                    if(v33 < v24 && arr_v9[((int)(v31 >> 0x20))] <= v24) {
                        t1.setVisible(false);
                        z2 = true;
                    }
                    v27 = v32 == 1 ? v30 : n0.getLaneCount();
                }
                v26 = v29;
            }
            int v35 = v25;
        alab2:
            while(true) {
                int v36 = 0;
                while(v36 < arr_v3.length) {
                    int v37 = arr_v9[v36];
                    v38 = v35;
                    if(v37 < v38 || v37 <= 0) {
                        goto label_143;
                    }
                    ++v36;
                    v35 = v38;
                }
                v38 = v35;
                for(int v39 = 0; v39 < v3; ++v39) {
                    if(!arr_v4[v39].isEmpty()) {
                        v40 = v13;
                        v41 = 0;
                        break alab2;
                    }
                }
            label_143:
                int v42 = o.indexOfMinValue$default(arr_v9, 0, 1, null);
                int v43 = b0.maxOrThrow(arr_v8) + 1;
                v40 = v13;
                if(v43 < v40) {
                    long v44 = n0.getSpanRange-lOCCd4c(n0.getItemProvider(), v43, v42);
                    LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo0 = n0.getLaneInfo();
                    int v45 = (int)(v44 >> 0x20);
                    int v46 = ((int)(v44 & 0xFFFFFFFFL)) - v45;
                    if(v46 == 1) {
                        lazyStaggeredGridLaneInfo1 = lazyStaggeredGridLaneInfo0;
                        v47 = v45;
                    }
                    else {
                        lazyStaggeredGridLaneInfo1 = lazyStaggeredGridLaneInfo0;
                        v47 = -2;
                    }
                    lazyStaggeredGridLaneInfo1.setLane(v43, v47);
                    t t2 = n0.getMeasuredItemProvider().getAndMeasure-jy6DScQ(v43, v44);
                    int v48 = o.b(arr_v9, v44);
                    if(v46 == 1) {
                        arr_v11 = null;
                    }
                    else {
                        int[] arr_v10 = n0.getLaneInfo().getGaps(v43);
                        arr_v11 = arr_v10 == null ? new int[n0.getLaneCount()] : arr_v10;
                    }
                    for(int v49 = v45; v49 < ((int)(v44 & 0xFFFFFFFFL)); ++v49) {
                        if(arr_v11 != null) {
                            arr_v11[v49] = v48 - arr_v9[v49];
                        }
                        arr_v8[v49] = v43;
                        arr_v9[v49] = t2.getMainAxisSizeWithSpacings() + v48;
                        arr_v4[v49].addLast(t2);
                    }
                    n0.getLaneInfo().setGaps(v43, arr_v11);
                    if(v48 < v24 && arr_v9[v45] <= v24) {
                        t2.setVisible(false);
                    }
                    v35 = v38;
                    v13 = v40;
                    continue;
                }
                else {
                    v41 = 0;
                }
                break;
            }
            while(v41 < v3) {
                v v50 = arr_v4[v41];
                while(v50.size() > 1 && !((t)v50.first()).isVisible()) {
                    t t3 = (t)v50.removeFirst();
                    int[] arr_v12 = t3.getSpan() == 1 ? null : n0.getLaneInfo().getGaps(t3.getIndex());
                    arr_v3[v41] -= t3.getMainAxisSizeWithSpacings() + (arr_v12 == null ? 0 : arr_v12[v41]);
                }
                t t4 = (t)v50.firstOrNull();
                arr_v2[v41] = t4 == null ? -1 : t4.getIndex();
                ++v41;
            }
            for(int v51 = 0; v51 < arr_v8.length; ++v51) {
                if(arr_v8[v51] == v40 - 1) {
                    o.e(-n0.getMainAxisSpacing(), arr_v9);
                    break;
                }
            }
            int v52 = 0;
            while(v52 < arr_v3.length) {
                if(arr_v9[v52] < n0.getMainAxisAvailableSize()) {
                    ++v52;
                    continue;
                }
                arr_v13 = arr_v8;
                v53 = arr_v3.length;
                arr_v14 = arr_v9;
                v54 = v38;
                v55 = v40;
                v56 = v;
                arr_v15 = arr_v3;
                goto label_292;
            }
            int v57 = n0.getMainAxisAvailableSize() - arr_v9[o.a(arr_v9)];
            arr_v15 = arr_v3;
            o.e(-v57, arr_v15);
            o.e(v57, arr_v9);
            boolean z3 = false;
        alab3:
            while(true) {
                int v58 = 0;
                while(true) {
                    if(v58 >= arr_v15.length) {
                        goto label_274;
                    }
                    if(arr_v15[v58] >= n0.getBeforeContentPadding()) {
                        ++v58;
                        continue;
                    }
                    int v59 = o.indexOfMinValue$default(arr_v15, 0, 1, null);
                    int v60 = o.a(arr_v2);
                    if(v59 != v60) {
                        if(arr_v15[v59] == arr_v15[v60]) {
                            v59 = v60;
                        }
                        else {
                            z3 = true;
                        }
                    }
                    int v61 = arr_v2[v59];
                    if(v61 == -1) {
                        v61 = v40;
                    }
                    v62 = n0.getLaneInfo().findPreviousItemIndex(v61, v59);
                    if(v62 < 0) {
                        if((z3 || o.d(arr_v2, n0, arr_v15, v59)) && z) {
                            n0.getLaneInfo().reset();
                            int[] arr_v16 = new int[arr_v2.length];
                            for(int v63 = 0; v63 < arr_v2.length; ++v63) {
                                arr_v16[v63] = -1;
                            }
                            int[] arr_v17 = new int[arr_v15.length];
                            for(int v64 = 0; v64 < arr_v15.length; ++v64) {
                                arr_v17[v64] = arr_v15[v59];
                            }
                            return o.c(n0, v, arr_v16, arr_v17, false);
                        }
                        v65 = v;
                        arr_v13 = arr_v8;
                        v53 = arr_v3.length;
                        arr_v18 = arr_v9;
                        v54 = v38;
                        v55 = v40;
                    }
                    else {
                        long v66 = n0.getSpanRange-lOCCd4c(n0.getItemProvider(), v62, v59);
                        v67 = (int)(v66 >> 0x20);
                        int v68 = ((int)(v66 & 0xFFFFFFFFL)) - v67;
                        n0.getLaneInfo().setLane(v62, (v68 == 1 ? v67 : -2));
                        t5 = n0.getMeasuredItemProvider().getAndMeasure-jy6DScQ(v62, v66);
                        v69 = o.b(arr_v15, v66);
                        arr_v19 = v68 == 1 ? null : n0.getLaneInfo().getGaps(v62);
                    label_266:
                        if(v67 >= ((int)(v66 & 0xFFFFFFFFL))) {
                            break;
                        }
                        break alab3;
                    }
                    goto label_280;
                }
            }
            if(arr_v15[v67] != v69) {
                z3 = true;
            }
            arr_v4[v67].addFirst(t5);
            arr_v2[v67] = v62;
            arr_v15[v67] = t5.getMainAxisSizeWithSpacings() + v69 + (arr_v19 == null ? 0 : arr_v19[v67]);
            ++v67;
            goto label_266;
        label_274:
            arr_v13 = arr_v8;
            v53 = arr_v3.length;
            v54 = v38;
            v55 = v40;
            v65 = v;
            arr_v18 = arr_v9;
        label_280:
            if(z3 && z) {
                n0.getLaneInfo().reset();
                return o.c(n0, v65, arr_v2, arr_v15, false);
            }
            v56 = v57 + v65;
            int v70 = arr_v15[o.indexOfMinValue$default(arr_v15, 0, 1, null)];
            if(v70 < 0) {
                v56 += v70;
                arr_v14 = arr_v18;
                o.e(v70, arr_v14);
                o.e(-v70, arr_v15);
            }
            else {
                arr_v14 = arr_v18;
            }
        label_292:
            float f = d.getSign(Math.round(n0.getState().getScrollToBeConsumed$foundation_release())) != d.getSign(v56) || Math.abs(Math.round(n0.getState().getScrollToBeConsumed$foundation_release())) < Math.abs(v56) ? n0.getState().getScrollToBeConsumed$foundation_release() : ((float)v56);
            int[] arr_v20 = Arrays.copyOf(arr_v15, arr_v15.length);
            A.checkNotNullExpressionValue(arr_v20, "copyOf(this, size)");
            for(int v71 = 0; v71 < arr_v20.length; ++v71) {
                arr_v20[v71] = -arr_v20[v71];
            }
            if(n0.getBeforeContentPadding() > n0.getMainAxisSpacing()) {
                for(int v72 = 0; v72 < v3; ++v72) {
                    v v73 = arr_v4[v72];
                    int v74 = v73.size();
                    int v75 = 0;
                    while(v75 < v74) {
                        t t6 = (t)v73.get(v75);
                        int[] arr_v21 = n0.getLaneInfo().getGaps(t6.getIndex());
                        int v76 = t6.getMainAxisSizeWithSpacings() + (arr_v21 == null ? 0 : arr_v21[v72]);
                        if(v75 == h0.getLastIndex(v73)) {
                            break;
                        }
                        int v77 = arr_v15[v72];
                        if(v77 == 0 || v77 < v76) {
                            break;
                        }
                        arr_v15[v72] = v77 - v76;
                        ++v75;
                        arr_v2[v72] = ((t)v73.get(v75)).getIndex();
                    }
                }
            }
            int v78 = n0.getAfterContentPadding() + n0.getBeforeContentPadding();
            int v79 = n0.isVertical() ? c.getMaxWidth-impl(n0.getConstraints-msEJaDk()) : g0.d.constrainWidth-K40F9xA(n0.getConstraints-msEJaDk(), b0.maxOrThrow(arr_v14) + v78);
            int v80 = n0.isVertical() ? g0.d.constrainHeight-K40F9xA(n0.getConstraints-msEJaDk(), b0.maxOrThrow(arr_v14) + v78) : c.getMaxHeight-impl(n0.getConstraints-msEJaDk());
            int v81 = n0.getAfterContentPadding() + (Math.min((n0.isVertical() ? v80 : v79), n0.getMainAxisAvailableSize()) - n0.getBeforeContentPadding());
            int v82 = arr_v20[0];
            List list0 = n0.getPinnedItems();
            int v83 = list0.size();
            if(v83 - 1 >= 0) {
                list1 = null;
                int v84 = v83 - 1;
                int v85 = v82;
                while(true) {
                    boolean z4 = true;
                    int v86 = ((Number)list0.get(v84)).intValue();
                    int v87 = n0.getLaneInfo().getLane(v86);
                    arr_v22 = arr_v2;
                    if(v87 == -2 || v87 == -1) {
                        int v88 = 0;
                        while(true) {
                            if(v88 >= v3) {
                                goto label_347;
                            }
                            t t8 = (t)arr_v4[v88].firstOrNull();
                            if((t8 == null ? -1 : t8.getIndex()) <= v86) {
                                break;
                            }
                            ++v88;
                        }
                    }
                    else {
                        t t7 = (t)arr_v4[v87].firstOrNull();
                        if((t7 == null ? -1 : t7.getIndex()) > v86) {
                            goto label_347;
                        }
                    }
                    z4 = false;
                label_347:
                    if(z4) {
                        v89 = v80;
                        long v90 = n0.getSpanRange-lOCCd4c(n0.getItemProvider(), v86, 0);
                        if(list1 == null) {
                            list1 = new ArrayList();
                        }
                        t t9 = n0.getMeasuredItemProvider().getAndMeasure-jy6DScQ(v86, v90);
                        v85 -= t9.getMainAxisSizeWithSpacings();
                        t9.position(v85, 0, v81);
                        list1.add(t9);
                    }
                    else {
                        v89 = v80;
                    }
                    if(v84 - 1 < 0) {
                        break;
                    }
                    --v84;
                    arr_v2 = arr_v22;
                    v80 = v89;
                }
            }
            else {
                arr_v22 = arr_v2;
                v89 = v80;
                list1 = null;
            }
            if(list1 == null) {
                list1 = h0.emptyList();
            }
            int v92 = 0;
            for(int v91 = 0; v91 < v3; ++v91) {
                v92 += arr_v4[v91].size();
            }
            ArrayList arrayList0 = new ArrayList(v92);
            do {
                do {
                    v93 = 0;
                label_376:
                    if(v93 >= v3) {
                        goto label_402;
                    }
                    if(arr_v4[v93].isEmpty()) {
                        ++v93;
                        goto label_376;
                    }
                    v95 = -1;
                    int v96 = 0x7FFFFFFF;
                    for(int v94 = 0; v94 < v3; ++v94) {
                        t t10 = (t)arr_v4[v94].firstOrNull();
                        int v97 = t10 == null ? 0x7FFFFFFF : t10.getIndex();
                        if(v96 > v97) {
                            v96 = v97;
                            v95 = v94;
                        }
                    }
                    t11 = (t)arr_v4[v95].removeFirst();
                }
                while(t11.getLane() != v95);
                long v98 = ((long)(t11.getSpan() + t11.getLane())) & 0xFFFFFFFFL | ((long)t11.getLane()) << 0x20;
                v99 = o.b(arr_v20, v98);
                t11.position(v99, n0.getResolvedSlots().getPositions()[v95], v81);
                arrayList0.add(t11);
                v100 = (int)(v98 >> 0x20);
            label_396:
            }
            while(v100 >= ((int)(v98 & 0xFFFFFFFFL)));
            arr_v20[v100] = t11.getMainAxisSizeWithSpacings() + v99;
            ++v100;
            goto label_396;
        label_402:
            int v101 = arr_v20[0];
            List list2 = n0.getPinnedItems();
            int v102 = list2.size();
            int v103 = 0;
            List list3 = null;
            while(v103 < v102) {
                int v104 = ((Number)list2.get(v103)).intValue();
                if(v104 < v55) {
                    int v105 = n0.getLaneInfo().getLane(v104);
                    if(v105 == -2 || v105 == -1) {
                        arr_v23 = arr_v13;
                        int v107 = arr_v23.length;
                        list4 = list2;
                        int v108 = 0;
                        while(v108 < v107) {
                            v106 = v102;
                            if(arr_v23[v108] >= v104) {
                                goto label_434;
                            }
                            ++v108;
                            v102 = v106;
                        }
                        v106 = v102;
                        z5 = true;
                    }
                    else if(arr_v13[v105] < v104) {
                        arr_v23 = arr_v13;
                        list4 = list2;
                        v106 = v102;
                        z5 = true;
                    }
                }
                else {
                    arr_v23 = arr_v13;
                    list4 = list2;
                    v106 = v102;
                label_434:
                    z5 = false;
                }
                if(z5) {
                    long v109 = n0.getSpanRange-lOCCd4c(n0.getItemProvider(), v104, 0);
                    if(list3 == null) {
                        list3 = new ArrayList();
                    }
                    t t12 = n0.getMeasuredItemProvider().getAndMeasure-jy6DScQ(v104, v109);
                    t12.position(v101, 0, v81);
                    list3.add(t12);
                    v101 = t12.getMainAxisSizeWithSpacings() + v101;
                }
                ++v103;
                list2 = list4;
                arr_v13 = arr_v23;
                v102 = v106;
            }
            if(list3 == null) {
                list3 = h0.emptyList();
            }
            ArrayList arrayList1 = new ArrayList();
            arrayList1.addAll(list1);
            arrayList1.addAll(arrayList0);
            arrayList1.addAll(list3);
            n0.getState().getItemAnimator$foundation_release().onMeasured(((int)f), v79, v89, arrayList1, n0.getMeasuredItemProvider().getKeyIndexMap(), n0.getMeasuredItemProvider(), n0.isVertical(), false, n0.getLaneCount(), false, b0.minOrThrow(arr_v15), b0.maxOrThrow(arr_v14) + v78, n0.getCoroutineScope(), n0.getGraphicsContext());
            long v110 = n0.getState().getItemAnimator$foundation_release().getMinSizeToFitDisappearingItems-YbymL2g();
            if(g0.A.equals-impl0(v110, g0.A.Companion.getZero-YbymL2g())) {
                v116 = v79;
                v112 = v89;
            }
            else {
                int v111 = g0.d.constrainWidth-K40F9xA(n0.getConstraints-msEJaDk(), Math.max(v79, g0.A.getWidth-impl(v110)));
                v112 = g0.d.constrainHeight-K40F9xA(n0.getConstraints-msEJaDk(), Math.max(v89, g0.A.getHeight-impl(v110)));
                int v113 = n0.isVertical() ? v112 : v111;
                if(v113 != (n0.isVertical() ? v89 : v79)) {
                    int v114 = arrayList1.size();
                    for(int v115 = 0; v115 < v114; ++v115) {
                        ((t)arrayList1.get(v115)).updateMainAxisLayoutSize(v113);
                    }
                }
                v116 = v111;
            }
            for(int v117 = 0; true; ++v117) {
                boolean z6 = false;
                if(v117 >= v53) {
                    break;
                }
                if(arr_v14[v117] > n0.getMainAxisAvailableSize()) {
                    z6 = true;
                    break;
                }
            }
            if(!z6) {
                for(int v118 = 0; v118 < arr_v13.length; ++v118) {
                    if(arr_v13[v118] >= v55 - 1) {
                        return new r(arr_v22, arr_v15, f, q0.layout$default(p0, v116, v112, null, new LazyStaggeredGridMeasureKt.measure.1.33(arrayList1, n0), 4, null), false, n0.isVertical(), z2, n0.getResolvedSlots(), ((LazyStaggeredGridItemProviderImpl)n0.getItemProvider()).getSpanProvider(), p0, v55, arrayList0, g0.B.IntSize(v116, v112), v19, v54, n0.getBeforeContentPadding(), n0.getAfterContentPadding(), n0.getMainAxisSpacing(), n0.getCoroutineScope(), null);
                    }
                }
                return new r(arr_v22, arr_v15, f, q0.layout$default(p0, v116, v112, null, new LazyStaggeredGridMeasureKt.measure.1.33(arrayList1, n0), 4, null), true, n0.isVertical(), z2, n0.getResolvedSlots(), ((LazyStaggeredGridItemProviderImpl)n0.getItemProvider()).getSpanProvider(), p0, v55, arrayList0, g0.B.IntSize(v116, v112), v19, v54, n0.getBeforeContentPadding(), n0.getAfterContentPadding(), n0.getMainAxisSpacing(), n0.getCoroutineScope(), null);
            }
            return new r(arr_v22, arr_v15, f, q0.layout$default(p0, v116, v112, null, new LazyStaggeredGridMeasureKt.measure.1.33(arrayList1, n0), 4, null), true, n0.isVertical(), z2, n0.getResolvedSlots(), ((LazyStaggeredGridItemProviderImpl)n0.getItemProvider()).getSpanProvider(), p0, v55, arrayList0, g0.B.IntSize(v116, v112), v19, v54, n0.getBeforeContentPadding(), n0.getAfterContentPadding(), n0.getMainAxisSpacing(), n0.getCoroutineScope(), null);
        }
        int v119 = c.getMinWidth-impl(n0.getConstraints-msEJaDk());
        int v120 = c.getMinHeight-impl(n0.getConstraints-msEJaDk());
        n0.getState().getItemAnimator$foundation_release().onMeasured(0, v119, v120, new ArrayList(), n0.getMeasuredItemProvider().getKeyIndexMap(), n0.getMeasuredItemProvider(), n0.isVertical(), false, n0.getLaneCount(), false, 0, 0, n0.getCoroutineScope(), n0.getGraphicsContext());
        long v121 = n0.getState().getItemAnimator$foundation_release().getMinSizeToFitDisappearingItems-YbymL2g();
        if(!g0.A.equals-impl0(v121, g0.A.Companion.getZero-YbymL2g())) {
            v119 = g0.d.constrainWidth-K40F9xA(n0.getConstraints-msEJaDk(), g0.A.getWidth-impl(v121));
            v120 = g0.d.constrainHeight-K40F9xA(n0.getConstraints-msEJaDk(), g0.A.getHeight-impl(v121));
        }
        return new r(arr_v, arr_v1, 0.0f, q0.layout$default(p0, v119, v120, null, LazyStaggeredGridMeasureKt.measure.1.1.INSTANCE, 4, null), false, n0.isVertical(), false, n0.getResolvedSlots(), ((LazyStaggeredGridItemProviderImpl)n0.getItemProvider()).getSpanProvider(), p0, v1, h0.emptyList(), g0.B.IntSize(c.getMinWidth-impl(n0.getConstraints-msEJaDk()), c.getMinHeight-impl(n0.getConstraints-msEJaDk())), -n0.getBeforeContentPadding(), n0.getAfterContentPadding() + n0.getMainAxisAvailableSize(), n0.getBeforeContentPadding(), n0.getAfterContentPadding(), n0.getMainAxisSpacing(), n0.getCoroutineScope(), null);
    }

    public static final boolean d(int[] arr_v, n n0, int[] arr_v1, int v) {
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(n0.getLaneInfo().findPreviousItemIndex(arr_v[v1], v1) == -1 && arr_v1[v1] != arr_v1[v]) {
                return true;
            }
        }
        for(int v2 = 0; v2 < arr_v.length; ++v2) {
            if(n0.getLaneInfo().findPreviousItemIndex(arr_v[v2], v2) != -1 && arr_v1[v2] >= arr_v1[v]) {
                return true;
            }
        }
        int v3 = n0.getLaneInfo().getLane(0);
        return v3 != -1 && v3 != 0 && v3 != -2;
    }

    public static final void e(int v, int[] arr_v) {
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            arr_v[v1] += v;
        }
    }

    public static final int indexOfMinValue(int[] arr_v, int v) {
        int v1 = -1;
        int v2 = 0x7FFFFFFF;
        for(int v3 = 0; v3 < arr_v.length; ++v3) {
            int v4 = arr_v[v3];
            if(v + 1 <= v4 && v4 < v2) {
                v1 = v3;
                v2 = v4;
            }
        }
        return v1;
    }

    public static int indexOfMinValue$default(int[] arr_v, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 0x80000000;
        }
        return o.indexOfMinValue(arr_v, v);
    }

    public static final r measureStaggeredGrid-XtK8cYQ(P p0, LazyStaggeredGridState lazyStaggeredGridState0, List list0, g g0, y y0, long v, boolean z, boolean z1, long v1, int v2, int v3, int v4, int v5, V v6, u0 u00) {
        int v13;
        int v10;
        n n0 = new n(lazyStaggeredGridState0, list0, g0, y0, v, z, p0, v2, v1, v4, v5, z1, v3, v6, u00, null);
        int[] arr_v = lazyStaggeredGridState0.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(g0, lazyStaggeredGridState0.getScrollPosition$foundation_release().getIndices());
        int[] arr_v1 = lazyStaggeredGridState0.getScrollPosition$foundation_release().getScrollOffsets();
        if(arr_v.length != n0.getLaneCount()) {
            n0.getLaneInfo().reset();
            int v7 = n0.getLaneCount();
            int[] arr_v2 = new int[v7];
            for(int v8 = 0; v8 < v7; ++v8) {
                if(v8 < arr_v.length) {
                    int v9 = arr_v[v8];
                    if(v9 != -1) {
                        v10 = v9;
                    }
                }
                else {
                    v10 = v8 == 0 ? 0 : o.b(arr_v2, ((long)v8) & 0xFFFFFFFFL) + 1;
                }
                arr_v2[v8] = v10;
                n0.getLaneInfo().setLane(arr_v2[v8], v8);
            }
            arr_v = arr_v2;
        }
        if(arr_v1.length != n0.getLaneCount()) {
            int v11 = n0.getLaneCount();
            int[] arr_v3 = new int[v11];
            for(int v12 = 0; v12 < v11; ++v12) {
                if(v12 < arr_v1.length) {
                    v13 = arr_v1[v12];
                }
                else {
                    v13 = v12 == 0 ? 0 : arr_v3[v12 - 1];
                }
                arr_v3[v12] = v13;
            }
            arr_v1 = arr_v3;
        }
        return o.c(n0, Math.round(lazyStaggeredGridState0.getScrollToBeConsumed$foundation_release()), arr_v, arr_v1, true);
    }
}

