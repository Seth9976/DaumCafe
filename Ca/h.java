package Ca;

import U7.a;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.notice.B;
import net.daum.android.cafe.v5.presentation.screen.composable.common.w;

public abstract class h {
    public static final void MyNoticeBottomBar(B b0, a a0, a a1, o o0, int v) {
        s s0;
        A.checkNotNullParameter(b0, "state");
        A.checkNotNullParameter(a0, "onSelectAllClick");
        A.checkNotNullParameter(a1, "onDeleteClick");
        o o1 = ((s)o0).startRestartGroup(0x15916FB9);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(b0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if(b0.isEditMode()) {
                s0 = (s)o1;
                s0.startReplaceGroup(-409287786);
                h.a(b0.getSelectAllChecked(), b0.getDeleteEnabled(), a0, a1, s0, v1 << 3 & 0x1F80);
            }
            else {
                s0 = (s)o1;
                s0.startReplaceGroup(-410589879);
            }
            s0.endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new e(b0, a0, a1, v, 0));
        }
    }

    public static final void a(boolean z, boolean z1, a a0, a a1, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x17A7D1D2);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w.CafeBottomBar(b.rememberComposableLambda(0x7E0873CA, true, new f(z, a0, z1, a1, 0), o1, 54), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new g(z, z1, a0, a1, v));
        }
    }
}

