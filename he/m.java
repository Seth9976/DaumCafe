package he;

import ge.g;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.A;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

public final class m implements v {
    public static final l Companion;
    public static final k a;

    static {
        m.Companion = new l(null);
        m.a = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public m() {
        super();
    }

    public static final s access$getFactory$cp() {
        return m.a;
    }

    @Override  // he.v
    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        A.checkNotNullParameter(list0, "protocols");
        if(this.matchesSocket(sSLSocket0)) {
            BCSSLParameters bCSSLParameters0 = ((BCSSLSocket)sSLSocket0).getParameters();
            bCSSLParameters0.setApplicationProtocols(((String[])ge.s.Companion.alpnProtocolNames(list0).toArray(new String[0])));
            ((BCSSLSocket)sSLSocket0).setParameters(bCSSLParameters0);
        }
    }

    @Override  // he.v
    public String getSelectedProtocol(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        String s = ((BCSSLSocket)sSLSocket0).getApplicationProtocol();
        return (s == null ? true : A.areEqual(s, "")) ? null : s;
    }

    @Override  // he.v
    public boolean isSupported() {
        return g.Companion.isSupported();
    }

    @Override  // he.v
    public boolean matchesSocket(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        return false;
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

