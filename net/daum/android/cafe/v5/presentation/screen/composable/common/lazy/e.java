package net.daum.android.cafe.v5.presentation.screen.composable.common.lazy;

import Id.f;
import Tc.n;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Vc.S;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeErrorKt;
import net.daum.android.cafe.v5.presentation.screen.composable.util.LazyListPagingStateKt;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public abstract class e {
    public static final void CafePagingLazyColumn(w w0, O0 o00, LazyListState lazyListState0, n n0, a a0, p p0, l l0, l l1, q q0, p p1, o o0, int v, int v1) {
        q q1;
        l l2;
        p p3;
        LazyListState lazyListState1;
        O0 o01;
        w w1;
        LazyListState lazyListState2;
        q q2;
        l l3;
        O0 o02;
        w w2;
        LazyListState lazyListState3;
        p p2;
        int v2;
        A.checkNotNullParameter(n0, "lazyPagingItems");
        A.checkNotNullParameter(a0, "onLoadMore");
        A.checkNotNullParameter(l1, "onErrorClick");
        A.checkNotNullParameter(p1, "content");
        o o1 = ((s)o0).startRestartGroup(-1987081907);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(o00) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= ((v1 & 4) != 0 || !((s)o1).changed(lazyListState0) ? 0x80 : 0x100);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(n0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            p2 = p0;
        }
        else if((0x30000 & v) == 0) {
            p2 = p0;
            v2 |= (((s)o1).changedInstance(p2) ? 0x20000 : 0x10000);
        }
        else {
            p2 = p0;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v1 & 1) == 0 ? w0 : w.Companion;
                O0 o03 = (v1 & 2) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                if((v1 & 4) == 0) {
                    lazyListState3 = lazyListState0;
                }
                else {
                    lazyListState3 = LazyListStateKt.rememberLazyListState(0, 0, ((s)o1), 0, 3);
                    v2 &= -897;
                }
                if((v1 & 0x20) != 0) {
                    p2 = null;
                }
                l l4 = (v1 & 0x40) == 0 ? l0 : null;
                if((v1 & 0x100) == 0) {
                    q2 = q0;
                    w2 = w3;
                    lazyListState2 = lazyListState3;
                    o02 = o03;
                    l3 = l4;
                }
                else {
                    w2 = w3;
                    lazyListState2 = lazyListState3;
                    o02 = o03;
                    l3 = l4;
                    q2 = null;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                w2 = w0;
                o02 = o00;
                l3 = l0;
                q2 = q0;
                lazyListState2 = lazyListState0;
            }
            ((s)o1).endDefaults();
            e.CafePagingLazyColumn(w2, o02, lazyListState2, n0, null, false, a0, p2, l3, q2, b.rememberComposableLambda(0xEAC2BFA, true, new S(l1, 3), ((s)o1), 54), p1, ((s)o1), v2 & 0x1FFE | 0x380000 & v2 << 6 | 0x1C00000 & v2 << 6 | v2 << 6 & 0xE000000 | v2 << 3 & 0x70000000, v2 >> 24 & 0x70 | 6, 0x30);
            w1 = w2;
            o01 = o02;
            lazyListState1 = lazyListState2;
            p3 = p2;
            l2 = l3;
            q1 = q2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            o01 = o00;
            lazyListState1 = lazyListState0;
            p3 = p2;
            l2 = l0;
            q1 = q0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.b(w1, o01, lazyListState1, n0, a0, p3, l2, l1, q1, p1, v, v1));
        }
    }

    public static final void CafePagingLazyColumn(w w0, O0 o00, LazyListState lazyListState0, n n0, androidx.compose.foundation.layout.A a0, boolean z, a a1, p p0, l l0, q q0, q q1, p p1, o o0, int v, int v1, int v2) {
        q q3;
        q q2;
        l l1;
        p p2;
        boolean z1;
        androidx.compose.foundation.layout.A a2;
        LazyListState lazyListState1;
        O0 o01;
        w w1;
        s s1;
        w w7;
        int v8;
        q q7;
        s s0;
        List list1;
        Tc.w w5;
        int v6;
        int v5;
        q q5;
        q q4;
        l l2;
        p p3;
        boolean z2;
        androidx.compose.foundation.layout.A a4;
        LazyListState lazyListState2;
        O0 o02;
        w w2;
        LazyListState lazyListState3;
        int v4;
        int v3;
        A.checkNotNullParameter(n0, "lazyPagingItems");
        A.checkNotNullParameter(a1, "onLoadMore");
        A.checkNotNullParameter(p1, "content");
        o o1 = ((s)o0).startRestartGroup(-205932640);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o1).changed(o00) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v3 |= ((v2 & 4) != 0 || !((s)o1).changed(lazyListState0) ? 0x80 : 0x100);
        }
        if((v & 0xC00) == 0) {
            v3 |= (((s)o1).changed(n0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o1).changed(a0) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v3 |= (((s)o1).changedInstance(a1) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v3 |= (((s)o1).changedInstance(q0) ? 0x20000000 : 0x10000000);
        }
        if((v2 & 0x400) == 0) {
            v4 = (v1 & 6) == 0 ? v1 | (((s)o1).changedInstance(q1) ? 4 : 2) : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v4 |= (((s)o1).changedInstance(p1) ? 0x20 : 16);
        }
        if((v3 & 306783379) != 306783378 || (v4 & 19) != 18 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            androidx.compose.runtime.internal.a a3 = null;
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v2 & 1) == 0 ? w0 : w.Companion;
                O0 o03 = (v2 & 2) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                if((v2 & 4) == 0) {
                    lazyListState3 = lazyListState0;
                }
                else {
                    lazyListState3 = LazyListStateKt.rememberLazyListState(0, 0, ((s)o1), 0, 3);
                    v3 &= -897;
                }
                androidx.compose.foundation.layout.A a5 = (v2 & 16) == 0 ? a0 : Arrangement.INSTANCE.getTop();
                boolean z3 = (v2 & 0x20) == 0 ? z : true;
                l l3 = (v2 & 0x100) == 0 ? l0 : null;
                q q6 = (v2 & 0x200) == 0 ? q0 : null;
                p3 = (v2 & 0x80) == 0 ? p0 : null;
                if((v2 & 0x400) == 0) {
                    o02 = o03;
                    l2 = l3;
                    z2 = z3;
                    q4 = q6;
                    a4 = a5;
                    q5 = q1;
                }
                else {
                    o02 = o03;
                    l2 = l3;
                    z2 = z3;
                    q4 = q6;
                    a4 = a5;
                    q5 = null;
                }
                w2 = w3;
                v5 = v3;
                lazyListState2 = lazyListState3;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
                w2 = w0;
                o02 = o00;
                lazyListState2 = lazyListState0;
                a4 = a0;
                z2 = z;
                p3 = p0;
                l2 = l0;
                q4 = q0;
                q5 = q1;
                v5 = v3;
            }
            ((s)o1).endDefaults();
            List list0 = n0.getItems().toList();
            Tc.w w4 = n0.getLoadStates();
            if(w4.getCanPaginate()) {
                ((s)o1).startReplaceGroup(0x992E0925);
                v6 = v4;
                w5 = w4;
                list1 = list0;
                LazyListPagingStateKt.onPageEnded(lazyListState2, 0, w4.getPage(), a1, ((s)o1), v5 >> 6 & 14 | v5 >> 9 & 0x1C00, 1);
                ((s)o1).endReplaceGroup();
                s0 = (s)o1;
            }
            else {
                v6 = v4;
                w5 = w4;
                list1 = list0;
                s0 = (s)o1;
                s0.startReplaceGroup(0x98FFC3A2);
                s0.endReplaceGroup();
            }
            if(z2) {
                s0.startReplaceGroup(0x9930629E);
                CafeLazyColumnKt.scrollToTopOnLoadState(lazyListState2, w5.getRefresh(), s0, v5 >> 6 & 14);
            }
            else {
                s0.startReplaceGroup(0x98FFC3A2);
            }
            s0.endReplaceGroup();
            ErrorLayoutType errorLayoutType0 = w5.getErrorLayout();
            if(!OcafeErrorKt.hasLayout(errorLayoutType0) || q5 == null) {
                s0.startReplaceGroup(0x9934C27D);
            }
            else {
                s0.startReplaceGroup(0x9933D4C9);
                a3 = b.rememberComposableLambda(0x92ECD89A, true, new f(9, q5, errorLayoutType0), s0, 54);
            }
            s0.endReplaceGroup();
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v7 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w6 = androidx.compose.ui.n.materializeModifier(s0, w2);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a6 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a6);
            }
            else {
                s0.useNode();
            }
            p p4 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting()) {
                q7 = q5;
                z.w(v7, s0, v7, p4);
            }
            else {
                q7 = q5;
                if(!A.areEqual(s0.rememberedValue(), v7)) {
                    z.w(v7, s0, v7, p4);
                }
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            boolean z4 = s0.changed(a3);
            boolean z5 = s0.changedInstance(list1);
            boolean z6 = s0.changed(w5);
            Object object0 = s0.rememberedValue();
            if((z4 | (0x70000000 & v5) == 0x20000000 | ((v6 & 0x70) == 0x20 ? 1 : 0) | z5 | z6 | ((0xE000000 & v5) == 0x4000000 ? 1 : 0) | ((0x1C00000 & v5) == 0x800000 ? 1 : 0) | ((v5 & 0x1C00) == 0x800 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                w7 = w2;
                s1 = s0;
                v8 = v5;
                q3 = q7;
                c c0 = new c(q4, a3, p1, list1, w5, l2, p3, n0);
                s1.updateRememberedValue(c0);
                object0 = c0;
            }
            else {
                q3 = q7;
                v8 = v5;
                w7 = w2;
                s1 = s0;
            }
            LazyDslKt.LazyColumn(null, lazyListState2, o02, false, a4, null, null, false, ((l)object0), s1, v8 >> 3 & 0x70 | v8 << 3 & 0x380 | v8 & 0xE000, 0xE9);
            if(a3 == null) {
                s1.startReplaceGroup(-45713240);
            }
            else {
                s1.startReplaceGroup(-41042532);
                ((ComposableLambdaImpl)a3).invoke(s1, 0);
            }
            s1.endReplaceGroup();
            s1.endNode();
            o01 = o02;
            lazyListState1 = lazyListState2;
            w1 = w7;
            a2 = a4;
            z1 = z2;
            p2 = p3;
            l1 = l2;
            q2 = q4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            o01 = o00;
            lazyListState1 = lazyListState0;
            a2 = a0;
            z1 = z;
            p2 = p0;
            l1 = l0;
            q2 = q0;
            q3 = q1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new d(w1, o01, lazyListState1, n0, a2, z1, a1, p2, l1, q2, q3, p1, v, v1, v2));
        }
    }
}

