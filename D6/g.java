package d6;

import N4.k;
import f6.f;

public final class g implements l {
    public final m a;
    public final k b;

    public g(m m0, k k0) {
        super();
        this.a = m0;
        this.b = k0;
    }

    @Override  // d6.l
    public boolean onException(Exception exception0) {
        this.b.trySetException(exception0);
        return true;
    }

    @Override  // d6.l
    public boolean onStateReached(f f0) {
        if(f0.isRegistered() && !this.a.isAuthTokenExpired(f0)) {
            j j0 = j.builder().setToken(f0.getAuthToken()).setTokenExpirationTimestamp(f0.getExpiresInSecs()).setTokenCreationTimestamp(f0.getTokenCreationEpochInSecs()).build();
            this.b.setResult(j0);
            return true;
        }
        return false;
    }
}

