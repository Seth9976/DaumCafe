package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import Fa.f;
import Fa.k;
import U7.a;
import U7.q;
import Vc.W;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.home.HomeAdItem;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.e;
import ud.c;

public abstract class p {
    public static final void HomeAdLIstItem(HomeAdItem homeAdItem0, a a0, o o0, int v, int v1) {
        A.checkNotNullParameter(homeAdItem0, "item");
        o o1 = ((s)o0).startRestartGroup(0xE2013515);
        int v2 = (v & 6) == 0 ? (((s)o1).changed(homeAdItem0) ? 4 : 2) | v : v;
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                Object object0 = ((s)o1).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new e(24);
                    ((s)o1).updateRememberedValue(object0);
                }
                a0 = (a)object0;
            }
            p.a(0L, b.rememberComposableLambda(0xA41A2BE6, true, new W(3, homeAdItem0, a0), o1, 54), o1, 0x30, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new k(homeAdItem0, a0, v, v1, 12));
        }
    }

    public static final void HomeAdPlaceholderListItem(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xEFC752A1);
        if(v != 0 || !((s)o1).getSkipping()) {
            p.a(c.INSTANCE.getColors(o1, 6).getTransparent(o1, 0), null, o1, 0, 2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new f(v, 10));
        }
    }

    public static final void a(long v, q q0, o o0, int v1, int v2) {
        q q1;
        int v5;
        int v4;
        long v3;
        o o1 = ((s)o0).startRestartGroup(0xA6096162);
        if((v1 & 6) == 0) {
            if((v2 & 1) == 0) {
                v3 = v;
                v4 = ((s)o1).changed(v3) ? 4 : 2;
            }
            else {
                v3 = v;
                v4 = 2;
            }
            v5 = v1 | v4;
        }
        else {
            v3 = v;
            v5 = v1;
        }
        if((v2 & 2) != 0) {
            v5 |= 0x30;
            q1 = q0;
        }
        else if((v1 & 0x30) == 0) {
            q1 = q0;
            v5 |= (((s)o1).changedInstance(q1) ? 0x20 : 16);
        }
        else {
            q1 = q0;
        }
        if((v5 & 19) != 18 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 1) != 0) {
                    v3 = ud.a.INSTANCE.getNativeAdBg(((s)o1), 6);
                    v5 &= -15;
                }
                if((v2 & 2) != 0) {
                    q1 = net.daum.android.cafe.v5.presentation.screen.home.composable.item.a.INSTANCE.getLambda$-1121262050$app_prodRelease();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 1) != 0) {
                    v5 &= -15;
                }
            }
            ((s)o1).endDefaults();
            w w0 = BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), 85.0f), v3, null, 2, null);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v6 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
            U7.p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v6)) {
                z.w(v6, ((s)o2), v6, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            q1.invoke(BoxScopeInstance.INSTANCE, ((s)o1), ((int)((v5 << 6 & 0x1C00) >> 6 & 0x70 | 6)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.home.composable.item.n(v3, q1, v1, v2));
        }
    }
}

