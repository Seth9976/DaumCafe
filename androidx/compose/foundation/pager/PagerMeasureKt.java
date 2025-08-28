package androidx.compose.foundation.pager;

import U7.l;
import U7.q;
import Z7.B;
import Z7.n;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.p;
import androidx.compose.foundation.layout.Arrangement.Absolute;
import androidx.compose.foundation.lazy.layout.P;
import androidx.compose.foundation.lazy.layout.Q;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.runtime.D0;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.v;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

public abstract class PagerMeasureKt {
    public static final float MaxPageOffset = 0.5f;
    public static final float MinPageOffset = -0.5f;

    public static final f a(P p0, int v, long v1, PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider0, long v2, Orientation orientation0, e e0, androidx.compose.ui.f f0, LayoutDirection layoutDirection0, boolean z, int v3) {
        Object object0 = pagerLazyLayoutItemProvider0.getKey(v);
        return new f(v, v3, ((Q)p0).measure-0kLqBqw(v, v1), v2, object0, orientation0, e0, f0, layoutDirection0, z, null);
    }

    public static final t measurePager-bmk8ZPk(P p0, int v, PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider0, int v1, int v2, int v3, int v4, int v5, int v6, long v7, Orientation orientation0, androidx.compose.ui.f f0, e e0, boolean z, long v8, int v9, int v10, List list0, p p1, D0 d00, V v11, q q0) {
        int v94;
        int v93;
        ArrayList arrayList4;
        int v89;
        List list5;
        List list4;
        ArrayList arrayList2;
        List list3;
        v v74;
        int v69;
        int v68;
        int[] arr_v2;
        ArrayList arrayList1;
        f f7;
        androidx.compose.foundation.pager.PagerMeasureKt.measurePager.extraPagesBefore.1 pagerMeasureKt$measurePager$extraPagesBefore$11;
        List list1;
        f f5;
        int v39;
        f f6;
        int v38;
        int v37;
        if(v2 < 0) {
            throw new IllegalArgumentException("negative beforeContentPadding");
        }
        if(v3 < 0) {
            throw new IllegalArgumentException("negative afterContentPadding");
        }
        int v12 = v9 + v4;
        int v13 = B.coerceAtLeast(v12, 0);
        if(v <= 0) {
            return new t(h0.emptyList(), v9, v4, v3, orientation0, -v2, v1 + v3, false, v10, null, null, 0.0f, 0, false, p1, ((o0)q0.invoke(c.getMinWidth-impl(v7), c.getMinHeight-impl(v7), androidx.compose.foundation.pager.PagerMeasureKt.measurePager.4.INSTANCE)), false, null, null, v11, 0x60000, null);
        }
        long v14 = d.Constraints$default(0, (orientation0 == Orientation.Vertical ? c.getMaxWidth-impl(v7) : v9), 0, (orientation0 == Orientation.Vertical ? v9 : c.getMaxHeight-impl(v7)), 5, null);
        int v15 = v5;
        int v16;
        for(v16 = v6; v15 > 0 && v16 > 0; v16 -= v13) {
            --v15;
        }
        int v17 = -v16;
        if(v15 >= v) {
            v15 = v - 1;
            v17 = 0;
        }
        v v18 = new v();
        int v19 = (v4 >= 0 ? 0 : v4) - v2;
        int v20 = 0;
        int v21 = v17 + v19;
        int v22;
        for(v22 = v15; v21 < 0 && v22 > 0; --v22) {
            f f1 = PagerMeasureKt.a(((Q)p0), v22 - 1, v14, pagerLazyLayoutItemProvider0, v8, orientation0, e0, f0, ((Q)p0).getLayoutDirection(), z, v9);
            v18.add(0, f1);
            v20 = Math.max(v20, f1.getCrossAxisSize());
            v21 += v13;
        }
        if(v21 < v19) {
            v21 = v19;
        }
        int v23 = v21 - v19;
        int v24 = v1 + v3;
        int v25 = B.coerceAtLeast(v24, 0);
        int v26 = -v23;
        int v27 = v22;
        int v28 = 0;
        boolean z1 = false;
        while(v28 < v18.size()) {
            if(v26 >= v25) {
                v18.remove(v28);
                z1 = true;
            }
            else {
                ++v27;
                v26 += v13;
                ++v28;
            }
        }
        int v29 = v22;
        int v30 = v23;
        int v31 = v20;
        boolean z2 = z1;
        int v32;
        for(v32 = v27; v32 < v && (v26 < v25 || v26 <= 0 || v18.isEmpty()); ++v32) {
            f f2 = PagerMeasureKt.a(((Q)p0), v32, v14, pagerLazyLayoutItemProvider0, v8, orientation0, e0, f0, ((Q)p0).getLayoutDirection(), z, v9);
            v26 += (v32 == v - 1 ? v9 : v13);
            if(v26 > v19 || v32 == v - 1) {
                v18.add(f2);
                v31 = Math.max(v31, f2.getCrossAxisSize());
            }
            else {
                v29 = v32 + 1;
                v30 -= v13;
                z2 = true;
            }
        }
        if(v26 < v1) {
            int v33 = v1 - v26;
            v26 += v33;
            int v34 = v29;
            int v35 = v31;
            int v36;
            for(v36 = v30 - v33; v36 < v2 && v34 > 0; v36 += v13) {
                --v34;
                f f3 = PagerMeasureKt.a(((Q)p0), v34, v14, pagerLazyLayoutItemProvider0, v8, orientation0, e0, f0, ((Q)p0).getLayoutDirection(), z, v9);
                v18.add(0, f3);
                v35 = Math.max(v35, f3.getCrossAxisSize());
            }
            if(v36 < 0) {
                v26 += v36;
                v37 = v35;
                v38 = v34;
                v36 = 0;
            }
            else {
                v37 = v35;
                v38 = v34;
            }
        }
        else {
            v38 = v29;
            v37 = v31;
            v36 = v30;
        }
        if(v36 < 0) {
            throw new IllegalArgumentException("invalid currentFirstPageScrollOffset");
        }
        f f4 = (f)v18.first();
        if(v2 > 0 || v4 < 0) {
            int v40 = v18.size();
            int v41 = 0;
            int v42 = v36;
            while(true) {
                if(v41 >= v40 || v42 == 0 || v13 > v42) {
                    f6 = f4;
                    break;
                }
                if(v41 == h0.getLastIndex(v18)) {
                    f6 = f4;
                    break;
                }
                v42 -= v13;
                ++v41;
                f4 = (f)v18.get(v41);
            }
            f5 = f6;
            v39 = v42;
        }
        else {
            v39 = v36;
            f5 = f4;
        }
        v v43 = v18;
        androidx.compose.foundation.pager.PagerMeasureKt.measurePager.extraPagesBefore.1 pagerMeasureKt$measurePager$extraPagesBefore$10 = new l(p0, v14, pagerLazyLayoutItemProvider0, v8, orientation0, e0, f0, z, v9) {
            final long $childConstraints;
            final e $horizontalAlignment;
            final Orientation $orientation;
            final int $pageAvailableSize;
            final PagerLazyLayoutItemProvider $pagerItemProvider;
            final boolean $reverseLayout;
            final P $this_measurePager;
            final androidx.compose.ui.f $verticalAlignment;
            final long $visualPageOffset;

            {
                this.$this_measurePager = p0;
                this.$childConstraints = v;
                this.$pagerItemProvider = pagerLazyLayoutItemProvider0;
                this.$visualPageOffset = v1;
                this.$orientation = orientation0;
                this.$horizontalAlignment = e0;
                this.$verticalAlignment = f0;
                this.$reverseLayout = z;
                this.$pageAvailableSize = v2;
                super(1);
            }

            public final f invoke(int v) {
                LayoutDirection layoutDirection0 = ((Q)this.$this_measurePager).getLayoutDirection();
                return PagerMeasureKt.a(this.$this_measurePager, v, this.$childConstraints, this.$pagerItemProvider, this.$visualPageOffset, this.$orientation, this.$horizontalAlignment, this.$verticalAlignment, layoutDirection0, this.$reverseLayout, this.$pageAvailableSize);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        int v44 = Math.max(0, v38 - v10);
        int v45 = v38 - 1;
        Object object0 = null;
        if(v44 <= v45) {
            list1 = null;
            while(true) {
                if(list1 == null) {
                    list1 = new ArrayList();
                }
                pagerMeasureKt$measurePager$extraPagesBefore$11 = pagerMeasureKt$measurePager$extraPagesBefore$10;
                list1.add(pagerMeasureKt$measurePager$extraPagesBefore$11.invoke(v45));
                if(v45 == v44) {
                    break;
                }
                --v45;
                pagerMeasureKt$measurePager$extraPagesBefore$10 = pagerMeasureKt$measurePager$extraPagesBefore$11;
            }
        }
        else {
            pagerMeasureKt$measurePager$extraPagesBefore$11 = pagerMeasureKt$measurePager$extraPagesBefore$10;
            list1 = null;
        }
        int v46 = list0.size();
        for(int v47 = 0; v47 < v46; ++v47) {
            int v48 = ((Number)list0.get(v47)).intValue();
            if(v48 < v44) {
                if(list1 == null) {
                    list1 = new ArrayList();
                }
                list1.add(pagerMeasureKt$measurePager$extraPagesBefore$11.invoke(v48));
            }
        }
        if(list1 == null) {
            list1 = h0.emptyList();
        }
        int v49 = list1.size();
        int v51 = v37;
        for(int v50 = 0; v50 < v49; ++v50) {
            v51 = Math.max(v51, ((f)list1.get(v50)).getCrossAxisSize());
        }
        int v52 = ((f)v43.last()).getIndex();
        androidx.compose.foundation.pager.PagerMeasureKt.measurePager.extraPagesAfter.1 pagerMeasureKt$measurePager$extraPagesAfter$10 = new l(p0, v14, pagerLazyLayoutItemProvider0, v8, orientation0, e0, f0, z, v9) {
            final long $childConstraints;
            final e $horizontalAlignment;
            final Orientation $orientation;
            final int $pageAvailableSize;
            final PagerLazyLayoutItemProvider $pagerItemProvider;
            final boolean $reverseLayout;
            final P $this_measurePager;
            final androidx.compose.ui.f $verticalAlignment;
            final long $visualPageOffset;

            {
                this.$this_measurePager = p0;
                this.$childConstraints = v;
                this.$pagerItemProvider = pagerLazyLayoutItemProvider0;
                this.$visualPageOffset = v1;
                this.$orientation = orientation0;
                this.$horizontalAlignment = e0;
                this.$verticalAlignment = f0;
                this.$reverseLayout = z;
                this.$pageAvailableSize = v2;
                super(1);
            }

            public final f invoke(int v) {
                LayoutDirection layoutDirection0 = ((Q)this.$this_measurePager).getLayoutDirection();
                return PagerMeasureKt.a(this.$this_measurePager, v, this.$childConstraints, this.$pagerItemProvider, this.$visualPageOffset, this.$orientation, this.$horizontalAlignment, this.$verticalAlignment, layoutDirection0, this.$reverseLayout, this.$pageAvailableSize);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        int v53 = Math.min(v52 + v10, v - 1);
        int v54 = v52 + 1;
        List list2 = null;
        if(v54 <= v53) {
            while(true) {
                if(list2 == null) {
                    list2 = new ArrayList();
                }
                list2.add(pagerMeasureKt$measurePager$extraPagesAfter$10.invoke(v54));
                if(v54 == v53) {
                    break;
                }
                ++v54;
            }
        }
        int v55 = list0.size();
        for(int v56 = 0; v56 < v55; ++v56) {
            int v57 = ((Number)list0.get(v56)).intValue();
            if(v53 + 1 <= v57 && v57 < v) {
                if(list2 == null) {
                    list2 = new ArrayList();
                }
                list2.add(pagerMeasureKt$measurePager$extraPagesAfter$10.invoke(v57));
            }
        }
        if(list2 == null) {
            list2 = h0.emptyList();
        }
        int v58 = list2.size();
        int v59 = v51;
        for(int v60 = 0; v60 < v58; ++v60) {
            v59 = Math.max(v59, ((f)list2.get(v60)).getCrossAxisSize());
        }
        boolean z3 = A.areEqual(f5, v43.first()) && list1.isEmpty() && list2.isEmpty();
        Orientation orientation1 = Orientation.Vertical;
        int v61 = d.constrainWidth-K40F9xA(v7, (orientation0 == orientation1 ? v59 : v26));
        if(orientation0 == orientation1) {
            v59 = v26;
        }
        int v62 = d.constrainHeight-K40F9xA(v7, v59);
        int v63 = orientation0 == orientation1 ? v62 : v61;
        boolean z4 = v26 < Math.min(v63, v1);
        int v64 = -v36;
        if(z4 && v64 != 0) {
            throw new IllegalStateException(("non-zero pagesScrollOffset=" + v64).toString());
        }
        ArrayList arrayList0 = new ArrayList(list2.size() + (list1.size() + v43.size()));
        if(z4) {
            if(!list1.isEmpty() || !list2.isEmpty()) {
                throw new IllegalArgumentException("No extra pages");
            }
            int v65 = v43.size();
            int[] arr_v = new int[v65];
            for(int v66 = 0; v66 < v65; ++v66) {
                arr_v[v66] = v9;
            }
            int[] arr_v1 = new int[v65];
            for(int v67 = 0; v67 < v65; ++v67) {
                arr_v1[v67] = 0;
            }
            f7 = f5;
            float f8 = ((Q)p0).toDp-u2uoSUM(v4);
            androidx.compose.foundation.layout.t t0 = Arrangement.Absolute.INSTANCE.spacedBy-0680j_4(f8);
            if(orientation0 == Orientation.Vertical) {
                t0.arrange(p0, v63, arr_v, arr_v1);
                arrayList1 = arrayList0;
                arr_v2 = arr_v1;
                v68 = v65;
                v69 = v26;
            }
            else {
                arr_v2 = arr_v1;
                arrayList1 = arrayList0;
                v68 = v65;
                v69 = v26;
                t0.arrange(p0, v63, arr_v, LayoutDirection.Ltr, arr_v2);
            }
            n n0 = b0.getIndices(arr_v2);
            if(z) {
                n0 = B.reversed(n0);
            }
            int v70 = n0.getFirst();
            int v71 = n0.getLast();
            int v72 = n0.getStep();
            if((v72 <= 0 || v70 > v71) && (v72 >= 0 || v71 > v70)) {
                v74 = v43;
            }
            else {
                while(true) {
                    int v73 = arr_v2[v70];
                    v74 = v43;
                    f f9 = (f)v74.get((z ? v68 - v70 - 1 : v70));
                    if(z) {
                        v73 = v63 - v73 - f9.getSize();
                    }
                    f9.position(v73, v61, v62);
                    arrayList1.add(f9);
                    if(v70 == v71) {
                        break;
                    }
                    v70 += v72;
                    v43 = v74;
                }
            }
            list3 = list1;
        }
        else {
            arrayList1 = arrayList0;
            f7 = f5;
            v69 = v26;
            v74 = v43;
            int v75 = list1.size();
            int v76 = v64;
            for(int v77 = 0; v77 < v75; ++v77) {
                f f10 = (f)list1.get(v77);
                v76 -= v12;
                f10.position(v76, v61, v62);
                arrayList1.add(f10);
            }
            list3 = list1;
            int v78 = v74.size();
            for(int v79 = 0; v79 < v78; ++v79) {
                f f11 = (f)v74.get(v79);
                f11.position(v64, v61, v62);
                arrayList1.add(f11);
                v64 += v12;
            }
            int v80 = list2.size();
            for(int v81 = 0; v81 < v80; ++v81) {
                f f12 = (f)list2.get(v81);
                f12.position(v64, v61, v62);
                arrayList1.add(f12);
                v64 += v12;
            }
        }
        if(z3) {
            arrayList2 = arrayList1;
        }
        else {
            ArrayList arrayList3 = new ArrayList(arrayList1.size());
            int v82 = arrayList1.size();
            for(int v83 = 0; v83 < v82; ++v83) {
                Object object1 = arrayList1.get(v83);
                if(((f)object1).getIndex() >= ((f)v74.first()).getIndex() && ((f)object1).getIndex() <= ((f)v74.last()).getIndex()) {
                    arrayList3.add(object1);
                }
            }
            arrayList2 = arrayList3;
        }
        if(list3.isEmpty()) {
            list4 = h0.emptyList();
        }
        else {
            list4 = new ArrayList(arrayList1.size());
            int v84 = arrayList1.size();
            for(int v85 = 0; v85 < v84; ++v85) {
                Object object2 = arrayList1.get(v85);
                if(((f)object2).getIndex() < ((f)v74.first()).getIndex()) {
                    list4.add(object2);
                }
            }
        }
        if(list2.isEmpty()) {
            list5 = h0.emptyList();
        }
        else {
            list5 = new ArrayList(arrayList1.size());
            int v86 = arrayList1.size();
            for(int v87 = 0; v87 < v86; ++v87) {
                Object object3 = arrayList1.get(v87);
                if(((f)object3).getIndex() > ((f)v74.last()).getIndex()) {
                    list5.add(object3);
                }
            }
        }
        int v88 = orientation0 == Orientation.Vertical ? v62 : v61;
        if(arrayList2.isEmpty()) {
            v89 = v69;
            arrayList4 = arrayList2;
        }
        else {
            object0 = arrayList2.get(0);
            float f13 = Math.abs(androidx.compose.foundation.gestures.snapping.q.calculateDistanceToDesiredSnapPosition(v88, v2, v3, v13, ((f)object0).getOffset(), ((f)object0).getIndex(), p1, v));
            int v90 = h0.getLastIndex(arrayList2);
            if(1 <= v90) {
                float f14 = -f13;
                int v91 = 1;
                while(true) {
                    Object object4 = arrayList2.get(v91);
                    arrayList4 = arrayList2;
                    v89 = v69;
                    float f15 = -Math.abs(androidx.compose.foundation.gestures.snapping.q.calculateDistanceToDesiredSnapPosition(v88, v2, v3, v13, ((f)object4).getOffset(), ((f)object4).getIndex(), p1, v));
                    if(Float.compare(f14, f15) < 0) {
                        f14 = f15;
                        object0 = object4;
                    }
                    if(v91 == v90) {
                        break;
                    }
                    ++v91;
                    arrayList2 = arrayList4;
                    v69 = v89;
                }
            }
            else {
                v89 = v69;
                arrayList4 = arrayList2;
            }
        }
        int v92 = p1.position(v1, v9, v2, v3, (((f)object0) == null ? 0 : ((f)object0).getIndex()), v);
        if(((f)object0) == null) {
            v94 = v13;
            v93 = 0;
        }
        else {
            v93 = ((f)object0).getOffset();
            v94 = v13;
        }
        float f16 = v94 == 0 ? 0.0f : B.coerceIn(((float)(v92 - v93)) / ((float)v94), -0.5f, 0.5f);
        Object object5 = q0.invoke(v61, v62, new l(arrayList1, d00) {
            final D0 $placementScopeInvalidator;
            final List $positionedPages;

            {
                this.$positionedPages = list0;
                this.$placementScopeInvalidator = d00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                List list0 = this.$positionedPages;
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    ((f)list0.get(v1)).place(m00);
                }
                k0.attachToScope-impl(this.$placementScopeInvalidator);
            }
        });
        return v32 < v || v89 > v1 ? new t(arrayList4, v9, v4, v3, orientation0, -v2, v24, z, v10, f7, ((f)object0), f16, v39, true, p1, ((o0)object5), z2, list4, list5, v11) : new t(arrayList4, v9, v4, v3, orientation0, -v2, v24, z, v10, f7, ((f)object0), f16, v39, false, p1, ((o0)object5), z2, list4, list5, v11);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.pager.PagerMeasureKt.measurePager.4 extends Lambda implements l {
            public static final androidx.compose.foundation.pager.PagerMeasureKt.measurePager.4 INSTANCE;

            static {
                androidx.compose.foundation.pager.PagerMeasureKt.measurePager.4.INSTANCE = new androidx.compose.foundation.pager.PagerMeasureKt.measurePager.4();
            }

            public androidx.compose.foundation.pager.PagerMeasureKt.measurePager.4() {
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

