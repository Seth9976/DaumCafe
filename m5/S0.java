package M5;

public final class s0 extends t1 {
    public v1 a;
    public String b;
    public String c;
    public Long d;

    @Override  // M5.t1
    public w1 build() {
        String s = this.a == null ? " rolloutVariant" : "";
        if(this.b == null) {
            s = s + " parameterKey";
        }
        if(this.c == null) {
            s = s + " parameterValue";
        }
        if(this.d == null) {
            s = s + " templateVersion";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new t0(this.a, this.b, this.c, ((long)this.d));
    }

    @Override  // M5.t1
    public t1 setParameterKey(String s) {
        if(s == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.b = s;
        return this;
    }

    @Override  // M5.t1
    public t1 setParameterValue(String s) {
        if(s == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.c = s;
        return this;
    }

    @Override  // M5.t1
    public t1 setRolloutVariant(v1 v10) {
        if(v10 == null) {
            throw new NullPointerException("Null rolloutVariant");
        }
        this.a = v10;
        return this;
    }

    @Override  // M5.t1
    public t1 setTemplateVersion(long v) {
        this.d = v;
        return this;
    }
}

