package ge;

import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.A;
import kotlin.text.M;

public final class o extends s {
    public static final n Companion;
    public static final boolean c;

    static {
        o.Companion = new n(null);
        String s = System.getProperty("java.specification.version");
        Integer integer0 = s == null ? null : M.toIntOrNull(s);
        boolean z = false;
        if(integer0 == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", null);
                z = true;
            }
            catch(NoSuchMethodException unused_ex) {
            }
        }
        else if(((int)integer0) >= 9) {
            z = true;
            o.c = z;
            return;
        }
        o.c = z;
    }

    public o() {
        super();
    }

    public static final boolean access$isAvailable$cp() {
        return o.c;
    }

    @Override  // ge.s
    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        A.checkNotNullParameter(list0, "protocols");
        SSLParameters sSLParameters0 = sSLSocket0.getSSLParameters();
        sSLParameters0.setApplicationProtocols(((String[])s.Companion.alpnProtocolNames(list0).toArray(new String[0])));
        sSLSocket0.setSSLParameters(sSLParameters0);
    }

    @Override  // ge.s
    public String getSelectedProtocol(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        try {
            String s = sSLSocket0.getApplicationProtocol();
            return (s == null ? true : A.areEqual(s, "")) ? null : s;
        }
        catch(UnsupportedOperationException unused_ex) {
            return null;
        }
    }

    @Override  // ge.s
    public X509TrustManager trustManager(SSLSocketFactory sSLSocketFactory0) {
        A.checkNotNullParameter(sSLSocketFactory0, "sslSocketFactory");
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }
}

