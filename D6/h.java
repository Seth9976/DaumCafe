package d6;

import N4.k;
import f6.f;

public final class h implements l {
    public final k a;

    public h(k k0) {
        super();
        this.a = k0;
    }

    @Override  // d6.l
    public boolean onException(Exception exception0) {
        return false;
    }

    @Override  // d6.l
    public boolean onStateReached(f f0) {
        if(!f0.isUnregistered() && !f0.isRegistered() && !f0.isErrored()) {
            return false;
        }
        String s = f0.getFirebaseInstallationId();
        this.a.trySetResult(s);
        return true;
    }
}

