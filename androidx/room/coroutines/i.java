package androidx.room.coroutines;

import B1.c;
import kotlin.jvm.internal.A;

public abstract class i {
    public static final g newConnectionPool(c c0, String s, int v, int v1) {
        A.checkNotNullParameter(c0, "driver");
        A.checkNotNullParameter(s, "fileName");
        return new ConnectionPoolImpl(c0, s, v, v1);
    }

    public static final g newSingleConnectionPool(c c0, String s) {
        A.checkNotNullParameter(c0, "driver");
        A.checkNotNullParameter(s, "fileName");
        return new ConnectionPoolImpl(c0, s);
    }
}

