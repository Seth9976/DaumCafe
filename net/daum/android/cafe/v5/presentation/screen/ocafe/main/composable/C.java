package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import Fa.u;
import U7.l;
import Vc.W;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.model.OcafeBanner;

public abstract class c {
    public static final void OcafeBannerItem(w w0, boolean z, OcafeBanner ocafeBanner0, l l0, o o0, int v, int v1) {
        boolean z1;
        w w1;
        int v2;
        A.checkNotNullParameter(ocafeBanner0, "banner");
        A.checkNotNullParameter(l0, "onBannerClick");
        o o1 = ((s)o0).startRestartGroup(0x6F71E415);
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
            v2 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(ocafeBanner0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            boolean z2 = (v1 & 2) == 0 ? z : true;
            k.OcafeMainCard-vywBR7E(PaddingKt.padding-qDBjuR0$default(w2, 0.0f, 0.0f, 0.0f, 5.0f, 7, null), I.copy-DH4mp8Y(h.INSTANCE.cardPaddingValues(z2), null, 0.0f, 0.0f, 0.0f, 10.0f, o1, 0x30000, 15), null, e0.Color(ocafeBanner0.getBgColor()), 0L, 0.0f, b.rememberComposableLambda(0x3EFA4001, true, new W(7, l0, ocafeBanner0), o1, 54), o1, 0x180000, 52);
            w1 = w2;
            z1 = z2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new u(w1, z1, ocafeBanner0, l0, v, v1, 6));
        }
    }
}

