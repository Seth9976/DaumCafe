package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import Fa.Y;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import U7.r;
import Vc.Z;
import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.foundation.pager.h;
import androidx.compose.foundation.pager.i;
import androidx.compose.material3.TabRowKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.f;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.t;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.j;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.screen.composable.common.P0;

public abstract class CafeHorizontalPagerKt {
    public static final void CafeCenterHorizontalPager-ghGYof4(w w0, PagerState pagerState0, float f, float f1, O0 o00, float f2, int v, r r0, o o0, int v1, int v2) {
        int v4;
        float f3;
        w w1;
        int v3;
        A.checkNotNullParameter(pagerState0, "pagerState");
        A.checkNotNullParameter(o00, "contentPadding");
        A.checkNotNullParameter(r0, "pageContent");
        o o1 = ((s)o0).startRestartGroup(802970595);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(pagerState0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(f1) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(o00) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changed(f2) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((0x180000 & v1) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(r0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v3) != 4793490 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            float f4 = (v2 & 0x20) == 0 ? f2 : 0.0f;
            int v5 = (v2 & 0x40) == 0 ? v : 0;
            LayoutDirection layoutDirection0 = (LayoutDirection)((s)o1).consume(CompositionLocalsKt.getLocalLayoutDirection());
            float f5 = PaddingKt.calculateStartPadding(o00, layoutDirection0);
            float f6 = j.constructor-impl(j.constructor-impl(PaddingKt.calculateEndPadding(o00, layoutDirection0) + f5) + f4);
            float f7 = f / (f1 + f6) > 1.0f ? f1 : f - f6;
            boolean z = ((s)o1).changed(pagerState0.getCurrentPageOffsetFraction());
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = N1.derivedStateOf(new P0(f5, (f - f7) / 2.0f, 1, pagerState0));
                ((s)o1).updateRememberedValue(object0);
            }
            CafeHorizontalPagerKt.CafeHorizontalPager-Fsagccs(w2, pagerState0, new i(f7, null), I.copy-DH4mp8Y(o00, null, ((j)((a2)object0).getValue()).unbox-impl(), 0.0f, 0.0f, 0.0f, ((s)o1), v3 >> 12 & 14, 29), f4, v5, null, false, null, r0, ((s)o1), v3 & 0x7E | 0xE000 & v3 >> 3 | v3 >> 3 & 0x70000 | 0x70000000 & v3 << 6, 0x1C0);
            w1 = w2;
            f3 = f4;
            v4 = v5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            f3 = f2;
            v4 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new c(w1, pagerState0, f, f1, o00, f3, v4, r0, v1, v2));
        }
    }

    public static final void CafeHorizontalPager-6qCrX9Q(w w0, List list0, PagerState pagerState0, O0 o00, androidx.compose.foundation.pager.j j0, float f, int v, f f1, boolean z, l l0, q q0, o o0, int v1, int v2, int v3) {
        l l1;
        boolean z1;
        f f3;
        int v5;
        float f2;
        androidx.compose.foundation.pager.j j1;
        O0 o01;
        PagerState pagerState1;
        w w1;
        l l2;
        boolean z2;
        f f5;
        int v6;
        float f4;
        androidx.compose.foundation.pager.j j2;
        O0 o02;
        PagerState pagerState2;
        w w2;
        int v4;
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(q0, "pageContent");
        o o1 = ((s)o0).startRestartGroup(-20598222);
        if((v3 & 1) == 0) {
            v4 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v4 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v4 |= ((v3 & 4) != 0 || !((s)o1).changed(pagerState0) ? 0x80 : 0x100);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(o00) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(j0) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            v4 |= (((s)o1).changed(f) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v4 |= (((s)o1).changed(f1) ? 0x800000 : 0x400000);
        }
        if((v3 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v4 |= (((s)o1).changed(z) ? 0x4000000 : 0x2000000);
        }
        if((v3 & 0x200) != 0) {
            v4 |= 0x30000000;
        }
        else if((v1 & 0x30000000) == 0) {
            v4 |= (((s)o1).changedInstance(l0) ? 0x20000000 : 0x10000000);
        }
        if((v4 & 306783379) != 306783378 || (((v2 & 6) == 0 ? v2 | (((s)o1).changedInstance(q0) ? 4 : 2) : v2) & 3) != 2 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 1) == 0 ? w0 : w.Companion;
                if((v3 & 4) == 0) {
                    pagerState2 = pagerState0;
                }
                else {
                    boolean z3 = ((s)o1).changedInstance(list0);
                    Object object0 = ((s)o1).rememberedValue();
                    if(z3 || object0 == o.Companion.getEmpty()) {
                        object0 = new e(list0, 0);
                        ((s)o1).updateRememberedValue(object0);
                    }
                    pagerState2 = PagerStateKt.rememberPagerState(0, 0.0f, ((a)object0), ((s)o1), 0, 3);
                    v4 &= -897;
                }
                v6 = 0;
                o02 = (v3 & 8) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                j2 = (v3 & 16) == 0 ? j0 : h.INSTANCE;
                f4 = (v3 & 0x20) == 0 ? f : 0.0f;
                if((v3 & 0x40) == 0) {
                    v6 = v;
                }
                f5 = (v3 & 0x80) == 0 ? f1 : g.Companion.getCenterVertically();
                z2 = (v3 & 0x100) == 0 ? z : true;
                l2 = (v3 & 0x200) == 0 ? l0 : null;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                w2 = w0;
                pagerState2 = pagerState0;
                o02 = o00;
                j2 = j0;
                f4 = f;
                v6 = v;
                f5 = f1;
                z2 = z;
                l2 = l0;
            }
            ((s)o1).endDefaults();
            CafeHorizontalPagerKt.CafeHorizontalPager-Fsagccs(w2, pagerState2, j2, o02, f4, v6, f5, z2, l2, b.rememberComposableLambda(0xFE04F058, true, new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.f(list0, q0, 0), ((s)o1), 54), ((s)o1), v4 & 14 | 0x30000000 | v4 >> 3 & 0x70 | v4 >> 6 & 0x380 | v4 & 0x1C00 | 0xE000 & v4 >> 3 | 0x70000 & v4 >> 3 | 0x380000 & v4 >> 3 | 0x1C00000 & v4 >> 3 | 0xE000000 & v4 >> 3, 0);
            z1 = z2;
            o01 = o02;
            v5 = v6;
            f2 = f4;
            f3 = f5;
            w1 = w2;
            pagerState1 = pagerState2;
            l1 = l2;
            j1 = j2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            pagerState1 = pagerState0;
            o01 = o00;
            j1 = j0;
            f2 = f;
            v5 = v;
            f3 = f1;
            z1 = z;
            l1 = l0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.g(w1, list0, pagerState1, o01, j1, f2, v5, f3, z1, l1, q0, v1, v2, v3));
        }
    }

    public static final void CafeHorizontalPager-Fsagccs(w w0, PagerState pagerState0, androidx.compose.foundation.pager.j j0, O0 o00, float f, int v, f f1, boolean z, l l0, r r0, o o0, int v1, int v2) {
        l l1;
        float f3;
        O0 o01;
        boolean z1;
        f f2;
        int v4;
        androidx.compose.foundation.pager.j j1;
        w w1;
        int v3;
        A.checkNotNullParameter(pagerState0, "pagerState");
        A.checkNotNullParameter(r0, "pageContent");
        o o1 = ((s)o0).startRestartGroup(1522070445);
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
            v3 |= (((s)o1).changed(f1) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(r0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v3) != 306783378 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            androidx.compose.foundation.pager.j j2 = (v2 & 4) == 0 ? j0 : h.INSTANCE;
            O0 o02 = (v2 & 8) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
            float f4 = (v2 & 16) == 0 ? f : 0.0f;
            int v5 = (v2 & 0x20) == 0 ? v : 0;
            f f5 = (v2 & 0x40) == 0 ? f1 : g.Companion.getCenterVertically();
            boolean z2 = (v2 & 0x80) == 0 ? z : true;
            l l2 = (v2 & 0x100) == 0 ? l0 : null;
            PagerKt.HorizontalPager-oI3XNZo(pagerState0, w2, o02, j2, v5, f4, f5, null, z2, false, l2, null, null, r0, o1, v3 >> 3 & 0xE000 | (v3 >> 3 & 14 | v3 << 3 & 0x70 | v3 >> 3 & 0x380 | v3 << 3 & 0x1C00) | 0x70000 & v3 << 3 | 0x380000 & v3 | 0xE000000 & v3 << 3, v3 >> 24 & 14 | v3 >> 18 & 0x1C00, 0x1A80);
            w1 = w2;
            j1 = j2;
            o01 = o02;
            f3 = f4;
            v4 = v5;
            f2 = f5;
            z1 = z2;
            l1 = l2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            j1 = j0;
            v4 = v;
            f2 = f1;
            z1 = z;
            o01 = o00;
            f3 = f;
            l1 = l0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new d(w1, pagerState0, j1, o01, f3, v4, f2, z1, l1, r0, v1, v2));
        }
    }

    public static final void CafeHorizontalPagerIndicator-l69fT-s(w w0, int v, a a0, long v1, long v2, float f, float f1, float f2, float f3, o o0, int v3, int v4) {
        float f7;
        float f6;
        float f5;
        long v11;
        long v10;
        float f4;
        w w1;
        long v15;
        float f11;
        int v12;
        float f10;
        float f9;
        float f8;
        w w2;
        int v13;
        int v9;
        long v8;
        int v7;
        long v6;
        int v5;
        A.checkNotNullParameter(a0, "scrollProvider");
        o o1 = ((s)o0).startRestartGroup(0x6C5DF7A9);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v5 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v3 & 0xC00) == 0) {
            if((v4 & 8) == 0) {
                v6 = v1;
                v7 = ((s)o1).changed(v6) ? 0x800 : 0x400;
            }
            else {
                v6 = v1;
                v7 = 0x400;
            }
            v5 |= v7;
        }
        else {
            v6 = v1;
        }
        if((v3 & 0x6000) == 0) {
            if((v4 & 16) == 0) {
                v8 = v2;
                v9 = ((s)o1).changed(v8) ? 0x4000 : 0x2000;
            }
            else {
                v8 = v2;
                v9 = 0x2000;
            }
            v5 |= v9;
        }
        else {
            v8 = v2;
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            v5 |= (((s)o1).changed(f) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v5 |= (((s)o1).changed(f1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v3) == 0) {
            v5 |= ((v4 & 0x80) != 0 || !((s)o1).changed(f2) ? 0x400000 : 0x800000);
        }
        if((v3 & 0x6000000) == 0) {
            v5 |= ((v4 & 0x100) != 0 || !((s)o1).changed(f3) ? 0x2000000 : 0x4000000);
        }
        if((0x2492493 & v5) != 0x2492492 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v3 & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v4 & 1) == 0 ? w0 : w.Companion;
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                    v6 = ud.c.INSTANCE.getColors(s0, 6).getIcRed(s0, 0);
                }
                if((v4 & 16) != 0) {
                    v8 = ud.c.INSTANCE.getColors(s0, 6).getIc2(s0, 0);
                    v5 &= 0xFFFF1FFF;
                }
                f8 = (v4 & 0x20) == 0 ? f : 15.0f;
                f9 = (v4 & 0x40) == 0 ? f1 : 5.0f;
                if((v4 & 0x80) == 0) {
                    v13 = v5;
                    f11 = f2;
                }
                else {
                    v13 = v5 & 0xFE3FFFFF;
                    f11 = f9;
                }
                if((v4 & 0x100) == 0) {
                    v12 = v13;
                    f10 = f3;
                }
                else {
                    v12 = v13 & 0xF1FFFFFF;
                    f10 = f9;
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                if((v4 & 0x80) != 0) {
                    v5 &= 0xFE3FFFFF;
                }
                if((v4 & 0x100) != 0) {
                    v5 &= 0xF1FFFFFF;
                }
                w2 = w0;
                f8 = f;
                f9 = f1;
                f10 = f3;
                v12 = v5;
                f11 = f2;
            }
            s0.endDefaults();
            Context context0 = (Context)s0.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean z = s0.changedInstance(context0);
            Object object0 = s0.rememberedValue();
            if((((v12 & 0x70) == 0x20 ? 1 : 0) | ((v12 & 0x380) == 0x100 | z)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new androidx.room.support.e(a0, context0, v);
                s0.updateRememberedValue(object0);
            }
            w w3 = androidx.compose.ui.semantics.q.semantics$default(w2, false, ((l)object0), 1, null);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenterStart(), false);
            int v14 = k.getCurrentCompositeKeyHash(s0, 0);
            F f12 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
            androidx.compose.ui.node.f f13 = androidx.compose.ui.node.g.Companion;
            a a1 = f13.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f13, s0, n00, s0, f12);
            if(s0.getInserting()) {
                v15 = v8;
                z.w(v14, s0, v14, p0);
            }
            else {
                v15 = v8;
                if(!A.areEqual(s0.rememberedValue(), v14)) {
                    z.w(v14, s0, v14, p0);
                }
            }
            Updater.set-impl(s0, w4, f13.getSetModifier());
            t t0 = w.Companion;
            int v16 = ((0xE000000 & v12 ^ 0x6000000) <= 0x4000000 || !s0.changed(f10)) && (v12 & 0x6000000) != 0x4000000 ? 0 : 1;
            int v17 = ((0xE000 & v12 ^ 0x6000) <= 0x4000 || !s0.changed(v15)) && (v12 & 0x6000) != 0x4000 ? 0 : 1;
            Object object1 = s0.rememberedValue();
            if((((v12 & 0x380) == 0x100 ? 1 : 0) | ((0x70000 & v12) == 0x20000 ? 1 : 0) | ((0x380000 & v12) == 0x100000 ? 1 : 0) | v16 | ((v12 & 0x70) == 0x20 ? 1 : 0) | v17) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new m(a0, f8, f9, f10, v, v15);
                s0.updateRememberedValue(object1);
            }
            BoxKt.Box(SizeKt.size-VpY3zN4(androidx.compose.ui.draw.i.drawBehind(t0, ((l)object1)), (f9 + f10) * ((float)(v - 1)) + f8, f11), s0, 0);
            BoxKt.Box(SizeKt.size-VpY3zN4(androidx.compose.ui.draw.i.drawBehind(t0, new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.k(f9, f10, a0, v6)), f8, f11), s0, 0);
            s0.endNode();
            f6 = f11;
            f5 = f9;
            f7 = f10;
            w1 = w2;
            v10 = v6;
            f4 = f8;
            v11 = v15;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            f4 = f;
            v10 = v6;
            v11 = v8;
            f5 = f1;
            f6 = f2;
            f7 = f3;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.h(w1, v, a0, v10, v11, f4, f5, f6, f7, v3, v4, 1));
        }
    }

    public static final void CafeHorizontalPagerIndicator-l69fT-s(w w0, int v, PagerState pagerState0, long v1, long v2, float f, float f1, float f2, float f3, o o0, int v3, int v4) {
        float f7;
        float f6;
        long v9;
        long v8;
        float f5;
        w w1;
        float f10;
        int v10;
        float f9;
        float f8;
        w w2;
        float f12;
        int v13;
        long v12;
        long v11;
        float f4;
        int v7;
        long v6;
        int v5;
        A.checkNotNullParameter(pagerState0, "pagerState");
        o o1 = ((s)o0).startRestartGroup(0x48FF2089);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v5 |= (((s)o1).changed(pagerState0) ? 0x100 : 0x80);
        }
        if((v3 & 0xC00) == 0) {
            if((v4 & 8) == 0) {
                v6 = v1;
                v7 = ((s)o1).changed(v6) ? 0x800 : 0x400;
            }
            else {
                v6 = v1;
                v7 = 0x400;
            }
            v5 |= v7;
        }
        else {
            v6 = v1;
        }
        if((v3 & 0x6000) == 0) {
            v5 |= ((v4 & 16) != 0 || !((s)o1).changed(v2) ? 0x2000 : 0x4000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
            f4 = f;
        }
        else if((0x30000 & v3) == 0) {
            f4 = f;
            v5 |= (((s)o1).changed(f4) ? 0x20000 : 0x10000);
        }
        else {
            f4 = f;
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v5 |= (((s)o1).changed(f1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v3) == 0) {
            v5 |= ((v4 & 0x80) != 0 || !((s)o1).changed(f2) ? 0x400000 : 0x800000);
        }
        if((0x6000000 & v3) == 0) {
            v5 |= ((v4 & 0x100) != 0 || !((s)o1).changed(f3) ? 0x2000000 : 0x4000000);
        }
        if((0x2492493 & v5) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v4 & 1) == 0 ? w0 : w.Companion;
                if((v4 & 8) == 0) {
                    v11 = v6;
                }
                else {
                    v11 = ud.c.INSTANCE.getColors(((s)o1), 6).getIcRed(((s)o1), 0);
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) == 0) {
                    v12 = v2;
                }
                else {
                    v12 = ud.c.INSTANCE.getColors(((s)o1), 6).getIc2(((s)o1), 0);
                    v5 &= 0xFFFF1FFF;
                }
                float f11 = (v4 & 0x40) == 0 ? f1 : 5.0f;
                if((v4 & 0x80) == 0) {
                    v13 = v5;
                    f12 = f2;
                }
                else {
                    v13 = v5 & 0xFE3FFFFF;
                    f12 = f11;
                }
                if((v4 & 0x100) == 0) {
                    f9 = f3;
                    f8 = f12;
                    f10 = f11;
                }
                else {
                    v13 &= 0xF1FFFFFF;
                    f8 = f12;
                    f10 = f11;
                    f9 = f10;
                }
                v10 = v13;
                f4 = (v4 & 0x20) == 0 ? f4 : 15.0f;
                v9 = v12;
                v6 = v11;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                if((v4 & 0x80) != 0) {
                    v5 &= 0xFE3FFFFF;
                }
                if((v4 & 0x100) != 0) {
                    v5 &= 0xF1FFFFFF;
                }
                w2 = w0;
                f8 = f2;
                f9 = f3;
                v9 = v2;
                v10 = v5;
                f10 = f1;
            }
            ((s)o1).endDefaults();
            Object object0 = ((s)o1).rememberedValue();
            if((v10 & 0x380) == 0x100 || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.a(pagerState0, 0);
                ((s)o1).updateRememberedValue(object0);
            }
            CafeHorizontalPagerKt.CafeHorizontalPagerIndicator-l69fT-s(w2, v, ((a)object0), v6, v9, f4, f10, f8, f9, ((s)o1), v10 & 0xFFFFC7E, 0);
            w1 = w2;
            f6 = f10;
            v8 = v6;
            f7 = f8;
            f5 = f9;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            f5 = f3;
            v8 = v6;
            v9 = v2;
            f6 = f1;
            f7 = f2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.h(w1, v, pagerState0, v8, v9, f4, f6, f7, f5, v3, v4, 0));
        }
    }

    public static final void CafeHorizontalPagerWithIndicator-PfoAEA0(w w0, List list0, PagerState pagerState0, O0 o00, androidx.compose.foundation.pager.j j0, float f, q q0, o o0, int v, int v1) {
        float f1;
        androidx.compose.foundation.pager.j j2;
        O0 o02;
        PagerState pagerState1;
        w w1;
        boolean z1;
        s s1;
        w w2;
        int v3;
        float f2;
        androidx.compose.foundation.pager.j j3;
        O0 o03;
        PagerState pagerState2;
        PagerState pagerState3;
        androidx.compose.foundation.pager.j j1;
        O0 o01;
        int v2;
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(q0, "pageContent");
        o o1 = ((s)o0).startRestartGroup(0x4D513D05);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= ((v1 & 4) != 0 || !((s)o1).changed(pagerState0) ? 0x80 : 0x100);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            o01 = o00;
        }
        else if((v & 0xC00) == 0) {
            o01 = o00;
            v2 |= (((s)o1).changed(o01) ? 0x800 : 0x400);
        }
        else {
            o01 = o00;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            j1 = j0;
        }
        else if((v & 0x6000) == 0) {
            j1 = j0;
            v2 |= (((s)o1).changed(j1) ? 0x4000 : 0x2000);
        }
        else {
            j1 = j0;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v & 1) == 0 || s0.getDefaultsInvalid()) {
                w w3 = (v1 & 1) == 0 ? w0 : w.Companion;
                if((v1 & 4) == 0) {
                    pagerState3 = pagerState0;
                }
                else {
                    boolean z = s0.changedInstance(list0);
                    Object object0 = s0.rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new e(list0, 2);
                        s0.updateRememberedValue(object0);
                    }
                    pagerState3 = PagerStateKt.rememberPagerState(0, 0.0f, ((a)object0), s0, 0, 3);
                    v2 &= -897;
                }
                if((v1 & 8) != 0) {
                    o01 = PaddingKt.PaddingValues-0680j_4(0.0f);
                }
                if((v1 & 16) != 0) {
                    j1 = h.INSTANCE;
                }
                if((v1 & 0x20) == 0) {
                    pagerState2 = pagerState3;
                    o03 = o01;
                    j3 = j1;
                    f2 = f;
                    w2 = w3;
                }
                else {
                    w2 = w3;
                    pagerState2 = pagerState3;
                    f2 = 0.0f;
                    o03 = o01;
                    j3 = j1;
                }
                v3 = v2;
            }
            else {
                s0.skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                pagerState2 = pagerState0;
                o03 = o01;
                j3 = j1;
                f2 = f;
                v3 = v2;
                w2 = w0;
            }
            s0.endDefaults();
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getCenterHorizontally(), s0, 0x30);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w2);
            androidx.compose.ui.node.f f4 = androidx.compose.ui.node.g.Companion;
            a a0 = f4.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f4, s0, n00, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p0);
            }
            Updater.set-impl(s0, w4, f4.getSetModifier());
            CafeHorizontalPagerKt.CafeHorizontalPager-6qCrX9Q(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), list0, pagerState2, o03, j3, f2, 0, null, false, null, q0, s0, v3 & 0x70 | 6 | v3 & 0x380 | v3 & 0x1C00 | 0xE000 & v3 | 0x70000 & v3, v3 >> 18 & 14, 960);
            int v5 = list0.size();
            pagerState1 = pagerState2;
            if((v3 & 0x380 ^ 0x180) > 0x100) {
                s1 = s0;
                z1 = s1.changed(pagerState1) ? true : (v3 & 0x180) == 0x100;
            }
            else {
                s1 = s0;
                z1 = (v3 & 0x180) == 0x100;
            }
            Object object1 = s1.rememberedValue();
            if(z1 || object1 == o.Companion.getEmpty()) {
                object1 = new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.a(pagerState1, 1);
                s1.updateRememberedValue(object1);
            }
            CafeHorizontalPagerKt.CafeHorizontalPagerIndicator-l69fT-s(null, v5, ((a)object1), 0L, 0L, 0.0f, 0.0f, 0.0f, 0.0f, s1, 0, 505);
            s1.endNode();
            o02 = o03;
            j2 = j3;
            f1 = f2;
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            pagerState1 = pagerState0;
            o02 = o01;
            j2 = j1;
            f1 = f;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.l(w1, list0, pagerState1, o02, j2, f1, q0, v, v1));
        }
    }

    public static final void CafeHorizontalPagerWithScrollableTabs-WSk2ftU(w w0, List list0, PagerState pagerState0, float f, O0 o00, androidx.compose.foundation.pager.j j0, int v, f f1, l l0, U7.s s0, r r0, o o0, int v1, int v2, int v3) {
        l l1;
        f f3;
        int v5;
        androidx.compose.foundation.pager.j j1;
        O0 o01;
        float f2;
        PagerState pagerState1;
        w w1;
        O0 o03;
        l l2;
        f f5;
        int v6;
        androidx.compose.foundation.pager.j j2;
        O0 o02;
        float f4;
        PagerState pagerState2;
        w w2;
        int v4;
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(s0, "tabContent");
        A.checkNotNullParameter(r0, "pageContent");
        o o1 = ((s)o0).startRestartGroup(0xB1CD4B8A);
        if((v3 & 1) == 0) {
            v4 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v4 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v4 |= ((v3 & 4) != 0 || !((s)o1).changed(pagerState0) ? 0x80 : 0x100);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(f) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(o00) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            v4 |= (((s)o1).changed(j0) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v4 |= (((s)o1).changed(f1) ? 0x800000 : 0x400000);
        }
        if((v3 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v4 |= (((s)o1).changedInstance(l0) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v1) == 0) {
            v4 |= (((s)o1).changedInstance(s0) ? 0x20000000 : 0x10000000);
        }
        if((v4 & 306783379) != 306783378 || (((v2 & 6) == 0 ? v2 | (((s)o1).changedInstance(r0) ? 4 : 2) : v2) & 3) != 2 || !((s)o1).getSkipping()) {
            s s1 = (s)o1;
            s1.startDefaults();
            if((v1 & 1) == 0 || s1.getDefaultsInvalid()) {
                w2 = (v3 & 1) == 0 ? w0 : w.Companion;
                if((v3 & 4) == 0) {
                    pagerState2 = pagerState0;
                }
                else {
                    boolean z = s1.changedInstance(list0);
                    Object object0 = s1.rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new e(list0, 1);
                        s1.updateRememberedValue(object0);
                    }
                    pagerState2 = PagerStateKt.rememberPagerState(0, 0.0f, ((a)object0), s1, 0, 3);
                    v4 &= -897;
                }
                f4 = (v3 & 8) == 0 ? f : 10.0f;
                o02 = (v3 & 16) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                j2 = (v3 & 0x20) == 0 ? j0 : h.INSTANCE;
                v6 = (v3 & 0x40) == 0 ? v : 0;
                f5 = (v3 & 0x80) == 0 ? f1 : g.Companion.getCenterVertically();
                if((v3 & 0x100) == 0) {
                    l2 = l0;
                }
                else {
                    Object object1 = s1.rememberedValue();
                    if(object1 == o.Companion.getEmpty()) {
                        object1 = new net.daum.android.cafe.v5.presentation.screen.composable.common.I(7);
                        s1.updateRememberedValue(object1);
                    }
                    l2 = (l)object1;
                }
            }
            else {
                s1.skipToGroupEnd();
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                w2 = w0;
                pagerState2 = pagerState0;
                f4 = f;
                o02 = o00;
                j2 = j0;
                v6 = v;
                f5 = f1;
                l2 = l0;
            }
            s1.endDefaults();
            Object object2 = s1.rememberedValue();
            if(object2 == o.Companion.getEmpty()) {
                object2 = B.e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s1), s1);
            }
            V v7 = ((androidx.compose.runtime.I)object2).getCoroutineScope();
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), s1, 0);
            int v8 = k.getCurrentCompositeKeyHash(s1, 0);
            F f6 = s1.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s1, w2);
            androidx.compose.ui.node.f f7 = androidx.compose.ui.node.g.Companion;
            a a0 = f7.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a0);
            }
            else {
                s1.useNode();
            }
            p p0 = z.e(f7, s1, n00, s1, f6);
            if(s1.getInserting()) {
                o03 = o02;
                z.w(v8, s1, v8, p0);
            }
            else {
                o03 = o02;
                if(!A.areEqual(s1.rememberedValue(), v8)) {
                    z.w(v8, s1, v8, p0);
                }
            }
            Updater.set-impl(s1, w3, f7.getSetModifier());
            w w4 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
            TabRowKt.ScrollableTabRow-sKfQg0A(pagerState2.getCurrentPage(), w4, ud.c.INSTANCE.getColors(s1, 6).getTransparent(s1, 0), 0L, f4, net.daum.android.cafe.v5.presentation.screen.composable.common.pager.q.INSTANCE.getLambda$108486880$app_prodRelease(), net.daum.android.cafe.v5.presentation.screen.composable.common.pager.q.INSTANCE.getLambda$-645145377$app_prodRelease(), b.rememberComposableLambda(-876408096, true, new Y(list0, pagerState2, l2, v7, s0, 3), s1, 54), s1, v4 << 3 & 0xE000 | 0xDB0030, 8);
            CafeHorizontalPagerKt.CafeHorizontalPager-Fsagccs(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), pagerState2, j2, o03, 0.0f, v6, f5, false, null, b.rememberComposableLambda(0x770BACA6, true, new Z(list0, r0, 2), s1, 54), s1, v4 >> 3 & 0x70 | 0x30000006 | v4 >> 9 & 0x380 | v4 >> 3 & 0x1C00 | 0x70000 & v4 >> 3 | v4 >> 3 & 0x380000, 400);
            s1.endNode();
            j1 = j2;
            l1 = l2;
            f2 = f4;
            pagerState1 = pagerState2;
            w1 = w2;
            v5 = v6;
            o01 = o03;
            f3 = f5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            pagerState1 = pagerState0;
            f2 = f;
            o01 = o00;
            j1 = j0;
            v5 = v;
            f3 = f1;
            l1 = l0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.i(w1, list0, pagerState1, f2, o01, j1, v5, f3, l1, s0, r0, v1, v2, v3));
        }

        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt$CafeHorizontalPagerWithScrollableTabs$3$1$1$1$1$1", f = "CafeHorizontalPager.kt", i = {}, l = {0xE1}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt.CafeHorizontalPagerWithScrollableTabs.3.1.1.1.1.1 extends SuspendLambda implements p {
            final int $index;
            final PagerState $pagerState;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt.CafeHorizontalPagerWithScrollableTabs.3.1.1.1.1.1(PagerState pagerState0, int v, kotlin.coroutines.d d0) {
                this.$pagerState = pagerState0;
                this.$index = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt.CafeHorizontalPagerWithScrollableTabs.3.1.1.1.1.1(this.$pagerState, this.$index, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt.CafeHorizontalPagerWithScrollableTabs.3.1.1.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return PagerState.animateScrollToPage$default(this.$pagerState, this.$index, 0.0f, null, this, 6, null) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }

    }

    public static final void CafeInfiniteLoopHorizontalPager-zadm560(w w0, List list0, PagerState pagerState0, O0 o00, androidx.compose.foundation.pager.j j0, float f, int v, boolean z, f f1, q q0, o o0, int v1, int v2) {
        androidx.compose.foundation.pager.j j1;
        f f3;
        boolean z1;
        int v4;
        float f2;
        O0 o01;
        PagerState pagerState1;
        w w1;
        androidx.compose.foundation.pager.j j2;
        f f5;
        boolean z2;
        int v5;
        float f4;
        O0 o02;
        PagerState pagerState2;
        w w2;
        int v3;
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(q0, "pageContent");
        o o1 = ((s)o0).startRestartGroup(0x15A285F5);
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
            v3 |= (((s)o1).changed(z) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v3 |= (((s)o1).changed(f1) ? 0x4000000 : 0x2000000);
        }
        if((v1 & 0x30000000) == 0) {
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
                f4 = (v2 & 0x20) == 0 ? f : 0.0f;
                if((v2 & 0x40) == 0) {
                    v5 = v;
                }
                z2 = (v2 & 0x80) == 0 ? z : true;
                f5 = (v2 & 0x100) == 0 ? f1 : g.Companion.getCenterVertically();
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
                w2 = w0;
                pagerState2 = pagerState0;
                o02 = o00;
                f4 = f;
                v5 = v;
                z2 = z;
                f5 = f1;
                j2 = j0;
            }
            ((s)o1).endDefaults();
            CafeHorizontalPagerKt.CafeHorizontalPager-Fsagccs(w2, pagerState2, j2, o02, f4, v5, f5, z2, null, b.rememberComposableLambda(1108005531, true, new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.f(list0, q0, 1), ((s)o1), 54), ((s)o1), v3 & 14 | 0x30000000 | v3 >> 3 & 0x70 | v3 >> 6 & 0x380 | v3 & 0x1C00 | 0xE000 & v3 >> 3 | v3 >> 3 & 0x70000 | 0x380000 & v3 >> 6 | v3 & 0x1C00000, 0x100);
            o01 = o02;
            v4 = v5;
            f2 = f4;
            z1 = z2;
            w1 = w2;
            pagerState1 = pagerState2;
            f3 = f5;
            j1 = j2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            pagerState1 = pagerState0;
            o01 = o00;
            f2 = f;
            v4 = v;
            z1 = z;
            f3 = f1;
            j1 = j0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new d(w1, list0, pagerState1, o01, j1, f2, v4, z1, f3, q0, v1, v2));
        }
    }

    public static final void CafeTabRow-vRFhKjU(w w0, List list0, int v, long v1, long v2, p p0, U7.s s0, o o0, int v3, int v4) {
        long v9;
        long v8;
        long v10;
        w w2;
        int v7;
        long v6;
        w w1;
        int v5;
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(p0, "onTabClick");
        A.checkNotNullParameter(s0, "tabContent");
        o o1 = ((s)o0).startRestartGroup(-482810044);
        if((v4 & 1) != 0) {
            v5 = v3 | 6;
            w1 = w0;
        }
        else if((v3 & 6) == 0) {
            w1 = w0;
            v5 = (((s)o1).changed(w1) ? 4 : 2) | v3;
        }
        else {
            w1 = w0;
            v5 = v3;
        }
        if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v3 & 0xC00) == 0) {
            if((v4 & 8) == 0) {
                v6 = v1;
                v7 = ((s)o1).changed(v6) ? 0x800 : 0x400;
            }
            else {
                v6 = v1;
                v7 = 0x400;
            }
            v5 |= v7;
        }
        else {
            v6 = v1;
        }
        if((v3 & 0x6000) == 0) {
            v5 |= ((v4 & 16) != 0 || !((s)o1).changed(v2) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v3) == 0) {
            v5 |= (((s)o1).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v3) == 0) {
            v5 |= (((s)o1).changedInstance(s0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v5) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v4 & 1) != 0) {
                    w1 = w.Companion;
                }
                if((v4 & 8) != 0) {
                    v6 = ud.c.INSTANCE.getColors(((s)o1), 6).getTransparent(((s)o1), 0);
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) == 0) {
                label_61:
                    w2 = w1;
                    v10 = v6;
                    v9 = v2;
                }
                else {
                    v5 &= 0xFFFF1FFF;
                    v9 = ud.c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0);
                    w2 = w1;
                    v10 = v6;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                goto label_61;
            }
            ((s)o1).endDefaults();
            TabRowKt.TabRow-pAZo6Ak(v, w2, v10, v9, net.daum.android.cafe.v5.presentation.screen.composable.common.pager.q.INSTANCE.getLambda$-885673812$app_prodRelease(), net.daum.android.cafe.v5.presentation.screen.composable.common.pager.q.INSTANCE.getLambda$994944653$app_prodRelease(), b.rememberComposableLambda(0xB91C3EAC, true, new V8.a(list0, v, p0, s0), ((s)o1), 54), ((s)o1), v5 >> 6 & 14 | 0x1B6000 | v5 << 3 & 0x70 | v5 >> 3 & 0x380 | v5 >> 3 & 0x1C00, 0);
            w1 = w2;
            v8 = v10;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v8 = v6;
            v9 = v2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.b(w1, list0, v, v8, v9, p0, s0, v3, v4));
        }
    }
}

