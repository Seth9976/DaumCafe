package M5;

public final class g0 extends e1 {
    public String a;
    public String b;
    public Long c;

    @Override  // M5.e1
    public f1 build() {
        String s = this.a == null ? " name" : "";
        if(this.b == null) {
            s = s + " code";
        }
        if(this.c == null) {
            s = s + " address";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new h0(this.a, this.b, ((long)this.c));
    }

    @Override  // M5.e1
    public e1 setAddress(long v) {
        this.c = v;
        return this;
    }

    @Override  // M5.e1
    public e1 setCode(String s) {
        if(s == null) {
            throw new NullPointerException("Null code");
        }
        this.b = s;
        return this;
    }

    @Override  // M5.e1
    public e1 setName(String s) {
        if(s == null) {
            throw new NullPointerException("Null name");
        }
        this.a = s;
        return this;
    }
}

