package androidx.core.util;

public final class m implements n {
    public final int b;
    public final n c;
    public final n d;

    public m(n n0, n n1, int v) {
        this.b = v;
        this.c = n0;
        this.d = n1;
        super();
    }

    // 去混淆评级： 低(40)
    @Override  // androidx.core.util.n
    public final boolean test(Object object0) {
        return this.b == 0 ? this.c.test(object0) || this.d.test(object0) : this.c.test(object0) && this.d.test(object0);
    }
}

