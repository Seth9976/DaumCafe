package Fa;

import U7.q;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.ComposeView;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.d;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.i;

public final class m extends d {
    public static final int $stable;
    public static final l Companion;
    public final q c;

    static {
        m.Companion = new l(null);
        m.$stable = 8;
    }

    public m(ComposeView composeView0, q q0) {
        A.checkNotNullParameter(composeView0, "composeView");
        A.checkNotNullParameter(q0, "item");
        super(composeView0);
        this.c = q0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.d
    public void ComposeView(Object object0, int v, o o0, int v1) {
        this.ComposeView(((i)object0), v, o0, v1);
    }

    public void ComposeView(i i0, int v, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(-1694065704);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(i0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(this) ? 0x100 : 0x80);
        }
        if((v2 & 0x83) != 130 || !((s)o1).getSkipping()) {
            this.c.invoke(i0, o1, ((int)(v2 & 14)));
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new k(this, i0, v, v1, 0));
        }
    }

    public final q getItem() {
        return this.c;
    }
}

