package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import U7.l;
import Vc.v0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.model.OcafeGuidance;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.i;
import ud.c;

public abstract class g {
    public static final void OcafeMainGuidanceItem(w w0, boolean z, boolean z1, OcafeGuidance ocafeGuidance0, o o0, int v, int v1) {
        boolean z3;
        boolean z2;
        w w1;
        int v2;
        A.checkNotNullParameter(ocafeGuidance0, "guidance");
        o o1 = ((s)o0).startRestartGroup(0x707B1686);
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
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(ocafeGuidance0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            boolean z4 = (v1 & 2) == 0 ? z : true;
            boolean z5 = (v1 & 4) == 0 ? z1 : false;
            w w3 = I.dashedBorder-P62OM_Y(PaddingKt.padding-qDBjuR0$default(w2, 0.0f, (z4 ? 11.0f : 0.0f), 0.0f, 16.0f, 5, null), 0.5f, c.INSTANCE.getColors(o1, 6).getLineMildBlack(o1, 0), 10.0f, 0.0f, o1, 0xC30, 8);
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new i(13);
                ((s)o1).updateRememberedValue(object0);
            }
            k.OcafeMainRow-sW7UJKQ(PaddingKt.padding-VpY3zN4(q.semantics(w3, true, ((l)object0)), 18.0f, 12.0f), 0L, z5, b.rememberComposableLambda(2036431545, true, new v0(ocafeGuidance0, z5, 5), ((s)o1), 54), ((s)o1), v2 & 0x380 | 0xC00, 2);
            w1 = w2;
            z3 = z5;
            z2 = z4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z2 = z;
            z3 = z1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new f(w1, z2, z3, ocafeGuidance0, v, v1));
        }
    }
}

