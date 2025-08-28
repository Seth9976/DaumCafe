package F2;

import X2.d;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public final class w implements d {
    public x create() {
        try {
            return new x(MessageDigest.getInstance("SHA-256"));
        }
        catch(NoSuchAlgorithmException noSuchAlgorithmException0) {
            throw new RuntimeException(noSuchAlgorithmException0);
        }
    }

    @Override  // X2.d
    public Object create() {
        return this.create();
    }
}

