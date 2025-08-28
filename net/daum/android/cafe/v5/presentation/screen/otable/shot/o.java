package net.daum.android.cafe.v5.presentation.screen.otable.shot;

import U7.a;
import U7.l;
import U7.q;
import androidx.compose.foundation.layout.X0;
import androidx.compose.runtime.s;
import androidx.compose.ui.text.input.Y;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.v5.presentation.model.Shots;
import net.daum.android.cafe.v5.presentation.screen.composable.common.D;
import net.daum.android.cafe.v5.presentation.screen.composable.common.y;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.j;

public final class o implements q {
    public final Y b;
    public final Shots c;
    public final int d;
    public final l e;

    public o(Y y0, Shots shots0, int v, l l0) {
        super();
        this.b = y0;
        this.c = shots0;
        this.d = v;
        this.e = l0;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        A.checkNotNullParameter(((X0)object0), "$this$OcafeInputTextLayout");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((androidx.compose.runtime.o)object1))).getSkipping()) {
            ((s)(((androidx.compose.runtime.o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        y y0 = new y(S0.ico_50_plus_circle_r, S0.ico_50_plus_circle_g);
        Y y1 = this.b;
        boolean z = y1.getText().length() > 0 && this.c.all().size() < this.d;
        l l0 = this.e;
        boolean z1 = ((s)(((androidx.compose.runtime.o)object1))).changed(l0);
        boolean z2 = ((s)(((androidx.compose.runtime.o)object1))).changed(y1);
        Object object3 = ((s)(((androidx.compose.runtime.o)object1))).rememberedValue();
        if((z1 | z2) != 0 || object3 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object3 = new j(1, l0, y1);
            ((s)(((androidx.compose.runtime.o)object1))).updateRememberedValue(object3);
        }
        D.CafeImageButton(null, y0, z, "", ((a)object3), ((s)(((androidx.compose.runtime.o)object1))), 0xC00, 1);
        return L.INSTANCE;
    }
}

