package he;

import androidx.compose.animation.j0;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class h implements s {
    public final String a;

    public h(String s) {
        super();
        this.a = s;
    }

    @Override  // he.s
    public v create(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        Class class0 = sSLSocket0.getClass();
        return i.access$build(j.Companion, class0);
    }

    @Override  // he.s
    public boolean matchesSocket(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        String s = sSLSocket0.getClass().getName();
        A.checkNotNullExpressionValue(s, "sslSocket.javaClass.name");
        return N.startsWith$default(s, j0.q(new StringBuilder(), this.a, '.'), false, 2, null);
    }
}

