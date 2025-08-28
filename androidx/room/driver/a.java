package androidx.room.driver;

import B1.b;
import C1.d;
import kotlin.jvm.internal.A;

public final class a implements b {
    public final d b;

    public a(d d0) {
        A.checkNotNullParameter(d0, "db");
        super();
        this.b = d0;
    }

    @Override  // B1.b
    public void close() {
        this.b.close();
    }

    public final d getDb() {
        return this.b;
    }

    @Override  // B1.b
    public B1.d prepare(String s) {
        return this.prepare(s);
    }

    public l prepare(String s) {
        A.checkNotNullParameter(s, "sql");
        return l.Companion.create(this.b, s);
    }
}

