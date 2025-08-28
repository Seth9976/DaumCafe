package net.daum.android.cafe.favorite;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;

public final class t implements l {
    public final int b;
    public final v c;

    public t(v v0, int v1) {
        this.b = v1;
        this.c = v0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((RequestResult)object0), "it");
                this.c.a();
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((RequestResult)object0), "it");
                this.c.a();
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((RequestResult)object0), "it");
                this.c.a();
                return L.INSTANCE;
            }
        }
    }
}

