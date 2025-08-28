package F2;

import X2.f;
import X2.k;
import java.security.MessageDigest;

public final class x implements f {
    public final MessageDigest b;
    public final k c;

    public x(MessageDigest messageDigest0) {
        super();
        this.c = k.newInstance();
        this.b = messageDigest0;
    }

    @Override  // X2.f
    public k getVerifier() {
        return this.c;
    }
}

