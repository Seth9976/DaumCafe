package Fa;

import U7.a;
import U7.p;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.i;
import ud.c;

public abstract class j {
    public static final void PopularAdBannerItem(i i0, a a0, a a1, o o0, int v) {
        A.checkNotNullParameter(i0, "state");
        A.checkNotNullParameter(a0, "onClick");
        A.checkNotNullParameter(a1, "onReloadAd");
        o o1 = ((s)o0).startRestartGroup(-1407655576);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(i0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            y.PopularCard(null, b.rememberComposableLambda(0xA787ECDB, true, new d(i0, a0, a1, 0), o1, 54), o1, 0x30, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new e(i0, a0, a1, v, 0));
        }
    }

    public static final void PopularAdBannerPlaceholder(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x7AB9B067);
        if(v != 0 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = PaddingKt.padding-3ABfNKs(t0, 18.0f);
            androidx.compose.ui.d d0 = g.Companion;
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), d0.getStart(), o1, 0);
            int v1 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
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
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v1)) {
                z.w(v1, ((s)o2), v1, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            w w2 = BackgroundKt.background-bw27NRU(AspectRatioKt.aspectRatio$default(SizeKt.widthIn-VpY3zN4$default(t0, 0.0f, 776.0f, 1, null), 2.0f, false, 2, null), c.INSTANCE.getColors(((s)o1), 6).getSkeleton(((s)o1), 0), B.k.RoundedCornerShape-0680j_4(12.0f));
            BoxKt.Box(H.INSTANCE.align(w2, d0.getCenterHorizontally()), ((s)o1), 0);
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 20.0f, 0.0f, 0.0f, 13, null), 0.0f, 1, null), 10.0f), c.INSTANCE.getColors(((s)o1), 6).getSkeleton(((s)o1), 0), null, 2, null), ((s)o1), 0);
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.size-VpY3zN4(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 10.0f, 0.0f, 7.0f, 5, null), 100.0f, 10.0f), c.INSTANCE.getColors(((s)o1), 6).getSkeleton(((s)o1), 0), null, 2, null), ((s)o1), 0);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.f(v, 0));
        }
    }
}

