package B;

public abstract class k {
    public static final j a;

    static {
        k.a = k.RoundedCornerShape(50);
    }

    public static final j RoundedCornerShape(float f) {
        return k.RoundedCornerShape(d.CornerSize(f));
    }

    public static final j RoundedCornerShape(float f, float f1, float f2, float f3) {
        return new j(d.CornerSize(f), d.CornerSize(f1), d.CornerSize(f2), d.CornerSize(f3));
    }

    public static final j RoundedCornerShape(int v) {
        return k.RoundedCornerShape(d.CornerSize(v));
    }

    public static final j RoundedCornerShape(int v, int v1, int v2, int v3) {
        return new j(d.CornerSize(v), d.CornerSize(v1), d.CornerSize(v2), d.CornerSize(v3));
    }

    public static final j RoundedCornerShape(b b0) {
        return new j(b0, b0, b0, b0);
    }

    public static j RoundedCornerShape$default(float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        if((v & 4) != 0) {
            f2 = 0.0f;
        }
        if((v & 8) != 0) {
            f3 = 0.0f;
        }
        return k.RoundedCornerShape(f, f1, f2, f3);
    }

    public static j RoundedCornerShape$default(int v, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = 0;
        }
        if((v4 & 2) != 0) {
            v1 = 0;
        }
        if((v4 & 4) != 0) {
            v2 = 0;
        }
        if((v4 & 8) != 0) {
            v3 = 0;
        }
        return k.RoundedCornerShape(v, v1, v2, v3);
    }

    public static final j RoundedCornerShape-0680j_4(float f) {
        return k.RoundedCornerShape(d.CornerSize-0680j_4(f));
    }

    public static final j RoundedCornerShape-a9UjIt4(float f, float f1, float f2, float f3) {
        return new j(d.CornerSize-0680j_4(f), d.CornerSize-0680j_4(f1), d.CornerSize-0680j_4(f2), d.CornerSize-0680j_4(f3));
    }

    public static j RoundedCornerShape-a9UjIt4$default(float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        if((v & 4) != 0) {
            f2 = 0.0f;
        }
        if((v & 8) != 0) {
            f3 = 0.0f;
        }
        return k.RoundedCornerShape-a9UjIt4(f, f1, f2, f3);
    }

    public static final j getCircleShape() {
        return k.a;
    }
}

