package okhttp3.internal.connection;

import U7.a;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import okhttp3.Handshake;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Ljava/security/cert/X509Certificate;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class RealConnection.connectTls.2 extends Lambda implements a {
    public RealConnection.connectTls.2(n n0) {
        n.this = n0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final List invoke() {
        Handshake handshake0 = n.access$getHandshake$p(n.this);
        A.checkNotNull(handshake0);
        Iterable iterable0 = handshake0.peerCertificates();
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            A.checkNotNull(((Certificate)object0), "null cannot be cast to non-null type java.security.cert.X509Certificate");
            list0.add(((X509Certificate)(((Certificate)object0))));
        }
        return list0;
    }
}

