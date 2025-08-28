package he;

import Zd.c;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.A;

public final class x extends j {
    public static final w Companion;
    public final Class g;
    public final Class h;

    static {
        x.Companion = new w(null);
    }

    public x(Class class0, Class class1, Class class2) {
        A.checkNotNullParameter(class0, "sslSocketClass");
        A.checkNotNullParameter(class1, "sslSocketFactoryClass");
        A.checkNotNullParameter(class2, "paramClass");
        super(class0);
        this.g = class1;
        this.h = class2;
    }

    @Override  // he.j
    public boolean matchesSocketFactory(SSLSocketFactory sSLSocketFactory0) {
        A.checkNotNullParameter(sSLSocketFactory0, "sslSocketFactory");
        return this.g.isInstance(sSLSocketFactory0);
    }

    @Override  // he.j
    public X509TrustManager trustManager(SSLSocketFactory sSLSocketFactory0) {
        A.checkNotNullParameter(sSLSocketFactory0, "sslSocketFactory");
        Object object0 = c.readFieldOrNull(sSLSocketFactory0, this.h, "sslParameters");
        A.checkNotNull(object0);
        X509TrustManager x509TrustManager0 = (X509TrustManager)c.readFieldOrNull(object0, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager0 == null ? ((X509TrustManager)c.readFieldOrNull(object0, X509TrustManager.class, "trustManager")) : x509TrustManager0;
    }
}

