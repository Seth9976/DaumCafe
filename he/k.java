package he;

import ge.g;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.A;

public final class k implements s {
    @Override  // he.s
    public v create(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        return new m();
    }

    @Override  // he.s
    public boolean matchesSocket(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        g.Companion.isSupported();
        return false;
    }
}

