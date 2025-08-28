package od;

import G9.h;
import U7.l;
import U7.q;
import Z.g;
import Z.k;
import androidx.compose.foundation.layout.X0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.painter.Painter;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.E0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.w;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.z;

public final class a implements q {
    public final boolean b;
    public final l c;
    public final int d;
    public final boolean e;
    public final boolean f;

    public a(boolean z, l l0, int v, boolean z1, boolean z2) {
        super();
        this.b = z;
        this.c = l0;
        this.d = v;
        this.e = z1;
        this.f = z2;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        int v = (int)(((Integer)object2));
        A.checkNotNullParameter(((X0)object0), "$this$CafeBottomTabBar");
        if((v & 6) == 0) {
            v |= (((s)(((o)object1))).changed(((X0)object0)) ? 4 : 2);
        }
        if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        String s = k.stringResource(Z0.TabBar_button_write_comment, ((o)object1), 0);
        l l0 = this.c;
        boolean z = ((s)(((o)object1))).changed(l0);
        Object object3 = ((s)(((o)object1))).rememberedValue();
        if(z || object3 == o.Companion.getEmpty()) {
            object3 = new z(l0, 9);
            ((s)(((o)object1))).updateRememberedValue(object3);
        }
        w.CafeBottomTextButton(((X0)object0), null, s, this.b, null, null, null, ((U7.a)object3), ((s)(((o)object1))), v & 14, 57);
        boolean z1 = ((s)(((o)object1))).changed(l0);
        Object object4 = ((s)(((o)object1))).rememberedValue();
        if(z1 || object4 == o.Companion.getEmpty()) {
            object4 = new z(l0, 10);
            ((s)(((o)object1))).updateRememberedValue(object4);
        }
        E0.CafeSubTabBarCommentButton(((X0)object0), this.d, false, ((U7.a)object4), ((s)(((o)object1))), v & 14, 2);
        boolean z2 = this.e;
        Painter painter0 = g.painterResource((z2 ? S0.ic_nav_44_share : S0.ic_nav_44_link), ((s)(((o)object1))), 0);
        String s1 = k.stringResource(Z0.acc_share, ((s)(((o)object1))), 0);
        boolean z3 = ((s)(((o)object1))).changed(l0);
        boolean z4 = ((s)(((o)object1))).changed(z2);
        Object object5 = ((s)(((o)object1))).rememberedValue();
        if((z3 | z4) != 0 || object5 == o.Companion.getEmpty()) {
            object5 = new h(l0, z2, 3);
            ((s)(((o)object1))).updateRememberedValue(object5);
        }
        w.CafeBottomIconButton-nBX6wN0(null, painter0, false, s1, 0L, 0L, ((U7.a)object5), ((s)(((o)object1))), 0, 53);
        boolean z5 = ((s)(((o)object1))).changed(l0);
        Object object6 = ((s)(((o)object1))).rememberedValue();
        if(z5 || object6 == o.Companion.getEmpty()) {
            object6 = new z(l0, 3);
            ((s)(((o)object1))).updateRememberedValue(object6);
        }
        E0.CafeSubTabBarMoreButton(this.f, ((U7.a)object6), ((s)(((o)object1))), 0, 0);
        return L.INSTANCE;
    }
}

