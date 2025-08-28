package he;

import ge.j;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.A;
import org.conscrypt.Conscrypt;

public final class p implements s {
    @Override  // he.s
    public v create(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        return new r();
    }

    @Override  // he.s
    public boolean matchesSocket(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        return j.Companion.isSupported() && Conscrypt.isConscrypt(sSLSocket0);
    }
}

