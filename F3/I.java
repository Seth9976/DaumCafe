package f3;

import java.util.HashMap;
import java.util.Map;

public final class i extends t {
    public String a;
    public Integer b;
    public s c;
    public Long d;
    public Long e;
    public HashMap f;

    @Override  // f3.t
    public final Map a() {
        Map map0 = this.f;
        if(map0 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        return map0;
    }

    @Override  // f3.t
    public final i b(HashMap hashMap0) {
        this.f = hashMap0;
        return this;
    }

    @Override  // f3.t
    public u build() {
        String s = this.a == null ? " transportName" : "";
        if(this.c == null) {
            s = s + " encodedPayload";
        }
        if(this.d == null) {
            s = s + " eventMillis";
        }
        if(this.e == null) {
            s = s + " uptimeMillis";
        }
        if(this.f == null) {
            s = s + " autoMetadata";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new j(this.a, this.b, this.c, ((long)this.d), ((long)this.e), this.f);
    }

    @Override  // f3.t
    public t setCode(Integer integer0) {
        this.b = integer0;
        return this;
    }

    @Override  // f3.t
    public t setEncodedPayload(s s0) {
        if(s0 == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        this.c = s0;
        return this;
    }

    @Override  // f3.t
    public t setEventMillis(long v) {
        this.d = v;
        return this;
    }

    @Override  // f3.t
    public t setTransportName(String s) {
        if(s == null) {
            throw new NullPointerException("Null transportName");
        }
        this.a = s;
        return this;
    }

    @Override  // f3.t
    public t setUptimeMillis(long v) {
        this.e = v;
        return this;
    }
}

