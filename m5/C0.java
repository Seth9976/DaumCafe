package M5;

public final class c0 extends Z0 {
    public Long a;
    public Long b;
    public String c;
    public String d;

    @Override  // M5.Z0
    public a1 build() {
        String s = this.a == null ? " baseAddress" : "";
        if(this.b == null) {
            s = s + " size";
        }
        if(this.c == null) {
            s = s + " name";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new d0(this.c, this.d, ((long)this.a), ((long)this.b));
    }

    @Override  // M5.Z0
    public Z0 setBaseAddress(long v) {
        this.a = v;
        return this;
    }

    @Override  // M5.Z0
    public Z0 setName(String s) {
        if(s == null) {
            throw new NullPointerException("Null name");
        }
        this.c = s;
        return this;
    }

    @Override  // M5.Z0
    public Z0 setSize(long v) {
        this.b = v;
        return this;
    }

    @Override  // M5.Z0
    public Z0 setUuid(String s) {
        this.d = s;
        return this;
    }
}

