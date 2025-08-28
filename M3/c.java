package m3;

import java.util.Set;

public final class c extends g {
    public Long a;
    public Long b;
    public Set c;

    @Override  // m3.g
    public h build() {
        String s = this.a == null ? " delta" : "";
        if(this.b == null) {
            s = s + " maxAllowedDelay";
        }
        if(this.c == null) {
            s = s + " flags";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new d(((long)this.a), ((long)this.b), this.c);
    }

    @Override  // m3.g
    public g setDelta(long v) {
        this.a = v;
        return this;
    }

    @Override  // m3.g
    public g setFlags(Set set0) {
        if(set0 == null) {
            throw new NullPointerException("Null flags");
        }
        this.c = set0;
        return this;
    }

    @Override  // m3.g
    public g setMaxAllowedDelay(long v) {
        this.b = v;
        return this;
    }
}

