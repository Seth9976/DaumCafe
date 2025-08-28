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
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeLabel;

public abstract class e {
    public static final void OcafeMainLabelItem(w w0, boolean z, OcafeLabel ocafeLabel0, l l0, o o0, int v, int v1) {
        boolean z1;
        w w1;
        int v2;
        A.checkNotNullParameter(ocafeLabel0, "label");
        A.checkNotNullParameter(l0, "onLabelClick");
        o o1 = ((s)o0).startRestartGroup(0xAAAF22F4);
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
            v2 |= (((s)o1).changed(ocafeLabel0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            boolean z2 = (v1 & 2) == 0 ? z : true;
            k.OcafeMainRow-sW7UJKQ(PaddingKt.padding-qDBjuR0$default(w2, 0.0f, ((float)(z2 ? 27 : 0)), 0.0f, 5.0f, 5, null), 0L, false, b.rememberComposableLambda(0x9C7D60A1, true, new W(8, ocafeLabel0, l0), o1, 54), o1, 0xC00, 6);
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
            ((RecomposeScopeImpl)u10).updateScope(new u(w1, z1, ocafeLabel0, l0, v, v1, 7));
        }
    }
}

