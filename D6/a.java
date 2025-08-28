package d6;

public final class a extends i {
    public String a;
    public Long b;
    public Long c;

    @Override  // d6.i
    public j build() {
        String s = this.a == null ? " token" : "";
        if(this.b == null) {
            s = s + " tokenExpirationTimestamp";
        }
        if(this.c == null) {
            s = s + " tokenCreationTimestamp";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new b(this.a, ((long)this.b), ((long)this.c));
    }

    @Override  // d6.i
    public i setToken(String s) {
        if(s == null) {
            throw new NullPointerException("Null token");
        }
        this.a = s;
        return this;
    }

    @Override  // d6.i
    public i setTokenCreationTimestamp(long v) {
        this.c = v;
        return this;
    }

    @Override  // d6.i
    public i setTokenExpirationTimestamp(long v) {
        this.b = v;
        return this;
    }
}

