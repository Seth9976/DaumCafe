package androidx.room.support;

import C1.i;
import C1.j;
import C1.k;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.A;

public final class n implements j {
    public final String b;
    public final File c;
    public final Callable d;
    public final j e;

    public n(String s, File file0, Callable callable0, j j0) {
        A.checkNotNullParameter(j0, "delegate");
        super();
        this.b = s;
        this.c = file0;
        this.d = callable0;
        this.e = j0;
    }

    @Override  // C1.j
    public k create(i i0) {
        A.checkNotNullParameter(i0, "configuration");
        k k0 = this.e.create(i0);
        return new m(i0.context, this.b, this.c, this.d, i0.callback.version, k0);
    }
}

