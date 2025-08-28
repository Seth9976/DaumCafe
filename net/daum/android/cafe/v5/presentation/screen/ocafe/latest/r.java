package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import Mc.g;
import Tc.n;
import U7.a;
import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class r implements l {
    public final int b;
    public final Object c;

    public r(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((h)object0), "$this$setState");
                n n0 = ((h)object0).getLatestPostItems();
                return h.copy$default(((h)object0), null, ((n)n0.update(new w(n0, ((g)object1), ((g)object1)))), 1, null);
            }
            case 1: {
                A.checkNotNullParameter(((h)object0), "$this$setState");
                return h.copy$default(((h)object0), null, ((n)((h)object0).getLatestPostItems().removeAll(((List)object1))), 1, null);
            }
            default: {
                Integer integer0 = (Integer)object0;
                ((a)object1).invoke();
                return L.INSTANCE;
            }
        }
    }
}

