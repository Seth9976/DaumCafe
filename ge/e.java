package ge;

import android.os.Build.VERSION;
import android.security.NetworkSecurityPolicy;
import he.d;
import he.j;
import he.m;
import he.o;
import he.r;
import he.t;
import he.v;
import he.w;
import he.x;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import ke.g;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class e extends s {
    public static final c Companion;
    public final ArrayList c;
    public final o d;
    public static final boolean e;

    static {
        e.Companion = new c(null);
        e.e = s.Companion.isAndroid() && Build.VERSION.SDK_INT < 30;
    }

    public e() {
        super();
        Iterable iterable0 = h0.listOfNotNull(new v[]{w.buildIfSupported$default(x.Companion, null, 1, null), new t(j.Companion.getPlayProviderFactory()), new t(r.Companion.getFactory()), new t(m.Companion.getFactory())});
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((v)object0).isSupported()) {
                arrayList0.add(object0);
            }
        }
        this.c = arrayList0;
        this.d = o.Companion.get();
    }

    public static final boolean access$isSupported$cp() {
        return e.e;
    }

    @Override  // ge.s
    public ke.e buildCertificateChainCleaner(X509TrustManager x509TrustManager0) {
        A.checkNotNullParameter(x509TrustManager0, "trustManager");
        ke.e e0 = d.Companion.buildIfSupported(x509TrustManager0);
        return e0 == null ? super.buildCertificateChainCleaner(x509TrustManager0) : e0;
    }

    @Override  // ge.s
    public g buildTrustRootIndex(X509TrustManager x509TrustManager0) {
        A.checkNotNullParameter(x509TrustManager0, "trustManager");
        try {
            Method method0 = x509TrustManager0.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            method0.setAccessible(true);
            A.checkNotNullExpressionValue(method0, "method");
            return new ge.d(x509TrustManager0, method0);
        }
        catch(NoSuchMethodException unused_ex) {
            return super.buildTrustRootIndex(x509TrustManager0);
        }
    }

    @Override  // ge.s
    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
        Object object0 = null;
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        A.checkNotNullParameter(list0, "protocols");
        for(Object object1: this.c) {
            if(((v)object1).matchesSocket(sSLSocket0)) {
                object0 = object1;
                break;
            }
        }
        if(((v)object0) != null) {
            ((v)object0).configureTlsExtensions(sSLSocket0, s, list0);
        }
    }

    @Override  // ge.s
    public void connectSocket(Socket socket0, InetSocketAddress inetSocketAddress0, int v) {
        A.checkNotNullParameter(socket0, "socket");
        A.checkNotNullParameter(inetSocketAddress0, "address");
        socket0.connect(inetSocketAddress0, v);
    }

    @Override  // ge.s
    public String getSelectedProtocol(SSLSocket sSLSocket0) {
        A.checkNotNullParameter(sSLSocket0, "sslSocket");
        for(Object object0: this.c) {
            if(((v)object0).matchesSocket(sSLSocket0)) {
                return ((v)object0) == null ? null : ((v)object0).getSelectedProtocol(sSLSocket0);
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    @Override  // ge.s
    public Object getStackTraceForCloseable(String s) {
        A.checkNotNullParameter(s, "closer");
        return this.d.createAndOpen(s);
    }

    @Override  // ge.s
    public boolean isCleartextTrafficPermitted(String s) {
        A.checkNotNullParameter(s, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(s);
    }

    @Override  // ge.s
    public void logCloseableLeak(String s, Object object0) {
        A.checkNotNullParameter(s, "message");
        if(!this.d.warnIfOpen(object0)) {
            s.log$default(this, s, 5, null, 4, null);
        }
    }

    @Override  // ge.s
    public X509TrustManager trustManager(SSLSocketFactory sSLSocketFactory0) {
        A.checkNotNullParameter(sSLSocketFactory0, "sslSocketFactory");
        for(Object object0: this.c) {
            if(((v)object0).matchesSocketFactory(sSLSocketFactory0)) {
                return ((v)object0) == null ? null : ((v)object0).trustManager(sSLSocketFactory0);
            }
            if(false) {
                break;
            }
        }
        return null;
    }
}

