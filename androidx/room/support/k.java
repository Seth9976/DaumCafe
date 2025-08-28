package androidx.room.support;

import C1.i;
import C1.j;
import kotlin.jvm.internal.A;

public final class k implements j {
    public final j b;
    public final AutoCloser c;

    public k(j j0, AutoCloser autoCloser0) {
        A.checkNotNullParameter(j0, "delegate");
        A.checkNotNullParameter(autoCloser0, "autoCloser");
        super();
        this.b = j0;
        this.c = autoCloser0;
    }

    @Override  // C1.j
    public C1.k create(i i0) {
        return this.create(i0);
    }

    public androidx.room.support.j create(i i0) {
        A.checkNotNullParameter(i0, "configuration");
        return new androidx.room.support.j(this.b.create(i0), this.c);
    }
}

