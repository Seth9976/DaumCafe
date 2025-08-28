package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okio.ByteString;
import okio.o;

public final class u {
    public u(s s0) {
        super();
    }

    public final String pin(Certificate certificate0) {
        A.checkNotNullParameter(certificate0, "certificate");
        if(!(certificate0 instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha256/" + this.sha256Hash(((X509Certificate)certificate0)).base64();
    }

    public final ByteString sha1Hash(X509Certificate x509Certificate0) {
        A.checkNotNullParameter(x509Certificate0, "<this>");
        byte[] arr_b = x509Certificate0.getPublicKey().getEncoded();
        A.checkNotNullExpressionValue(arr_b, "publicKey.encoded");
        return o.of$default(ByteString.Companion, arr_b, 0, 0, 3, null).sha1();
    }

    public final ByteString sha256Hash(X509Certificate x509Certificate0) {
        A.checkNotNullParameter(x509Certificate0, "<this>");
        byte[] arr_b = x509Certificate0.getPublicKey().getEncoded();
        A.checkNotNullExpressionValue(arr_b, "publicKey.encoded");
        return o.of$default(ByteString.Companion, arr_b, 0, 0, 3, null).sha256();
    }
}

