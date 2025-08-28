package okhttp3;

import Zd.a;
import androidx.compose.animation.j0;
import java.security.cert.X509Certificate;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;
import okio.ByteString;

public final class v {
    public final String a;
    public final String b;
    public final ByteString c;

    public v(String s, String s1) {
        A.checkNotNullParameter(s, "pattern");
        A.checkNotNullParameter(s1, "pin");
        super();
        if((!N.startsWith$default(s, "*.", false, 2, null) || T.indexOf$default(s, "*", 1, false, 4, null) != -1) && (!N.startsWith$default(s, "**.", false, 2, null) || T.indexOf$default(s, "*", 2, false, 4, null) != -1) && T.indexOf$default(s, "*", 0, false, 6, null) != -1) {
            throw new IllegalArgumentException(("Unexpected pattern: " + s).toString());
        }
        String s2 = a.toCanonicalHost(s);
        if(s2 == null) {
            throw new IllegalArgumentException("Invalid pattern: " + s);
        }
        this.a = s2;
        if(N.startsWith$default(s1, "sha1/", false, 2, null)) {
            this.b = "sha1";
            String s3 = s1.substring(5);
            A.checkNotNullExpressionValue(s3, "this as java.lang.String).substring(startIndex)");
            ByteString byteString0 = ByteString.Companion.decodeBase64(s3);
            if(byteString0 == null) {
                throw new IllegalArgumentException("Invalid pin hash: " + s1);
            }
            this.c = byteString0;
            return;
        }
        if(!N.startsWith$default(s1, "sha256/", false, 2, null)) {
            throw new IllegalArgumentException("pins must start with \'sha256/\' or \'sha1/\': " + s1);
        }
        this.b = "sha256";
        String s4 = s1.substring(7);
        A.checkNotNullExpressionValue(s4, "this as java.lang.String).substring(startIndex)");
        ByteString byteString1 = ByteString.Companion.decodeBase64(s4);
        if(byteString1 == null) {
            throw new IllegalArgumentException("Invalid pin hash: " + s1);
        }
        this.c = byteString1;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof v)) {
            return false;
        }
        if(!A.areEqual(this.a, ((v)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((v)object0).b) ? A.areEqual(this.c, ((v)object0).c) : false;
    }

    public final ByteString getHash() {
        return this.c;
    }

    public final String getHashAlgorithm() {
        return this.b;
    }

    public final String getPattern() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b);
    }

    public final boolean matchesCertificate(X509Certificate x509Certificate0) {
        A.checkNotNullParameter(x509Certificate0, "certificate");
        String s = this.b;
        boolean z = A.areEqual(s, "sha256");
        ByteString byteString0 = this.c;
        if(z) {
            return A.areEqual(byteString0, CertificatePinner.Companion.sha256Hash(x509Certificate0));
        }
        return A.areEqual(s, "sha1") ? A.areEqual(byteString0, CertificatePinner.Companion.sha1Hash(x509Certificate0)) : false;
    }

    public final boolean matchesHostname(String s) {
        A.checkNotNullParameter(s, "hostname");
        String s1 = this.a;
        if(N.startsWith$default(s1, "**.", false, 2, null)) {
            int v = s1.length();
            int v1 = s.length() - (v - 3);
            return N.regionMatches$default(s, s.length() - (v - 3), this.a, 3, v - 3, false, 16, null) && (v1 == 0 || s.charAt(v1 - 1) == 46);
        }
        if(N.startsWith$default(s1, "*.", false, 2, null)) {
            int v2 = s1.length();
            return N.regionMatches$default(s, s.length() - (v2 - 1), this.a, 1, v2 - 1, false, 16, null) && T.lastIndexOf$default(s, '.', s.length() - (v2 - 1) - 1, false, 4, null) == -1;
        }
        return A.areEqual(s, s1);
    }

    @Override
    public String toString() {
        return this.b + '/' + this.c.base64();
    }
}

