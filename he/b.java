package he;

import android.annotation.SuppressLint;
import android.net.ssl.SSLSockets;
import ge.s;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.A;

public final class b implements v {
    public static final a Companion;

    static {
        b.Companion = new a(null);
    }

    public b() {
        super();
    }

    @Override  // he.v
    @SuppressLint({"NewApi"})
    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        A.checkNotNullParameter(list0, "protocols");
        try {
            com.kakao.adfit.n.A.u(sSLSocket0);
            SSLParameters sSLParameters0 = sSLSocket0.getSSLParameters();
            sSLParameters0.setApplicationProtocols(((String[])s.Companion.alpnProtocolNames(list0).toArray(new String[0])));
            sSLSocket0.setSSLParameters(sSLParameters0);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            throw new IOException("Android internal error", illegalArgumentException0);
        }
    }

    @Override  // he.v
    @SuppressLint({"NewApi"})
    public String getSelectedProtocol(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        String s = sSLSocket0.getApplicationProtocol();
        return (s == null ? true : A.areEqual(s, "")) ? null : s;
    }

    @Override  // he.v
    public boolean isSupported() {
        return b.Companion.isSupported();
    }

    @Override  // he.v
    public boolean matchesSocket(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        return SSLSockets.isSupportedSocket(sSLSocket0);
    }

    @Override  // he.v
    public boolean matchesSocketFactory(SSLSocketFactory sSLSocketFactory0) {
        return u.matchesSocketFactory(this, sSLSocketFactory0);
    }

    @Override  // he.v
    public X509TrustManager trustManager(SSLSocketFactory sSLSocketFactory0) {
        return u.trustManager(this, sSLSocketFactory0);
    }
}

