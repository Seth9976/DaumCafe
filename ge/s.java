package ge;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import ke.b;
import ke.c;
import ke.e;
import ke.g;
import kotlin.jvm.internal.A;
import okhttp3.t0;

public class s {
    public static final r Companion = null;
    public static final int INFO = 4;
    public static final int WARN = 5;
    public static volatile s a;
    public static final Logger b;

    static {
        r r0 = new r(null);
        s.Companion = r0;
        s.a = r.access$findPlatform(r0);
        s.b = Logger.getLogger(t0.class.getName());
    }

    public s() {
        super();
    }

    public void afterHandshake(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
    }

    public e buildCertificateChainCleaner(X509TrustManager x509TrustManager0) {
        A.checkNotNullParameter(x509TrustManager0, "trustManager");
        return new b(this.buildTrustRootIndex(x509TrustManager0));
    }

    public g buildTrustRootIndex(X509TrustManager x509TrustManager0) {
        A.checkNotNullParameter(x509TrustManager0, "trustManager");
        X509Certificate[] arr_x509Certificate = x509TrustManager0.getAcceptedIssuers();
        A.checkNotNullExpressionValue(arr_x509Certificate, "trustManager.acceptedIssuers");
        return new c(((X509Certificate[])Arrays.copyOf(arr_x509Certificate, arr_x509Certificate.length)));
    }

    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        A.checkNotNullParameter(list0, "protocols");
    }

    public void connectSocket(Socket socket0, InetSocketAddress inetSocketAddress0, int v) {
        A.checkNotNullParameter(socket0, "socket");
        A.checkNotNullParameter(inetSocketAddress0, "address");
        socket0.connect(inetSocketAddress0, v);
    }

    public static final s get() {
        return s.Companion.get();
    }

    public final String getPrefix() {
        return "OkHttp";
    }

    public String getSelectedProtocol(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        return null;
    }

    public Object getStackTraceForCloseable(String s) {
        A.checkNotNullParameter(s, "closer");
        return s.b.isLoggable(Level.FINE) ? new Throwable(s) : null;
    }

    public boolean isCleartextTrafficPermitted(String s) {
        A.checkNotNullParameter(s, "hostname");
        return true;
    }

    public void log(String s, int v, Throwable throwable0) {
        A.checkNotNullParameter(s, "message");
        s.b.log((v == 5 ? Level.WARNING : Level.INFO), s, throwable0);
    }

    public static void log$default(s s0, String s1, int v, Throwable throwable0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
        if((v1 & 2) != 0) {
            v = 4;
        }
        if((v1 & 4) != 0) {
            throwable0 = null;
        }
        s0.log(s1, v, throwable0);
    }

    public void logCloseableLeak(String s, Object object0) {
        A.checkNotNullParameter(s, "message");
        if(object0 == null) {
            s = s + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        this.log(s, 5, ((Throwable)object0));
    }

    public SSLContext newSSLContext() {
        SSLContext sSLContext0 = SSLContext.getInstance("TLS");
        A.checkNotNullExpressionValue(sSLContext0, "getInstance(\"TLS\")");
        return sSLContext0;
    }

    public SSLSocketFactory newSslSocketFactory(X509TrustManager x509TrustManager0) {
        A.checkNotNullParameter(x509TrustManager0, "trustManager");
        try {
            SSLContext sSLContext0 = this.newSSLContext();
            sSLContext0.init(null, new TrustManager[]{x509TrustManager0}, null);
            SSLSocketFactory sSLSocketFactory0 = sSLContext0.getSocketFactory();
            A.checkNotNullExpressionValue(sSLSocketFactory0, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return sSLSocketFactory0;
        }
        catch(GeneralSecurityException generalSecurityException0) {
            throw new AssertionError("No System TLS: " + generalSecurityException0, generalSecurityException0);
        }
    }

    public X509TrustManager platformTrustManager() {
        TrustManagerFactory trustManagerFactory0 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory0.init(null);
        TrustManager[] arr_trustManager = trustManagerFactory0.getTrustManagers();
        A.checkNotNull(arr_trustManager);
        if(arr_trustManager.length == 1) {
            TrustManager trustManager0 = arr_trustManager[0];
            if(trustManager0 instanceof X509TrustManager) {
                A.checkNotNull(trustManager0, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager)trustManager0;
            }
        }
        String s = Arrays.toString(arr_trustManager);
        A.checkNotNullExpressionValue(s, "toString(this)");
        throw new IllegalStateException(("Unexpected default trust managers: " + s).toString());
    }

    @Override
    public String toString() {
        String s = this.getClass().getSimpleName();
        A.checkNotNullExpressionValue(s, "javaClass.simpleName");
        return s;
    }

    public X509TrustManager trustManager(SSLSocketFactory sSLSocketFactory0) {
        A.checkNotNullParameter(sSLSocketFactory0, "sslSocketFactory");
        try {
            Class class0 = Class.forName("sun.security.ssl.SSLContextImpl");
            A.checkNotNullExpressionValue(class0, "sslContextClass");
            Object object0 = Zd.c.readFieldOrNull(sSLSocketFactory0, class0, "context");
            return object0 == null ? null : ((X509TrustManager)Zd.c.readFieldOrNull(object0, X509TrustManager.class, "trustManager"));
        }
        catch(ClassNotFoundException runtimeException0) {
            if(!A.areEqual(runtimeException0.getClass().getName(), "java.lang.reflect.InaccessibleObjectException")) {
                throw runtimeException0;
            }
        }
        catch(RuntimeException unused_ex) {
        }
        return null;
    }
}

