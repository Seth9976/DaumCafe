package androidx.compose.material3;

import B.e;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.layout.t1;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.Z0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.common.base.z;
import g0.c;
import g0.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/Z0;", "Lg0/c;", "constraints", "Landroidx/compose/ui/layout/o0;", "invoke-0kLqBqw", "(Landroidx/compose/ui/layout/Z0;J)Landroidx/compose/ui/layout/o0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ScaffoldKt.ScaffoldLayout.1.1 extends Lambda implements p {
    final p $bottomBar;
    final q $content;
    final p1 $contentWindowInsets;
    final p $fab;
    final int $fabPosition;
    final p $snackbar;
    final p $topBar;

    public ScaffoldKt.ScaffoldLayout.1.1(p p0, p p1, p p2, int v, p1 p10, p p3, q q0) {
        this.$topBar = p0;
        this.$snackbar = p1;
        this.$fab = p2;
        this.$fabPosition = v;
        this.$contentWindowInsets = p10;
        this.$bottomBar = p3;
        this.$content = q0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke-0kLqBqw(((Z0)object0), ((c)object1).unbox-impl());
    }

    public final o0 invoke-0kLqBqw(Z0 z00, long v) {
        int v48;
        int v47;
        Integer integer1;
        int v45;
        Object object12;
        A0 a00;
        int v38;
        Object object9;
        Object object6;
        Object object4;
        Object object2;
        ArrayList arrayList2;
        Object object0;
        int v1 = c.getMaxWidth-impl(v);
        int v2 = c.getMaxHeight-impl(v);
        long v3 = c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 10, null);
        List list0 = z00.subcompose(ScaffoldLayoutContent.TopBar, this.$topBar);
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v4 = list0.size();
        for(int v5 = 0; v5 < v4; v5 = e.d(((m0)list0.get(v5)), v3, arrayList0, v5, 1)) {
        }
        if(arrayList0.isEmpty()) {
            object0 = null;
        }
        else {
            object0 = arrayList0.get(0);
            int v6 = ((N0)object0).getHeight();
            int v7 = h0.getLastIndex(arrayList0);
            if(1 <= v7) {
                for(int v8 = 1; true; ++v8) {
                    Object object1 = arrayList0.get(v8);
                    int v9 = ((N0)object1).getHeight();
                    if(v6 < v9) {
                        object0 = object1;
                        v6 = v9;
                    }
                    if(v8 == v7) {
                        break;
                    }
                }
            }
        }
        int v10 = ((N0)object0) == null ? 0 : ((N0)object0).getHeight();
        List list1 = z00.subcompose(ScaffoldLayoutContent.Snackbar, this.$snackbar);
        p1 p10 = this.$contentWindowInsets;
        ArrayList arrayList1 = new ArrayList(list1.size());
        int v11 = list1.size();
        for(int v12 = 0; v12 < v11; v12 = e.d(((m0)list1.get(v12)), d.offset-NN6Ew-U(v3, -p10.getLeft(z00, z00.getLayoutDirection()) - p10.getRight(z00, z00.getLayoutDirection()), -p10.getBottom(z00)), arrayList1, v12, 1)) {
        }
        if(arrayList1.isEmpty()) {
            arrayList2 = arrayList1;
            object2 = null;
        }
        else {
            arrayList2 = arrayList1;
            object2 = arrayList2.get(0);
            int v13 = ((N0)object2).getHeight();
            int v14 = h0.getLastIndex(arrayList2);
            if(1 <= v14) {
                for(int v15 = 1; true; ++v15) {
                    Object object3 = arrayList2.get(v15);
                    int v16 = ((N0)object3).getHeight();
                    if(v13 < v16) {
                        object2 = object3;
                        v13 = v16;
                    }
                    if(v15 == v14) {
                        break;
                    }
                }
            }
        }
        int v17 = ((N0)object2) == null ? 0 : ((N0)object2).getHeight();
        if(arrayList2.isEmpty()) {
            object4 = null;
        }
        else {
            object4 = arrayList2.get(0);
            int v18 = ((N0)object4).getWidth();
            int v19 = h0.getLastIndex(arrayList2);
            if(1 <= v19) {
                for(int v20 = 1; true; ++v20) {
                    Object object5 = arrayList2.get(v20);
                    int v21 = ((N0)object5).getWidth();
                    if(v18 < v21) {
                        object4 = object5;
                        v18 = v21;
                    }
                    if(v20 == v19) {
                        break;
                    }
                }
            }
        }
        int v22 = ((N0)object4) == null ? 0 : ((N0)object4).getWidth();
        List list2 = z00.subcompose(ScaffoldLayoutContent.Fab, this.$fab);
        p1 p11 = this.$contentWindowInsets;
        ArrayList arrayList3 = new ArrayList(list2.size());
        int v23 = list2.size();
        for(int v24 = 0; v24 < v23; ++v24) {
            N0 n00 = ((m0)list2.get(v24)).measure-BRTryo0(d.offset-NN6Ew-U(v3, -p11.getLeft(z00, z00.getLayoutDirection()) - p11.getRight(z00, z00.getLayoutDirection()), -p11.getBottom(z00)));
            if(n00.getHeight() == 0 || n00.getWidth() == 0) {
                n00 = null;
            }
            if(n00 != null) {
                arrayList3.add(n00);
            }
        }
        if(arrayList3.isEmpty()) {
            a00 = null;
        }
        else {
            if(arrayList3.isEmpty()) {
                object6 = null;
            }
            else {
                object6 = arrayList3.get(0);
                int v25 = ((N0)object6).getWidth();
                int v26 = h0.getLastIndex(arrayList3);
                if(1 <= v26) {
                    Object object7 = object6;
                    int v27 = v25;
                    for(int v28 = 1; true; ++v28) {
                        Object object8 = arrayList3.get(v28);
                        int v29 = ((N0)object8).getWidth();
                        if(v27 < v29) {
                            object7 = object8;
                            v27 = v29;
                        }
                        if(v28 == v26) {
                            break;
                        }
                    }
                    object6 = object7;
                }
            }
            A.checkNotNull(object6);
            int v30 = ((N0)object6).getWidth();
            if(arrayList3.isEmpty()) {
                object9 = null;
            }
            else {
                object9 = arrayList3.get(0);
                int v31 = ((N0)object9).getHeight();
                int v32 = h0.getLastIndex(arrayList3);
                if(1 <= v32) {
                    Object object10 = object9;
                    int v33 = v31;
                    for(int v34 = 1; true; ++v34) {
                        Object object11 = arrayList3.get(v34);
                        int v35 = ((N0)object11).getHeight();
                        if(v33 < v35) {
                            object10 = object11;
                            v33 = v35;
                        }
                        if(v34 == v32) {
                            break;
                        }
                    }
                    object9 = object10;
                }
            }
            A.checkNotNull(object9);
            int v36 = ((N0)object9).getHeight();
            int v37 = this.$fabPosition;
            B0 b00 = C0.Companion;
            if(!C0.equals-impl0(v37, b00.getStart-ERTFSPs())) {
                if(!(C0.equals-impl0(v37, b00.getEnd-ERTFSPs()) ? true : C0.equals-impl0(v37, b00.getEndOverlay-ERTFSPs()))) {
                    v38 = (v1 - v30) / 2;
                }
                else if(z00.getLayoutDirection() == LayoutDirection.Ltr) {
                    v38 = v1 - z00.roundToPx-0680j_4(ScaffoldKt.access$getFabSpacing$p()) - v30;
                }
                else {
                    v38 = z00.roundToPx-0680j_4(ScaffoldKt.access$getFabSpacing$p());
                }
            }
            else if(z00.getLayoutDirection() == LayoutDirection.Ltr) {
                v38 = z00.roundToPx-0680j_4(ScaffoldKt.access$getFabSpacing$p());
            }
            else {
                v38 = v1 - z00.roundToPx-0680j_4(ScaffoldKt.access$getFabSpacing$p()) - v30;
            }
            a00 = new A0(v38, v30, v36);
        }
        a a0 = b.composableLambdaInstance(0x800FF2D1, true, new p() {
            final p $bottomBar;

            {
                this.$bottomBar = p0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(o o0, int v) {
                if((v & 3) == 2 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                boolean z = !z.A(this.$bottomBar, o0, 0);
            }
        });
        List list3 = z00.subcompose(ScaffoldLayoutContent.BottomBar, a0);
        ArrayList arrayList4 = new ArrayList(list3.size());
        int v39 = list3.size();
        for(int v40 = 0; v40 < v39; v40 = e.d(((m0)list3.get(v40)), v3, arrayList4, v40, 1)) {
        }
        if(arrayList4.isEmpty()) {
            object12 = null;
        }
        else {
            object12 = arrayList4.get(0);
            int v41 = ((N0)object12).getHeight();
            int v42 = h0.getLastIndex(arrayList4);
            if(1 <= v42) {
                for(int v43 = 1; true; ++v43) {
                    Object object13 = arrayList4.get(v43);
                    int v44 = ((N0)object13).getHeight();
                    if(v41 < v44) {
                        object12 = object13;
                        v41 = v44;
                    }
                    if(v43 == v42) {
                        break;
                    }
                }
            }
        }
        Integer integer0 = ((N0)object12) == null ? null : ((N0)object12).getHeight();
        if(a00 == null) {
            integer1 = null;
        }
        else {
            p1 p12 = this.$contentWindowInsets;
            if(integer0 == null || C0.equals-impl0(this.$fabPosition, C0.Companion.getEndOverlay-ERTFSPs())) {
                int v46 = z00.roundToPx-0680j_4(ScaffoldKt.access$getFabSpacing$p());
                v45 = p12.getBottom(z00) + (v46 + a00.getHeight());
            }
            else {
                v45 = z00.roundToPx-0680j_4(ScaffoldKt.access$getFabSpacing$p()) + (a00.getHeight() + ((int)integer0));
            }
            integer1 = v45;
        }
        if(v17 == 0) {
            v48 = 0;
        }
        else {
            if(integer1 == null) {
                v47 = integer0 == null ? this.$contentWindowInsets.getBottom(z00) : ((int)integer0);
            }
            else {
                v47 = (int)integer1;
            }
            v48 = v17 + v47;
        }
        a a1 = b.composableLambdaInstance(0xB7AD96E0, true, new p(z00, arrayList0, v10, arrayList4, integer0, this.$content) {
            final Integer $bottomBarHeight;
            final List $bottomBarPlaceables;
            final q $content;
            final p1 $contentWindowInsets;
            final Z0 $this_SubcomposeLayout;
            final int $topBarHeight;
            final List $topBarPlaceables;

            {
                this.$contentWindowInsets = p10;
                this.$this_SubcomposeLayout = z00;
                this.$topBarPlaceables = list0;
                this.$topBarHeight = v;
                this.$bottomBarPlaceables = list1;
                this.$bottomBarHeight = integer0;
                this.$content = q0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(o o0, int v) {
                float f1;
                if((v & 3) == 2 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                O0 o00 = t1.asPaddingValues(this.$contentWindowInsets, this.$this_SubcomposeLayout);
                float f = this.$topBarPlaceables.isEmpty() ? o00.calculateTopPadding-D9Ej5fM() : this.$this_SubcomposeLayout.toDp-u2uoSUM(this.$topBarHeight);
                if(this.$bottomBarPlaceables.isEmpty()) {
                    f1 = o00.calculateBottomPadding-D9Ej5fM();
                }
                else {
                    Integer integer0 = this.$bottomBarHeight;
                    f1 = integer0 == null ? o00.calculateBottomPadding-D9Ej5fM() : this.$this_SubcomposeLayout.toDp-u2uoSUM(((int)integer0));
                }
                O0 o01 = PaddingKt.PaddingValues-a9UjIt4(PaddingKt.calculateStartPadding(o00, this.$this_SubcomposeLayout.getLayoutDirection()), f, PaddingKt.calculateEndPadding(o00, this.$this_SubcomposeLayout.getLayoutDirection()), f1);
                this.$content.invoke(o01, o0, 0);
            }
        });
        List list4 = z00.subcompose(ScaffoldLayoutContent.MainContent, a1);
        ArrayList arrayList5 = new ArrayList(list4.size());
        int v49 = list4.size();
        for(int v50 = 0; v50 < v49; v50 = e.d(((m0)list4.get(v50)), v3, arrayList5, v50, 1)) {
        }
        return q0.layout$default(z00, v1, v2, null, new l(arrayList0, arrayList2, arrayList4, a00, v1, v22, this.$contentWindowInsets, z00, v2, v48, integer0, arrayList3, integer1) {
            final List $bodyContentPlaceables;
            final Integer $bottomBarHeight;
            final List $bottomBarPlaceables;
            final p1 $contentWindowInsets;
            final Integer $fabOffsetFromBottom;
            final List $fabPlaceables;
            final A0 $fabPlacement;
            final int $layoutHeight;
            final int $layoutWidth;
            final int $snackbarOffsetFromBottom;
            final List $snackbarPlaceables;
            final int $snackbarWidth;
            final Z0 $this_SubcomposeLayout;
            final List $topBarPlaceables;

            {
                this.$bodyContentPlaceables = list0;
                this.$topBarPlaceables = list1;
                this.$snackbarPlaceables = list2;
                this.$bottomBarPlaceables = list3;
                this.$fabPlacement = a00;
                this.$layoutWidth = v;
                this.$snackbarWidth = v1;
                this.$contentWindowInsets = p10;
                this.$this_SubcomposeLayout = z00;
                this.$layoutHeight = v2;
                this.$snackbarOffsetFromBottom = v3;
                this.$bottomBarHeight = integer0;
                this.$fabPlaceables = list4;
                this.$fabOffsetFromBottom = integer1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                List list0 = this.$bodyContentPlaceables;
                int v = list0.size();
                for(int v2 = 0; v2 < v; ++v2) {
                    M0.place$default(m00, ((N0)list0.get(v2)), 0, 0, 0.0f, 4, null);
                }
                List list1 = this.$topBarPlaceables;
                int v3 = list1.size();
                for(int v4 = 0; v4 < v3; ++v4) {
                    M0.place$default(m00, ((N0)list1.get(v4)), 0, 0, 0.0f, 4, null);
                }
                List list2 = this.$snackbarPlaceables;
                int v5 = this.$layoutWidth;
                int v6 = this.$snackbarWidth;
                p1 p10 = this.$contentWindowInsets;
                Z0 z00 = this.$this_SubcomposeLayout;
                int v7 = this.$layoutHeight;
                int v8 = this.$snackbarOffsetFromBottom;
                int v9 = list2.size();
                for(int v10 = 0; v10 < v9; ++v10) {
                    M0.place$default(m00, ((N0)list2.get(v10)), p10.getLeft(z00, z00.getLayoutDirection()) + (v5 - v6) / 2, v7 - v8, 0.0f, 4, null);
                }
                List list3 = this.$bottomBarPlaceables;
                int v11 = this.$layoutHeight;
                Integer integer0 = this.$bottomBarHeight;
                int v12 = list3.size();
                for(int v13 = 0; v13 < v12; ++v13) {
                    M0.place$default(m00, ((N0)list3.get(v13)), 0, v11 - (integer0 == null ? 0 : ((int)integer0)), 0.0f, 4, null);
                }
                A0 a00 = this.$fabPlacement;
                if(a00 != null) {
                    List list4 = this.$fabPlaceables;
                    int v14 = this.$layoutHeight;
                    Integer integer1 = this.$fabOffsetFromBottom;
                    int v15 = list4.size();
                    for(int v1 = 0; v1 < v15; ++v1) {
                        Object object0 = list4.get(v1);
                        A.checkNotNull(integer1);
                        M0.place$default(m00, ((N0)object0), a00.getLeft(), v14 - ((int)integer1), 0.0f, 4, null);
                    }
                }
            }
        }, 4, null);
    }
}

