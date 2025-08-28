package he;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import ke.e;
import kotlin.jvm.internal.A;

public final class d extends e {
    public static final c Companion;
    public final X509TrustManager a;
    public final X509TrustManagerExtensions b;

    static {
        d.Companion = new c(null);
    }

    public d(X509TrustManager x509TrustManager0, X509TrustManagerExtensions x509TrustManagerExtensions0) {
        A.checkNotNullParameter(x509TrustManager0, "trustManager");
        A.checkNotNullParameter(x509TrustManagerExtensions0, "x509TrustManagerExtensions");
        super();
        this.a = x509TrustManager0;
        this.b = x509TrustManagerExtensions0;
    }

    @Override  // ke.e
    public List clean(List list0, String s) {
        A.checkNotNullParameter(list0, "chain");
        A.checkNotNullParameter(s, "hostname");
        X509Certificate[] arr_x509Certificate = (X509Certificate[])list0.toArray(new X509Certificate[0]);
        try {
            List list1 = this.b.checkServerTrusted(arr_x509Certificate, "RSA", s);
            A.checkNotNullExpressionValue(list1, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return list1;
        }
        catch(CertificateException certificateException0) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException0 = new SSLPeerUnverifiedException(certificateException0.getMessage());
            sSLPeerUnverifiedException0.initCause(certificateException0);
            throw sSLPeerUnverifiedException0;
        }
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof d && ((d)object0).a == this.a;
    }

    @Override
    public int hashCode() {
        return System.identityHashCode(this.a);
    }
}

