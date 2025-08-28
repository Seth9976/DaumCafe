package g6;

import com.google.firebase.installations.remote.TokenResult.ResponseCode;

public final class d extends j {
    public final String a;
    public final long b;
    public final TokenResult.ResponseCode c;

    public d(String s, long v, TokenResult.ResponseCode tokenResult$ResponseCode0) {
        super();
        this.a = s;
        this.b = v;
        this.c = tokenResult$ResponseCode0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof j) {
            String s = this.a;
            if(s != null) {
                if(s.equals(((j)object0).getToken())) {
                label_8:
                    long v = ((j)object0).getTokenExpirationTimestamp();
                    if(this.b == v) {
                        return this.c == null ? ((j)object0).getResponseCode() == null : this.c.equals(((j)object0).getResponseCode());
                    }
                }
            }
            else if(((j)object0).getToken() == null) {
                goto label_8;
            }
            return false;
        }
        return false;
    }

    @Override  // g6.j
    public TokenResult.ResponseCode getResponseCode() {
        return this.c;
    }

    @Override  // g6.j
    public String getToken() {
        return this.a;
    }

    @Override  // g6.j
    public long getTokenExpirationTimestamp() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = (((this.a == null ? 0 : this.a.hashCode()) ^ 1000003) * 1000003 ^ ((int)(this.b >>> 0x20 ^ this.b))) * 1000003;
        TokenResult.ResponseCode tokenResult$ResponseCode0 = this.c;
        if(tokenResult$ResponseCode0 != null) {
            v = tokenResult$ResponseCode0.hashCode();
        }
        return v ^ v1;
    }

    @Override  // g6.j
    public i toBuilder() {
        i i0 = new c();  // 初始化器: Lg6/i;-><init>()V
        i0.a = this.getToken();
        i0.b = this.getTokenExpirationTimestamp();
        i0.c = this.getResponseCode();
        return i0;
    }

    @Override
    public String toString() {
        return "TokenResult{token=" + this.a + ", tokenExpirationTimestamp=" + this.b + ", responseCode=" + this.c + "}";
    }
}

