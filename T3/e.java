package t3;

public final class e {
    public int a;
    public int b;
    public int c;
    public int d;

    public e() {
        super();
        this.a = 0;
        this.b = 0;
        this.c = 1;
        this.d = 1;
    }

    public f build() {
        return new f(this.a, this.b, this.c, this.d);
    }

    public e setAllowedCapturePolicy(int v) {
        this.d = v;
        return this;
    }

    public e setContentType(int v) {
        this.a = v;
        return this;
    }

    public e setFlags(int v) {
        this.b = v;
        return this;
    }

    public e setUsage(int v) {
        this.c = v;
        return this;
    }
}

