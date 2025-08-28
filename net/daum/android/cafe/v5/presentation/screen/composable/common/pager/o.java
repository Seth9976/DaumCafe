package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import U7.q;
import U7.r;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.h;
import androidx.compose.foundation.pager.j;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.e;
import androidx.compose.ui.g;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.jvm.internal.A;

public abstract class o {
    public static final void CafeInfiniteLoopVerticalPager-zadm560(w w0, List list0, PagerState pagerState0, O0 o00, j j0, float f, int v, e e0, boolean z, q q0, androidx.compose.runtime.o o0, int v1, int v2) {
        j j1;
        boolean z1;
        e e1;
        int v4;
        float f1;
        O0 o01;
        PagerState pagerState1;
        w w1;
        boolean z2;
        j j2;
        int v6;
        e e2;
        int v5;
        float f2;
        O0 o02;
        PagerState pagerState2;
        w w2;
        int v3;
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(q0, "pageContent");
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(1126023003);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= ((v2 & 4) != 0 || !((s)o1).changed(pagerState0) ? 0x80 : 0x100);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(o00) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(j0) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v3 |= (((s)o1).changed(e0) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(q0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v3) != 306783378 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 4) == 0) {
                    pagerState2 = pagerState0;
                }
                else {
                    pagerState2 = CafePagerStateKt.rememberInfiniteLoopPagerState(list0.size(), 0L, null, ((s)o1), 0, 6);
                    v3 &= -897;
                }
                v5 = 0;
                o02 = (v2 & 8) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                j2 = (v2 & 16) == 0 ? j0 : h.INSTANCE;
                f2 = (v2 & 0x20) == 0 ? f : 0.0f;
                if((v2 & 0x40) == 0) {
                    v5 = v;
                }
                e2 = (v2 & 0x80) == 0 ? e0 : g.Companion.getCenterHorizontally();
                if((v2 & 0x100) == 0) {
                    v6 = v3;
                    z2 = z;
                }
                else {
                    v6 = v3;
                    z2 = true;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
                w2 = w0;
                pagerState2 = pagerState0;
                o02 = o00;
                f2 = f;
                v5 = v;
                e2 = e0;
                v6 = v3;
                j2 = j0;
                z2 = z;
            }
            ((s)o1).endDefaults();
            o.CafeVerticalPager-gNPyAyM(w2, pagerState2, j2, o02, f2, v5, e2, z2, b.rememberComposableLambda(0xCEA88910, true, new f(list0, q0, 2), ((s)o1), 54), ((s)o1), v6 & 14 | 0x6000000 | v6 >> 3 & 0x70 | v6 >> 6 & 0x380 | v6 & 0x1C00 | 0xE000 & v6 >> 3 | 0x70000 & v6 >> 3 | 0x380000 & v6 >> 3 | 0x1C00000 & v6 >> 3, 0);
            j1 = j2;
            v4 = v5;
            e1 = e2;
            w1 = w2;
            pagerState1 = pagerState2;
            z1 = z2;
            o01 = o02;
            f1 = f2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            pagerState1 = pagerState0;
            o01 = o00;
            f1 = f;
            v4 = v;
            e1 = e0;
            z1 = z;
            j1 = j0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new d(w1, list0, pagerState1, o01, j1, f1, v4, e1, z1, q0, v1, v2));
        }
    }

    public static final void CafeVerticalPager-gNPyAyM(w w0, PagerState pagerState0, j j0, O0 o00, float f, int v, e e0, boolean z, r r0, androidx.compose.runtime.o o0, int v1, int v2) {
        e e1;
        float f1;
        O0 o01;
        j j1;
        boolean z1;
        int v4;
        w w1;
        int v3;
        A.checkNotNullParameter(pagerState0, "pagerState");
        A.checkNotNullParameter(r0, "pageContent");
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x9F40B4F2);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(pagerState0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(j0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(o00) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v3 |= (((s)o1).changed(e0) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(r0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v3) != 0x2492492 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            j j2 = (v2 & 4) == 0 ? j0 : h.INSTANCE;
            O0 o02 = (v2 & 8) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
            float f2 = (v2 & 16) == 0 ? f : 0.0f;
            int v5 = (v2 & 0x20) == 0 ? v : 0;
            e e2 = (v2 & 0x40) == 0 ? e0 : g.Companion.getCenterHorizontally();
            boolean z2 = (v2 & 0x80) == 0 ? z : true;
            PagerKt.VerticalPager-oI3XNZo(pagerState0, w2, o02, j2, v5, f2, e2, null, z2, false, null, null, null, r0, o1, v3 >> 3 & 0xE000 | (v3 >> 3 & 14 | v3 << 3 & 0x70 | v3 >> 3 & 0x380 | v3 << 3 & 0x1C00) | 0x70000 & v3 << 3 | 0x380000 & v3 | 0xE000000 & v3 << 3, v3 >> 15 & 0x1C00, 7808);
            w1 = w2;
            j1 = j2;
            o01 = o02;
            f1 = f2;
            v4 = v5;
            e1 = e2;
            z1 = z2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v4 = v;
            z1 = z;
            j1 = j0;
            o01 = o00;
            f1 = f;
            e1 = e0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new n(w1, pagerState0, j1, o01, f1, v4, e1, z1, r0, v1, v2));
        }
    }
}

