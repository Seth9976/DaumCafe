package androidx.compose.ui;

public final class a {
    public static final int $stable;
    public static final a INSTANCE;
    public static final i a;
    public static final i b;
    public static final i c;
    public static final i d;
    public static final i e;
    public static final i f;
    public static final h g;
    public static final h h;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a.a = new i(-1.0f, -1.0f);
        a.b = new i(1.0f, -1.0f);
        a.c = new i(-1.0f, 0.0f);
        a.d = new i(1.0f, 0.0f);
        a.e = new i(-1.0f, 1.0f);
        a.f = new i(1.0f, 1.0f);
        a.g = new h(-1.0f);
        a.h = new h(1.0f);
    }

    public final g getBottomLeft() {
        return a.e;
    }

    public static void getBottomLeft$annotations() {
    }

    public final g getBottomRight() {
        return a.f;
    }

    public static void getBottomRight$annotations() {
    }

    public final g getCenterLeft() {
        return a.c;
    }

    public static void getCenterLeft$annotations() {
    }

    public final g getCenterRight() {
        return a.d;
    }

    public static void getCenterRight$annotations() {
    }

    public final e getLeft() {
        return a.g;
    }

    public static void getLeft$annotations() {
    }

    public final e getRight() {
        return a.h;
    }

    public static void getRight$annotations() {
    }

    public final g getTopLeft() {
        return a.a;
    }

    public static void getTopLeft$annotations() {
    }

    public final g getTopRight() {
        return a.b;
    }

    public static void getTopRight$annotations() {
    }
}

