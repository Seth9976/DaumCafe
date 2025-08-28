package Ca;

import U7.a;
import U7.q;
import Z.g;
import Z.k;
import androidx.compose.foundation.layout.X0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.notice.B;
import net.daum.android.cafe.v5.presentation.screen.composable.common.o0;

public final class i implements q {
    public final int b;
    public final B c;
    public final a d;

    public i(B b0, a a0, int v) {
        this.b = v;
        this.c = b0;
        this.d = a0;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        if(this.b != 0) {
            A.checkNotNullParameter(((X0)object0), "$this$CafeNavigationBar");
            if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                ((s)(((o)object1))).skipToGroupEnd();
                return L.INSTANCE;
            }
            B b0 = this.c;
            if(b0.isEditMode()) {
                ((s)(((o)object1))).startReplaceGroup(0x4CA4C543);
            }
            else {
                ((s)(((o)object1))).startReplaceGroup(0x4CB77A09);
                o0.CafeNavigationIconButton-sTxsimY(null, g.painterResource(S0.ic_nav_44_delete, ((s)(((o)object1))), 0), k.stringResource(Z0.edit, ((s)(((o)object1))), 0), b0.getEditEnabled(), 0L, 0L, 0L, false, this.d, ((s)(((o)object1))), 0, 0xF1);
            }
            ((s)(((o)object1))).endReplaceGroup();
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((X0)object0), "$this$CafeNavigationBar");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        if(this.c.isEditMode()) {
            ((s)(((o)object1))).startReplaceGroup(0x4C224753);
            o0.CafeNavigationIconButton-sTxsimY(null, g.painterResource(S0.ic_nav_44_arrow_left, ((s)(((o)object1))), 0), k.stringResource(Z0.cancel, ((s)(((o)object1))), 0), false, 0L, 0L, 0L, false, this.d, ((s)(((o)object1))), 0, 0xF9);
        }
        else {
            ((s)(((o)object1))).startReplaceGroup(0x4C14DC42);
        }
        ((s)(((o)object1))).endReplaceGroup();
        return L.INSTANCE;
    }
}

