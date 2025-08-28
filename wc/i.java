package Wc;

import U7.a;
import U7.p;
import U7.r;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.q;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt;

public abstract class i {
    public static final void HomeCafeCenterHorizontalPager-_X57SAw(w w0, PagerState pagerState0, float f, O0 o00, float f1, int v, r r0, o o0, int v1, int v2) {
        float f3;
        O0 o01;
        float f2;
        w w1;
        int v4;
        s s0;
        float f8;
        int v3;
        A.checkNotNullParameter(pagerState0, "pagerState");
        A.checkNotNullParameter(r0, "pageContent");
        o o1 = ((s)o0).startRestartGroup(1500326878);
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
            v3 |= (((s)o1).changed(f) ? 0x100 : 0x80);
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
            v3 |= (((s)o1).changed(f1) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(r0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v3) != 0x92492 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            float f4 = (v2 & 4) == 0 ? f : 312.0f;
            O0 o02 = (v2 & 8) == 0 ? o00 : PaddingKt.PaddingValues-YgX7TsA$default(18.0f, 0.0f, 2, null);
            float f5 = (v2 & 16) == 0 ? f1 : 8.0f;
            int v5 = (v2 & 0x20) == 0 ? v : 0;
            Configuration configuration0 = (Configuration)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v6 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f6 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((s)o1), w.Companion);
            f f7 = androidx.compose.ui.node.g.Companion;
            a a0 = f7.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f7, o2, n00, o2, f6);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v6)) {
                z.w(v6, ((s)o2), v6, p0);
            }
            Updater.set-impl(((s)o2), w3, f7.getSetModifier());
            long v7 = g0.k.DpSize-YgX7TsA(configuration0.screenWidthDp, configuration0.screenHeightDp);
            if(l.INSTANCE.isLargeScreen-0680j_4(((float)configuration0.screenWidthDp))) {
                ((s)o1).startReplaceGroup(-1047346617);
                f8 = f4;
                PagerKt.HorizontalPager-oI3XNZo(pagerState0, w2, o02, new androidx.compose.foundation.pager.i(f4, null), v5, f5, null, null, false, false, null, null, null, r0, ((s)o1), v3 >> 3 & 0xE000 | (v3 >> 3 & 14 | v3 << 3 & 0x70 | v3 >> 3 & 0x380) | v3 << 3 & 0x70000, v3 >> 9 & 0x1C00, 0x1FC0);
                ((s)o1).endReplaceGroup();
                s0 = (s)o1;
            }
            else {
                f8 = f4;
                s0 = (s)o1;
                s0.startReplaceGroup(-1046963395);
                CafeHorizontalPagerKt.CafeCenterHorizontalPager-ghGYof4(w2, pagerState0, q.getWidth-D9Ej5fM(v7), f8, o02, f5, v5, r0, s0, v3 & 0x7E | v3 << 3 & 0x1C00 | v3 << 3 & 0xE000 | v3 << 3 & 0x70000 | 0x380000 & v3 << 3 | v3 << 3 & 0x1C00000, 0);
                s0.endReplaceGroup();
            }
            s0.endNode();
            w1 = w2;
            o01 = o02;
            f3 = f5;
            v4 = v5;
            f2 = f8;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v4 = v;
            w1 = w0;
            f2 = f;
            o01 = o00;
            f3 = f1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new h(w1, pagerState0, f2, o01, f3, v4, r0, v1, v2));
        }
    }
}

