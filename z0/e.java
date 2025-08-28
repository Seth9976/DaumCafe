package z0;

import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

public final class e {
    public final Signature a;
    public final Cipher b;
    public final Mac c;

    public e(Signature signature0) {
        super();
        this.a = signature0;
        this.b = null;
        this.c = null;
    }

    public e(Cipher cipher0) {
        super();
        this.b = cipher0;
        this.a = null;
        this.c = null;
    }

    public e(Mac mac0) {
        super();
        this.c = mac0;
        this.b = null;
        this.a = null;
    }

    public Cipher getCipher() {
        return this.b;
    }

    public Mac getMac() {
        return this.c;
    }

    public Signature getSignature() {
        return this.a;
    }
}

