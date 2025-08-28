package okhttp3.internal.connection;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import kotlin.jvm.internal.A;

public final class s {
    public s(kotlin.jvm.internal.s s0) {
        super();
    }

    public final String getSocketHost(InetSocketAddress inetSocketAddress0) {
        A.checkNotNullParameter(inetSocketAddress0, "<this>");
        InetAddress inetAddress0 = inetSocketAddress0.getAddress();
        if(inetAddress0 == null) {
            String s = inetSocketAddress0.getHostName();
            A.checkNotNullExpressionValue(s, "hostName");
            return s;
        }
        String s1 = inetAddress0.getHostAddress();
        A.checkNotNullExpressionValue(s1, "address.hostAddress");
        return s1;
    }
}

