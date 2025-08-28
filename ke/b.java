package ke;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.A;

public final class b extends e {
    public static final a Companion;
    public final g a;

    static {
        b.Companion = new a(null);
    }

    public b(g g0) {
        A.checkNotNullParameter(g0, "trustRootIndex");
        super();
        this.a = g0;
    }

    @Override  // ke.e
    public List clean(List list0, String s) {
        A.checkNotNullParameter(list0, "chain");
        A.checkNotNullParameter(s, "hostname");
        ArrayDeque arrayDeque0 = new ArrayDeque(list0);
        List list1 = new ArrayList();
        Object object0 = arrayDeque0.removeFirst();
        A.checkNotNullExpressionValue(object0, "queue.removeFirst()");
        ((ArrayList)list1).add(object0);
        boolean z = false;
        int v = 0;
        while(v < 9) {
            Object object1 = ((ArrayList)list1).get(((ArrayList)list1).size() - 1);
            A.checkNotNull(object1, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate0 = (X509Certificate)object1;
            X509Certificate x509Certificate1 = this.a.findByIssuerAndSignature(x509Certificate0);
            if(x509Certificate1 == null) {
                Iterator iterator0 = arrayDeque0.iterator();
                A.checkNotNullExpressionValue(iterator0, "queue.iterator()");
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_34;
                    }
                    Object object2 = iterator0.next();
                    A.checkNotNull(object2, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate2 = (X509Certificate)object2;
                    if(A.areEqual(x509Certificate0.getIssuerDN(), x509Certificate2.getSubjectDN())) {
                        try {
                            x509Certificate0.verify(x509Certificate2.getPublicKey());
                        }
                        catch(GeneralSecurityException unused_ex) {
                            continue;
                        }
                        iterator0.remove();
                        ((ArrayList)list1).add(x509Certificate2);
                        break;
                    }
                }
            }
            else {
                if(((ArrayList)list1).size() > 1 || !A.areEqual(x509Certificate0, x509Certificate1)) {
                    ((ArrayList)list1).add(x509Certificate1);
                }
                z = true;
                if(A.areEqual(x509Certificate1.getIssuerDN(), x509Certificate1.getSubjectDN())) {
                    try {
                        x509Certificate1.verify(x509Certificate1.getPublicKey());
                        return list1;
                    }
                    catch(GeneralSecurityException unused_ex) {
                    }
                }
            }
            ++v;
            continue;
        label_34:
            if(!z) {
                throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate0);
            }
            return list1;
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + list1);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 == this || object0 instanceof b && A.areEqual(((b)object0).a, this.a);
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }
}

