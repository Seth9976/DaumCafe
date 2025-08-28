package he;

import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.A;

public abstract class u {
    public static boolean matchesSocketFactory(v v0, SSLSocketFactory sSLSocketFactory0) {
        A.checkNotNullParameter(sSLSocketFactory0, "sslSocketFactory");
        return false;
    }

    public static X509TrustManager trustManager(v v0, SSLSocketFactory sSLSocketFactory0) {
        A.checkNotNullParameter(sSLSocketFactory0, "sslSocketFactory");
        return null;
    }
}

