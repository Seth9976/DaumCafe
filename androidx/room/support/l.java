package androidx.room.support;

import C1.d;
import C1.f;
import kotlin.jvm.internal.A;

public final class l extends f {
    public final int a;

    public l(int v, int v1) {
        this.a = v;
        super(v1);
    }

    @Override  // C1.f
    public void onCreate(d d0) {
        A.checkNotNullParameter(d0, "db");
    }

    @Override  // C1.f
    public void onOpen(d d0) {
        A.checkNotNullParameter(d0, "db");
        int v = this.a;
        if(v < 1) {
            d0.setVersion(v);
        }
    }

    @Override  // C1.f
    public void onUpgrade(d d0, int v, int v1) {
        A.checkNotNullParameter(d0, "db");
    }
}

