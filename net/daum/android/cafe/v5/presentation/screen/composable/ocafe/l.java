package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import U7.p;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.text.M;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.k0;
import g0.F;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class l implements p {
    public final String b;
    public final String c;

    public l(String s, String s1) {
        super();
        this.b = s;
        this.c = s1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 3) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        k0 k00 = k0.copy-p1EtxEg$default(((k0)((s)o0).consume(TextKt.getLocalTextStyle())), 0L, F.getSp(13), (A.areEqual(this.b, this.c) ? T.Companion.getBold() : null), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, new M(false), null, 0, 0, null, 0xF7FFF9, null);
        TextKt.Text--4IGK_g(this.b, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((s)o0), 0, 0, 0xFFFE);
    }
}

