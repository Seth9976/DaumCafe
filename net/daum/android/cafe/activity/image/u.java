package net.daum.android.cafe.activity.image;

import U7.a;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.k;
import androidx.compose.foundation.lazy.o;
import androidx.compose.foundation.lazy.p;
import androidx.compose.runtime.A0;
import kotlin.L;
import kotlin.collections.s0;

public final class u implements a {
    public final int b;
    public final int c;
    public final Object d;

    public u(A0 a00, int v) {
        this.b = 1;
        super();
        this.c = v;
        this.d = a00;
    }

    public u(Object object0, int v, int v1) {
        this.b = v1;
        this.d = object0;
        this.c = v;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                ((w)this.d).c.invoke(this.c);
                return L.INSTANCE;
            }
            case 1: {
                ((A0)this.d).setIntValue(this.c);
                return L.INSTANCE;
            }
            default: {
                k k0 = (k)s0.lastOrNull(((o)((LazyListState)this.d).getLayoutInfo()).getVisibleItemsInfo());
                return Boolean.valueOf(k0 != null && ((p)k0).getIndex() == ((o)((LazyListState)this.d).getLayoutInfo()).getTotalItemsCount() - this.c);
            }
        }
    }
}

