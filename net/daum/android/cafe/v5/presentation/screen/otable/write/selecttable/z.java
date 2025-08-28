package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import U7.a;
import U7.q;
import Z.g;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;

public final class z implements q {
    public final a b;

    public z(a a0) {
        super();
        this.b = a0;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        A.checkNotNullParameter(((X0)object0), "$this$OcafeInputTextLayout");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        t t0 = w.Companion;
        a a0 = this.b;
        boolean z = ((s)(((o)object1))).changed(a0);
        Object object3 = ((s)(((o)object1))).rememberedValue();
        if(z || object3 == o.Companion.getEmpty()) {
            object3 = new n(a0, 1);
            ((s)(((o)object1))).updateRememberedValue(object3);
        }
        w w0 = ClickableKt.clickable-XHw0xAI$default(t0, false, null, null, ((a)object3), 7, null);
        ImageKt.Image(g.painterResource(S0.ic_nav_44_arrow_left, ((s)(((o)object1))), 0), "", w0, null, null, 0.0f, null, ((s)(((o)object1))), 0x30, 120);
        return L.INSTANCE;
    }
}

