package M5;

public final class k0 extends h1 {
    public Long a;
    public String b;
    public String c;
    public Long d;
    public Integer e;

    @Override  // M5.h1
    public i1 build() {
        String s = this.a == null ? " pc" : "";
        if(this.b == null) {
            s = s + " symbol";
        }
        if(this.d == null) {
            s = s + " offset";
        }
        if(this.e == null) {
            s = s + " importance";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new l0(((long)this.a), this.b, ((int)this.e), ((long)this.d), this.c);
    }

    @Override  // M5.h1
    public h1 setFile(String s) {
        this.c = s;
        return this;
    }

    @Override  // M5.h1
    public h1 setImportance(int v) {
        this.e = v;
        return this;
    }

    @Override  // M5.h1
    public h1 setOffset(long v) {
        this.d = v;
        return this;
    }

    @Override  // M5.h1
    public h1 setPc(long v) {
        this.a = v;
        return this;
    }

    @Override  // M5.h1
    public h1 setSymbol(String s) {
        if(s == null) {
            throw new NullPointerException("Null symbol");
        }
        this.b = s;
        return this;
    }
}

