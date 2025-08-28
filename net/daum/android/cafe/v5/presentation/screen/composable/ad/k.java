package net.daum.android.cafe.v5.presentation.screen.composable.ad;

import U7.a;
import U7.p;
import U7.q;
import Vc.r0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public abstract class k {
    public static final void CafeAd(w w0, g g0, i i0, q q0, q q1, o o0, int v, int v1) {
        w w1;
        q q2;
        g g1;
        int v2;
        A.checkNotNullParameter(i0, "state");
        A.checkNotNullParameter(q1, "content");
        o o1 = ((s)o0).startRestartGroup(0xBC005CD8);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            g1 = g0;
        }
        else if((v & 0x30) == 0) {
            g1 = g0;
            v2 |= (((s)o1).changed(g1) ? 0x20 : 16);
        }
        else {
            g1 = g0;
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(i0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            q2 = q0;
        }
        else if((v & 0xC00) == 0) {
            q2 = q0;
            v2 |= (((s)o1).changedInstance(q2) ? 0x800 : 0x400);
        }
        else {
            q2 = q0;
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(q1) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) == 9362 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            goto label_70;
        }
        w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
        if((v1 & 2) != 0) {
            g1 = g.Companion.getCenter();
        }
        if((v1 & 8) != 0) {
            q2 = m.INSTANCE.getLambda$-1022821683$app_prodRelease();
        }
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g1, false);
        int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
        F f0 = ((s)o1).getCurrentCompositionLocalMap();
        w w3 = n.materializeModifier(((s)o1), w2);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a0 = f1.getConstructor();
        if(((s)o1).getApplier() == null) {
            androidx.compose.runtime.k.invalidApplier();
        }
        ((s)o1).startReusableNode();
        if(((s)o1).getInserting()) {
            ((s)o1).createNode(a0);
        }
        else {
            ((s)o1).useNode();
        }
        o o2 = Updater.constructor-impl(((s)o1));
        p p0 = z.e(f1, o2, n00, o2, f0);
        if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
            z.w(v3, ((s)o2), v3, p0);
        }
        Updater.set-impl(((s)o2), w3, f1.getSetModifier());
        boolean z = false;
        if(i0 instanceof net.daum.android.cafe.v5.presentation.screen.composable.ad.g) {
            z = true;
            ((s)o1).startReplaceGroup(1786045875);
            q1.invoke(((net.daum.android.cafe.v5.presentation.screen.composable.ad.g)i0).getBinder(), ((s)o1), ((int)(v2 >> 9 & 0x70)));
            ((s)o1).endReplaceGroup();
        }
        else if(i0 instanceof h) {
            z = true;
            ((s)o1).startReplaceGroup(1786047928);
            q2.invoke(Boolean.valueOf(((h)i0).isError()), ((s)o1), ((int)(v2 >> 6 & 0x70)));
            ((s)o1).endReplaceGroup();
        }
        if(z) {
            ((s)o1).endNode();
            w1 = w2;
        label_70:
            u1 u10 = ((s)o1).endRestartGroup();
            if(u10 != null) {
                ((RecomposeScopeImpl)u10).updateScope(new r0(w1, g1, i0, q2, q1, v, v1, 4));
            }
            return;
        }
        ((s)o1).startReplaceGroup(0x6A74E032);
        ((s)o1).endReplaceGroup();
        throw new NoWhenBranchMatchedException();
    }

    public static final void CafeAsyncAd(w w0, g g0, CafeAdLoader cafeAdLoader0, long v, q q0, q q1, o o0, int v1, int v2) {
        q q2;
        CafeAdLoader cafeAdLoader2;
        g g2;
        w w1;
        w w2;
        CafeAdLoader cafeAdLoader3;
        g g3;
        q q3;
        int v4;
        CafeAdLoader cafeAdLoader1;
        g g1;
        int v3;
        A.checkNotNullParameter(q1, "content");
        o o1 = ((s)o0).startRestartGroup(0xB63C6676);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
            g1 = g0;
        }
        else if((v1 & 0x30) == 0) {
            g1 = g0;
            v3 |= (((s)o1).changed(g1) ? 0x20 : 16);
        }
        else {
            g1 = g0;
        }
        if((v1 & 0x180) == 0) {
            if((v2 & 4) == 0) {
                cafeAdLoader1 = cafeAdLoader0;
                v4 = ((s)o1).changed(cafeAdLoader1) ? 0x100 : 0x80;
            }
            else {
                cafeAdLoader1 = cafeAdLoader0;
                v4 = 0x80;
            }
            v3 |= v4;
        }
        else {
            cafeAdLoader1 = cafeAdLoader0;
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(q0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(q1) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 2) != 0) {
                    g1 = g.Companion.getCenter();
                }
                if((v2 & 4) != 0) {
                    v3 &= -897;
                    cafeAdLoader1 = (CafeAdLoader)((s)o1).consume(CafeAdLoaderKt.getLocalAdLoader());
                }
                if((v2 & 16) == 0) {
                    w2 = w3;
                label_67:
                    g3 = g1;
                    cafeAdLoader3 = cafeAdLoader1;
                    q3 = q0;
                }
                else {
                    w2 = w3;
                    q3 = m.INSTANCE.getLambda$-912069279$app_prodRelease();
                    g3 = g1;
                    cafeAdLoader3 = cafeAdLoader1;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
                w2 = w0;
                goto label_67;
            }
            ((s)o1).endDefaults();
            k.CafeAd(w2, g3, CafeAdStateKt.rememberCafeAdState(null, cafeAdLoader3, v, ((s)o1), v3 >> 3 & 0x3F0, 1), q3, q1, ((s)o1), v3 & 0x7E | v3 >> 3 & 0x1C00 | v3 >> 3 & 0xE000, 0);
            w1 = w2;
            g2 = g3;
            cafeAdLoader2 = cafeAdLoader3;
            q2 = q3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            g2 = g1;
            cafeAdLoader2 = cafeAdLoader1;
            q2 = q0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new j(w1, g2, cafeAdLoader2, v, q2, q1, v1, v2));
        }
    }
}

