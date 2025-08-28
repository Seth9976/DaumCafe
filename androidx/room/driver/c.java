package androidx.room.driver;

import B1.b;
import C1.k;
import kotlin.jvm.internal.A;

public final class c implements B1.c {
    public final k a;

    public c(k k0) {
        A.checkNotNullParameter(k0, "openHelper");
        super();
        this.a = k0;
    }

    public final k getOpenHelper() {
        return this.a;
    }

    @Override  // B1.c
    public b open(String s) {
        return this.open(s);
    }

    public a open(String s) {
        A.checkNotNullParameter(s, "fileName");
        return new a(this.a.getWritableDatabase());
    }
}

