package he;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.A;

public final class t implements v {
    public final s a;
    public v b;

    public t(s s0) {
        A.checkNotNullParameter(s0, "socketAdapterFactory");
        super();
        this.a = s0;
    }

    public final v a(SSLSocket sSLSocket0) {
        __monitor_enter(this);
        try {
            if(this.b == null && this.a.matchesSocket(sSLSocket0)) {
                this.b = this.a.create(sSLSocket0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.b;
    }

    @Override  // he.v
    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        A.checkNotNullParameter(list0, "protocols");
        v v0 = this.a(sSLSocket0);
        if(v0 != null) {
            v0.configureTlsExtensions(sSLSocket0, s, list0);
        }
    }

    @Override  // he.v
    public String getSelectedProtocol(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        v v0 = this.a(sSLSocket0);
        return v0 == null ? null : v0.getSelectedProtocol(sSLSocket0);
    }

    @Override  // he.v
    public boolean isSupported() {
        return true;
    }

    @Override  // he.v
    public boolean matchesSocket(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        return this.a.matchesSocket(sSLSocket0);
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

