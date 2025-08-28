package ge;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import ke.g;
import kotlin.jvm.internal.A;

public final class d implements g {
    public final X509TrustManager a;
    public final Method b;

    public d(X509TrustManager x509TrustManager0, Method method0) {
        A.checkNotNullParameter(x509TrustManager0, "trustManager");
        A.checkNotNullParameter(method0, "findByIssuerAndSignatureMethod");
        super();
        this.a = x509TrustManager0;
        this.b = method0;
    }

    public final d copy(X509TrustManager x509TrustManager0, Method method0) {
        A.checkNotNullParameter(x509TrustManager0, "trustManager");
        A.checkNotNullParameter(method0, "findByIssuerAndSignatureMethod");
        return new d(x509TrustManager0, method0);
    }

    public static d copy$default(d d0, X509TrustManager x509TrustManager0, Method method0, int v, Object object0) {
        if((v & 1) != 0) {
            x509TrustManager0 = d0.a;
        }
        if((v & 2) != 0) {
            method0 = d0.b;
        }
        return d0.copy(x509TrustManager0, method0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        return A.areEqual(this.a, ((d)object0).a) ? A.areEqual(this.b, ((d)object0).b) : false;
    }

    @Override  // ke.g
    public X509Certificate findByIssuerAndSignature(X509Certificate x509Certificate0) {
        X509Certificate x509Certificate1;
        A.checkNotNullParameter(x509Certificate0, "cert");
        try {
            Object object0 = this.b.invoke(this.a, x509Certificate0);
            A.checkNotNull(object0, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
            x509Certificate1 = null;
            return ((TrustAnchor)object0).getTrustedCert();
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new AssertionError("unable to get issues and signature", illegalAccessException0);
        }
        catch(InvocationTargetException unused_ex) {
            return x509Certificate1;
        }
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.a + ", findByIssuerAndSignatureMethod=" + this.b + ')';
    }
}

