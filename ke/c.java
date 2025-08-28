package ke;

import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import kotlin.jvm.internal.A;

public final class c implements g {
    public final LinkedHashMap a;

    public c(X509Certificate[] arr_x509Certificate) {
        A.checkNotNullParameter(arr_x509Certificate, "caCerts");
        super();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(int v = 0; v < arr_x509Certificate.length; ++v) {
            X509Certificate x509Certificate0 = arr_x509Certificate[v];
            X500Principal x500Principal0 = x509Certificate0.getSubjectX500Principal();
            A.checkNotNullExpressionValue(x500Principal0, "caCert.subjectX500Principal");
            Object object0 = linkedHashMap0.get(x500Principal0);
            if(object0 == null) {
                object0 = new LinkedHashSet();
                linkedHashMap0.put(x500Principal0, object0);
            }
            ((Set)object0).add(x509Certificate0);
        }
        this.a = linkedHashMap0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 == this || object0 instanceof c && A.areEqual(((c)object0).a, this.a);
    }

    @Override  // ke.g
    public X509Certificate findByIssuerAndSignature(X509Certificate x509Certificate0) {
        A.checkNotNullParameter(x509Certificate0, "cert");
        X500Principal x500Principal0 = x509Certificate0.getIssuerX500Principal();
        Set set0 = (Set)this.a.get(x500Principal0);
        Object object0 = null;
        if(set0 == null) {
            return null;
        }
        Iterator iterator0 = set0.iterator();
    label_7:
        if(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            X509Certificate x509Certificate1 = (X509Certificate)object1;
            try {
                x509Certificate0.verify(x509Certificate1.getPublicKey());
                object0 = object1;
            }
            catch(Exception unused_ex) {
                goto label_7;
            }
        }
        return (X509Certificate)object0;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }
}

