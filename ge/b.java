package ge;

import android.annotation.SuppressLint;
import android.os.Build.VERSION;
import android.security.NetworkSecurityPolicy;
import he.d;
import he.j;
import he.m;
import he.r;
import he.t;
import he.v;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import ke.e;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class b extends s {
    public static final a Companion;
    public final ArrayList c;
    public static final boolean d;

    static {
        b.Companion = new a(null);
        b.d = s.Companion.isAndroid() && Build.VERSION.SDK_INT >= 29;
    }

    public b() {
        super();
        Iterable iterable0 = h0.listOfNotNull(new v[]{he.b.Companion.buildIfSupported(), new t(j.Companion.getPlayProviderFactory()), new t(r.Companion.getFactory()), new t(m.Companion.getFactory())});
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((v)object0).isSupported()) {
                arrayList0.add(object0);
            }
        }
        this.c = arrayList0;
    }

    public static final boolean access$isSupported$cp() {
        return b.d;
    }

    @Override  // ge.s
    public e buildCertificateChainCleaner(X509TrustManager x509TrustManager0) {
        A.checkNotNullParameter(x509TrustManager0, "trustManager");
        e e0 = d.Companion.buildIfSupported(x509TrustManager0);
        return e0 == null ? super.buildCertificateChainCleaner(x509TrustManager0) : e0;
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
    @SuppressLint({"NewApi"})
    public boolean isCleartextTrafficPermitted(String s) {
        A.checkNotNullParameter(s, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(s);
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

