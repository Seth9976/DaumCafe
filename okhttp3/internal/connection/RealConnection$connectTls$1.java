package okhttp3.internal.connection;

import U7.a;
import java.util.List;
import ke.e;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Ljava/security/cert/Certificate;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class RealConnection.connectTls.1 extends Lambda implements a {
    final okhttp3.a $address;
    final CertificatePinner $certificatePinner;
    final Handshake $unverifiedHandshake;

    public RealConnection.connectTls.1(CertificatePinner certificatePinner0, Handshake handshake0, okhttp3.a a0) {
        this.$certificatePinner = certificatePinner0;
        this.$unverifiedHandshake = handshake0;
        this.$address = a0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final List invoke() {
        e e0 = this.$certificatePinner.getCertificateChainCleaner$okhttp();
        A.checkNotNull(e0);
        return e0.clean(this.$unverifiedHandshake.peerCertificates(), this.$address.url().host());
    }
}

