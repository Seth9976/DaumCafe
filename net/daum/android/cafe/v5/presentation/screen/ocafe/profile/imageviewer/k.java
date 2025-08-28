package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer;

import Fa.X;
import U7.a;
import U7.l;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.B;
import ud.c;

public abstract class k {
    public static final void ProfileImageViewerScreen(OcafeImage ocafeImage0, a a0, l l0, a a1, o o0, int v) {
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(a0, "onTabImage");
        A.checkNotNullParameter(l0, "onDownloadImage");
        A.checkNotNullParameter(a1, "onNavigateUp");
        o o1 = ((s)o0).startRestartGroup(-955150050);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(ocafeImage0) : ((s)o1).changedInstance(ocafeImage0)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                ((s)o1).updateRememberedValue(object1);
            }
            SurfaceKt.Surface-T9BRK9s(null, null, c.INSTANCE.getColors(((s)o1), 6).getBgOnlyBlack(((s)o1), 0), 0L, 0.0f, 0.0f, null, b.rememberComposableLambda(1027426083, true, new B(ocafeImage0, a0, ((D0)object1), ((D0)object0), a1, l0, 1), ((s)o1), 54), ((s)o1), 0xC00000, 0x7B);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new X(ocafeImage0, a0, l0, a1, v, 9));
        }
    }

    public static final void access$ProfileImageViewerScreen$lambda$5(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }
}

