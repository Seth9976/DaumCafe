package net.daum.android.cafe.v5.presentation.base;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;

public final class m implements p {
    public final n b;

    public m(n n0) {
        super();
        this.b = n0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        this.b.ComposeView(((o)object0), 0);
        return L.INSTANCE;
    }
}

