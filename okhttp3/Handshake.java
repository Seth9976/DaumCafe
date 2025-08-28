package okhttp3;

import U7.a;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

public final class Handshake {
    public static final Handshake.Companion Companion;
    public final TlsVersion a;
    public final z b;
    public final List c;
    public final l d;

    @f
    public final z -deprecated_cipherSuite() {
        return this.b;
    }

    @f
    public final List -deprecated_localCertificates() {
        return this.c;
    }

    @f
    public final Principal -deprecated_localPrincipal() {
        return this.localPrincipal();
    }

    @f
    public final List -deprecated_peerCertificates() {
        return this.peerCertificates();
    }

    @f
    public final Principal -deprecated_peerPrincipal() {
        return this.peerPrincipal();
    }

    @f
    public final TlsVersion -deprecated_tlsVersion() {
        return this.a;
    }

    static {
        Handshake.Companion = new Handshake.Companion(null);
    }

    public Handshake(TlsVersion tlsVersion0, z z0, List list0, a a0) {
        A.checkNotNullParameter(tlsVersion0, "tlsVersion");
        A.checkNotNullParameter(z0, "cipherSuite");
        A.checkNotNullParameter(list0, "localCertificates");
        A.checkNotNullParameter(a0, "peerCertificatesFn");
        super();
        this.a = tlsVersion0;
        this.b = z0;
        this.c = list0;
        this.d = n.lazy(new a() {
            final a $peerCertificatesFn;

            {
                this.$peerCertificatesFn = a0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                try {
                    return (List)this.$peerCertificatesFn.invoke();
                }
                catch(SSLPeerUnverifiedException unused_ex) {
                    return h0.emptyList();
                }
            }
        });
    }

    public final z cipherSuite() {
        return this.b;
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Handshake && ((Handshake)object0).a == this.a && A.areEqual(((Handshake)object0).b, this.b) && A.areEqual(((Handshake)object0).peerCertificates(), this.peerCertificates()) && A.areEqual(((Handshake)object0).c, this.c);
    }

    public static final Handshake get(SSLSession sSLSession0) {
        return Handshake.Companion.get(sSLSession0);
    }

    public static final Handshake get(TlsVersion tlsVersion0, z z0, List list0, List list1) {
        return Handshake.Companion.get(tlsVersion0, z0, list0, list1);
    }

    @Override
    public int hashCode() {
        int v = this.peerCertificates().hashCode();
        return this.c.hashCode() + (v + (this.b.hashCode() + (this.a.hashCode() + 0x20F) * 0x1F) * 0x1F) * 0x1F;
    }

    public final List localCertificates() {
        return this.c;
    }

    public final Principal localPrincipal() {
        Object object0 = s0.firstOrNull(this.c);
        X509Certificate x509Certificate0 = object0 instanceof X509Certificate ? ((X509Certificate)object0) : null;
        return x509Certificate0 != null ? x509Certificate0.getSubjectX500Principal() : null;
    }

    public final List peerCertificates() {
        return (List)this.d.getValue();
    }

    public final Principal peerPrincipal() {
        Object object0 = s0.firstOrNull(this.peerCertificates());
        X509Certificate x509Certificate0 = object0 instanceof X509Certificate ? ((X509Certificate)object0) : null;
        return x509Certificate0 != null ? x509Certificate0.getSubjectX500Principal() : null;
    }

    public final TlsVersion tlsVersion() {
        return this.a;
    }

    @Override
    public String toString() {
        String s1;
        String s;
        Iterable iterable0 = this.peerCertificates();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            Certificate certificate0 = (Certificate)object0;
            if(certificate0 instanceof X509Certificate) {
                s = ((X509Certificate)certificate0).getSubjectDN().toString();
            }
            else {
                s = certificate0.getType();
                A.checkNotNullExpressionValue(s, "type");
            }
            arrayList0.add(s);
        }
        StringBuilder stringBuilder0 = new StringBuilder("Handshake{tlsVersion=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(" cipherSuite=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(" peerCertificates=");
        stringBuilder0.append(arrayList0.toString());
        stringBuilder0.append(" localCertificates=");
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(this.c, 10));
        for(Object object1: this.c) {
            Certificate certificate1 = (Certificate)object1;
            if(certificate1 instanceof X509Certificate) {
                s1 = ((X509Certificate)certificate1).getSubjectDN().toString();
            }
            else {
                s1 = certificate1.getType();
                A.checkNotNullExpressionValue(s1, "type");
            }
            arrayList1.add(s1);
        }
        stringBuilder0.append(arrayList1);
        stringBuilder0.append('}');
        return stringBuilder0.toString();
    }
}

