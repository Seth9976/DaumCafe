package he;

import android.net.http.X509TrustManagerExtensions;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c {
    public c(s s0) {
        super();
    }

    public final d buildIfSupported(X509TrustManager x509TrustManager0) {
        X509TrustManagerExtensions x509TrustManagerExtensions0;
        A.checkNotNullParameter(x509TrustManager0, "trustManager");
        try {
            x509TrustManagerExtensions0 = null;
            x509TrustManagerExtensions0 = new X509TrustManagerExtensions(x509TrustManager0);
        }
        catch(IllegalArgumentException unused_ex) {
        }
        return x509TrustManagerExtensions0 == null ? null : new d(x509TrustManager0, x509TrustManagerExtensions0);
    }
}

