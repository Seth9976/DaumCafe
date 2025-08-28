package okhttp3.internal.connection;

import java.net.Socket;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okhttp3.I0;

public final class k {
    public k(s s0) {
        super();
    }

    public final n newTestConnection(q q0, I0 i00, Socket socket0, long v) {
        A.checkNotNullParameter(q0, "connectionPool");
        A.checkNotNullParameter(i00, "route");
        A.checkNotNullParameter(socket0, "socket");
        n n0 = new n(q0, i00);
        n.access$setSocket$p(n0, socket0);
        n0.setIdleAtNs$okhttp(v);
        return n0;
    }
}

