package ge;

import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.A;
import org.conscrypt.Conscrypt;

public final class j extends s {
    public static final h Companion;
    public final Provider c;
    public static final boolean d;

    static {
        h h0 = new h(null);
        j.Companion = h0;
        boolean z = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, h0.getClass().getClassLoader());
            if(Conscrypt.isAvailable() && h0.atLeastVersion(2, 1, 0)) {
                z = true;
            }
        }
        catch(NoClassDefFoundError | ClassNotFoundException unused_ex) {
        }
        j.d = z;
    }

    public j() {
        super();
        Provider provider0 = Conscrypt.newProvider();
        A.checkNotNullExpressionValue(provider0, "newProvider()");
        this.c = provider0;
    }

    public j(kotlin.jvm.internal.s s0) {
        this();
    }

    public static final boolean access$isSupported$cp() {
        return j.d;
    }

    @Override  // ge.s
    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        A.checkNotNullParameter(list0, "protocols");
        if(Conscrypt.isConscrypt(sSLSocket0)) {
            Conscrypt.setUseSessionTickets(sSLSocket0, true);
            Conscrypt.setApplicationProtocols(sSLSocket0, ((String[])s.Companion.alpnProtocolNames(list0).toArray(new String[0])));
            return;
        }
        super.configureTlsExtensions(sSLSocket0, s, list0);
    }

    @Override  // ge.s
    public String getSelectedProtocol(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket0) ? Conscrypt.getApplicationProtocol(sSLSocket0) : super.getSelectedProtocol(sSLSocket0);
    }

    @Override  // ge.s
    public SSLContext newSSLContext() {
        SSLContext sSLContext0 = SSLContext.getInstance("TLS", this.c);
        A.checkNotNullExpressionValue(sSLContext0, "getInstance(\"TLS\", provider)");
        return sSLContext0;
    }

    @Override  // ge.s
    public SSLSocketFactory newSslSocketFactory(X509TrustManager x509TrustManager0) {
        A.checkNotNullParameter(x509TrustManager0, "trustManager");
        SSLContext sSLContext0 = this.newSSLContext();
        sSLContext0.init(null, new TrustManager[]{x509TrustManager0}, null);
        SSLSocketFactory sSLSocketFactory0 = sSLContext0.getSocketFactory();
        A.checkNotNullExpressionValue(sSLSocketFactory0, "newSSLContext().apply {\n…null)\n    }.socketFactory");
        return sSLSocketFactory0;
    }

    @Override  // ge.s
    public X509TrustManager platformTrustManager() {
        TrustManagerFactory trustManagerFactory0 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory0.init(null);
        TrustManager[] arr_trustManager = trustManagerFactory0.getTrustManagers();
        A.checkNotNull(arr_trustManager);
        if(arr_trustManager.length == 1) {
            TrustManager trustManager0 = arr_trustManager[0];
            if(trustManager0 instanceof X509TrustManager) {
                A.checkNotNull(trustManager0, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                Conscrypt.setHostnameVerifier(((X509TrustManager)trustManager0), i.INSTANCE);
                return (X509TrustManager)trustManager0;
            }
        }
        String s = Arrays.toString(arr_trustManager);
        A.checkNotNullExpressionValue(s, "toString(this)");
        throw new IllegalStateException(("Unexpected default trust managers: " + s).toString());
    }

    @Override  // ge.s
    public X509TrustManager trustManager(SSLSocketFactory sSLSocketFactory0) {
        A.checkNotNullParameter(sSLSocketFactory0, "sslSocketFactory");
        return null;
    }
}

