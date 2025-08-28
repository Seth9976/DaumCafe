package androidx.compose.ui.graphics.colorspace;

public final class r {
    public static final r INSTANCE;
    public static final E a;
    public static final E b;
    public static final E c;
    public static final E d;
    public static final E e;
    public static final E f;
    public static final E g;
    public static final E h;
    public static final E i;
    public static final float[] j;

    static {
        r.INSTANCE = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
        r.a = new E(0.44757f, 0.40745f);
        r.b = new E(0.34842f, 0.35161f);
        r.c = new E(0.31006f, 0.31616f);
        r.d = new E(0.34567f, 0.3585f);
        r.e = new E(0.33242f, 0.34743f);
        r.f = new E(0.32168f, 0.33767f);
        r.g = new E(0.31271f, 0.32902f);
        r.h = new E(0.29902f, 0.31485f);
        r.i = new E(0.33333f, 0.33333f);
        r.j = new float[]{0.964212f, 1.0f, 0.825188f};
    }

    public final E getA() {
        return r.a;
    }

    public final E getB() {
        return r.b;
    }

    public final E getC() {
        return r.c;
    }

    public final E getD50() {
        return r.d;
    }

    public final float[] getD50Xyz$ui_graphics_release() {
        return r.j;
    }

    public final E getD55() {
        return r.e;
    }

    public final E getD60() {
        return r.f;
    }

    public final E getD65() {
        return r.g;
    }

    public final E getD75() {
        return r.h;
    }

    public final E getE() {
        return r.i;
    }
}

