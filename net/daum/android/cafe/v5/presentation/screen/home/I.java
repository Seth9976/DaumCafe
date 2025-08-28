package net.daum.android.cafe.v5.presentation.screen.home;

import U7.p;
import Vc.z0;
import androidx.compose.material3.U2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;

public final class i implements p {
    public final U2 b;

    public i(U2 u20) {
        super();
        this.b = u20;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        z0.HomeTopBar(this.b, ((o)object0), 0);
        return L.INSTANCE;
    }
}

