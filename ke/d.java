package ke;

import java.security.cert.X509Certificate;
import java.util.Arrays;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d {
    public d(s s0) {
        super();
    }

    public final e get(X509TrustManager x509TrustManager0) {
        A.checkNotNullParameter(x509TrustManager0, "trustManager");
        return ge.s.Companion.get().buildCertificateChainCleaner(x509TrustManager0);
    }

    public final e get(X509Certificate[] arr_x509Certificate) {
        A.checkNotNullParameter(arr_x509Certificate, "caCerts");
        return new b(new c(((X509Certificate[])Arrays.copyOf(arr_x509Certificate, arr_x509Certificate.length))));
    }
}

