package he;

import ge.j;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.A;
import org.conscrypt.Conscrypt;

public final class r implements v {
    public static final q Companion;
    public static final p a;

    static {
        r.Companion = new q(null);
        r.a = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public r() {
        super();
    }

    public static final s access$getFactory$cp() {
        return r.a;
    }

    @Override  // he.v
    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        A.checkNotNullParameter(list0, "protocols");
        if(this.matchesSocket(sSLSocket0)) {
            Conscrypt.setUseSessionTickets(sSLSocket0, true);
            Conscrypt.setApplicationProtocols(sSLSocket0, ((String[])ge.s.Companion.alpnProtocolNames(list0).toArray(new String[0])));
        }
    }

    @Override  // he.v
    public String getSelectedProtocol(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        return this.matchesSocket(sSLSocket0) ? Conscrypt.getApplicationProtocol(sSLSocket0) : null;
    }

    @Override  // he.v
    public boolean isSupported() {
        return j.Companion.isSupported();
    }

    @Override  // he.v
    public boolean matchesSocket(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket0);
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

