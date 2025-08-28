package M5;

public final class m0 extends l1 {
    public String a;
    public Integer b;
    public Integer c;
    public Boolean d;

    @Override  // M5.l1
    public m1 build() {
        String s = this.a == null ? " processName" : "";
        if(this.b == null) {
            s = s + " pid";
        }
        if(this.c == null) {
            s = s + " importance";
        }
        if(this.d == null) {
            s = s + " defaultProcess";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new n0(this.a, ((int)this.b), ((int)this.c), this.d.booleanValue());
    }

    @Override  // M5.l1
    public l1 setDefaultProcess(boolean z) {
        this.d = Boolean.valueOf(z);
        return this;
    }

    @Override  // M5.l1
    public l1 setImportance(int v) {
        this.c = v;
        return this;
    }

    @Override  // M5.l1
    public l1 setPid(int v) {
        this.b = v;
        return this;
    }

    @Override  // M5.l1
    public l1 setProcessName(String s) {
        if(s == null) {
            throw new NullPointerException("Null processName");
        }
        this.a = s;
        return this;
    }
}

