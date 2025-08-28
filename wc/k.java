package Wc;

import U7.q;
import Vc.v0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.common.w0;
import ud.c;

public abstract class k {
    public static final void HomeHorizontalPagerTab(w w0, boolean z, q q0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(0x958F8CCD);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            w0.CafeSelectableChip-xBv1rpU(SizeKt.sizeIn-qDBjuR0$default(w2, 104.0f, 0.0f, 160.0f, 0.0f, 10, null), z, c.INSTANCE.getColors(o1, 6).getTab40BgInactive(o1, 0), c.INSTANCE.getColors(o1, 6).getBtnRed(o1, 0), c.INSTANCE.getColors(o1, 6).getType1(o1, 0), c.INSTANCE.getColors(o1, 6).getTypeOnlyWhite(o1, 0), PaddingKt.PaddingValues-YgX7TsA(16.0f, 10.0f), b.rememberComposableLambda(901317490, true, new v0(z, q0, 1), o1, 54), o1, v2 & 0x70 | 0xD80000, 0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new j(w1, z, q0, v, v1, 0));
        }
    }
}

