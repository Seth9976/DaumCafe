package L5;

import B.e;

public final class k {
    public final int a;
    public final int b;
    public static final k c;

    static {
        k.c = new k(0, 0);
    }

    public k(int v, int v1) {
        super();
        this.a = v;
        this.b = v1;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(k.class.getSimpleName());
        stringBuilder0.append("[position = ");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", length = ");
        return e.l(this.b, "]", stringBuilder0);
    }
}

