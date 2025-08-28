package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.q;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;

public final class p implements U7.p {
    public final int b;
    public final q c;

    public p(q q0, int v) {
        this.b = v;
        this.c = q0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        int v = (int)(((Integer)object1));
        if(this.b != 0) {
            if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                ((s)(((o)object0))).skipToGroupEnd();
                return L.INSTANCE;
            }
            w.b(null, this.c, ((o)object0), 0, 1);
            return L.INSTANCE;
        }
        if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        w.b(PaddingKt.PaddingValues-0680j_4(0.0f), this.c, ((o)object0), 6, 0);
        return L.INSTANCE;
    }
}

