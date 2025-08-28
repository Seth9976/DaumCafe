package okhttp3.internal.connection;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okhttp3.B;

public final class o {
    public o(s s0) {
        super();
    }

    public final q get(B b0) {
        A.checkNotNullParameter(b0, "connectionPool");
        return b0.getDelegate$okhttp();
    }
}

