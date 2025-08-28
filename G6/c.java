package g6;

import com.google.firebase.installations.remote.TokenResult.ResponseCode;

public final class c extends i {
    public String a;
    public Long b;
    public TokenResult.ResponseCode c;

    @Override  // g6.i
    public j build() {
        String s = this.b == null ? " tokenExpirationTimestamp" : "";
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new d(this.a, ((long)this.b), this.c);
    }

    @Override  // g6.i
    public i setResponseCode(TokenResult.ResponseCode tokenResult$ResponseCode0) {
        this.c = tokenResult$ResponseCode0;
        return this;
    }

    @Override  // g6.i
    public i setToken(String s) {
        this.a = s;
        return this;
    }

    @Override  // g6.i
    public i setTokenExpirationTimestamp(long v) {
        this.b = v;
        return this;
    }
}

