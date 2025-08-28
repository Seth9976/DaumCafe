package androidx.room.util;

import B1.b;
import C1.d;
import androidx.room.driver.a;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class s {
    public s(kotlin.jvm.internal.s s0) {
        super();
    }

    public final w read(b b0, String s) {
        A.checkNotNullParameter(b0, "connection");
        A.checkNotNullParameter(s, "tableName");
        return o.readTableInfo(b0, s);
    }

    @f
    public final w read(d d0, String s) {
        A.checkNotNullParameter(d0, "database");
        A.checkNotNullParameter(s, "tableName");
        return this.read(new a(d0), s);
    }
}

