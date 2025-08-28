package net.daum.android.cafe.v5.presentation.base;

import U7.p;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import ud.i;

public final class c implements p {
    public final int b;
    public final d c;
    public final Object d;
    public final int e;

    public c(d d0, Object object0, int v, int v1) {
        this.b = v1;
        this.c = d0;
        this.d = object0;
        this.e = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                ((s)(((o)object0))).skipToGroupEnd();
                return L.INSTANCE;
            }
            this.c.ComposeView(this.d, this.e, ((o)object0), 0);
            return L.INSTANCE;
        }
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        i.CafeTheme(false, false, b.rememberComposableLambda(0x67ED8C8B, true, new c(this.c, this.d, this.e, 1), ((o)object0), 54), ((o)object0), 0x180, 3);
        return L.INSTANCE;
    }
}

