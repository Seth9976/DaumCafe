package x;

public final class a {
    public Integer a;
    public Integer b;
    public Integer c;
    public Integer d;

    public a() {
        super();
    }

    public b build() {
        return new b(this.a, this.b, this.c, this.d);
    }

    public a setNavigationBarColor(int v) {
        this.c = (int)(v | 0xFF000000);
        return this;
    }

    public a setNavigationBarDividerColor(int v) {
        this.d = v;
        return this;
    }

    public a setSecondaryToolbarColor(int v) {
        this.b = v;
        return this;
    }

    public a setToolbarColor(int v) {
        this.a = (int)(v | 0xFF000000);
        return this;
    }
}

