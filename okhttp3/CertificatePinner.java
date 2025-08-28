package okhttp3;

import U7.a;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import ke.e;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;
import kotlin.jvm.internal.s;
import okio.ByteString;

public final class CertificatePinner {
    public static final u Companion;
    public static final CertificatePinner DEFAULT;
    public final Set a;
    public final e b;

    static {
        CertificatePinner.Companion = new u(null);
        CertificatePinner.DEFAULT = new t().build();
    }

    public CertificatePinner(Set set0, e e0) {
        A.checkNotNullParameter(set0, "pins");
        super();
        this.a = set0;
        this.b = e0;
    }

    public CertificatePinner(Set set0, e e0, int v, s s0) {
        if((v & 2) != 0) {
            e0 = null;
        }
        this(set0, e0);
    }

    public final void check(String s, List list0) {
        A.checkNotNullParameter(s, "hostname");
        A.checkNotNullParameter(list0, "peerCertificates");
        this.check$okhttp(s, new a(list0, s) {
            final String $hostname;
            final List $peerCertificates;

            {
                CertificatePinner.this = certificatePinner0;
                this.$peerCertificates = list0;
                this.$hostname = s;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                List list0;
                e e0 = CertificatePinner.this.getCertificateChainCleaner$okhttp();
                if(e0 == null) {
                    list0 = this.$peerCertificates;
                }
                else {
                    list0 = e0.clean(this.$peerCertificates, this.$hostname);
                    if(list0 == null) {
                        list0 = this.$peerCertificates;
                    }
                }
                List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    A.checkNotNull(((Certificate)object0), "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    list1.add(((X509Certificate)(((Certificate)object0))));
                }
                return list1;
            }
        });
    }

    @f
    public final void check(String s, Certificate[] arr_certificate) {
        A.checkNotNullParameter(s, "hostname");
        A.checkNotNullParameter(arr_certificate, "peerCertificates");
        this.check(s, b0.toList(arr_certificate));
    }

    public final void check$okhttp(String s, a a0) {
        A.checkNotNullParameter(s, "hostname");
        A.checkNotNullParameter(a0, "cleanedPeerCertificatesFn");
        List list0 = this.findMatchingPins(s);
        if(list0.isEmpty()) {
            return;
        }
        List list1 = (List)a0.invoke();
        for(Object object0: list1) {
            X509Certificate x509Certificate0 = (X509Certificate)object0;
            ByteString byteString0 = null;
            ByteString byteString1 = null;
            for(Object object1: list0) {
                v v0 = (v)object1;
                String s1 = v0.getHashAlgorithm();
                if(A.areEqual(s1, "sha256")) {
                    if(byteString0 == null) {
                        byteString0 = CertificatePinner.Companion.sha256Hash(x509Certificate0);
                    }
                    if(!A.areEqual(v0.getHash(), byteString0)) {
                        continue;
                    }
                    return;
                }
                if(!A.areEqual(s1, "sha1")) {
                    throw new AssertionError("unsupported hashAlgorithm: " + v0.getHashAlgorithm());
                }
                if(byteString1 == null) {
                    byteString1 = CertificatePinner.Companion.sha1Hash(x509Certificate0);
                }
                if(!A.areEqual(v0.getHash(), byteString1)) {
                    continue;
                }
                return;
            }
            if(false) {
                break;
            }
        }
        StringBuilder stringBuilder0 = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        for(Object object2: list1) {
            stringBuilder0.append("\n    ");
            stringBuilder0.append(CertificatePinner.Companion.pin(((X509Certificate)object2)));
            stringBuilder0.append(": ");
            stringBuilder0.append(((X509Certificate)object2).getSubjectDN().getName());
        }
        stringBuilder0.append("\n  Pinned certificates for ");
        stringBuilder0.append(s);
        stringBuilder0.append(":");
        for(Object object3: list0) {
            stringBuilder0.append("\n    ");
            stringBuilder0.append(((v)object3));
        }
        String s2 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s2, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(s2);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof CertificatePinner && A.areEqual(((CertificatePinner)object0).a, this.a) && A.areEqual(((CertificatePinner)object0).b, this.b);
    }

    public final List findMatchingPins(String s) {
        A.checkNotNullParameter(s, "hostname");
        List list0 = h0.emptyList();
        for(Object object0: this.a) {
            if(((v)object0).matchesHostname(s)) {
                if(list0.isEmpty()) {
                    list0 = new ArrayList();
                }
                A.checkNotNull(list0, "null cannot be cast to non-null type kotlin.collections.MutableList<T of okhttp3.internal.Util.filterList>");
                M.asMutableList(list0).add(object0);
            }
        }
        return list0;
    }

    public final e getCertificateChainCleaner$okhttp() {
        return this.b;
    }

    public final Set getPins() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        return this.b == null ? (v + 0x5ED) * 41 : (v + 0x5ED) * 41 + this.b.hashCode();
    }

    public static final String pin(Certificate certificate0) {
        return CertificatePinner.Companion.pin(certificate0);
    }

    public static final ByteString sha1Hash(X509Certificate x509Certificate0) {
        return CertificatePinner.Companion.sha1Hash(x509Certificate0);
    }

    public static final ByteString sha256Hash(X509Certificate x509Certificate0) {
        return CertificatePinner.Companion.sha256Hash(x509Certificate0);
    }

    public final CertificatePinner withCertificateChainCleaner$okhttp(e e0) {
        A.checkNotNullParameter(e0, "certificateChainCleaner");
        return A.areEqual(this.b, e0) ? this : new CertificatePinner(this.a, e0);
    }
}

