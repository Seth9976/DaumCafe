package M5;

public final class y0 extends A1 {
    public Integer a;
    public String b;
    public String c;
    public Boolean d;

    @Override  // M5.A1
    public B1 build() {
        String s = this.a == null ? " platform" : "";
        if(this.b == null) {
            s = s + " version";
        }
        if(this.c == null) {
            s = s + " buildVersion";
        }
        if(this.d == null) {
            s = s + " jailbroken";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new z0(this.b, ((int)this.a), this.c, this.d.booleanValue());
    }

    @Override  // M5.A1
    public A1 setBuildVersion(String s) {
        if(s == null) {
            throw new NullPointerException("Null buildVersion");
        }
        this.c = s;
        return this;
    }

    @Override  // M5.A1
    public A1 setJailbroken(boolean z) {
        this.d = Boolean.valueOf(z);
        return this;
    }

    @Override  // M5.A1
    public A1 setPlatform(int v) {
        this.a = v;
        return this;
    }

    @Override  // M5.A1
    public A1 setVersion(String s) {
        if(s == null) {
            throw new NullPointerException("Null version");
        }
        this.b = s;
        return this;
    }
}

