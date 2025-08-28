package B;

public abstract class d {
    public static final c a;

    static {
        d.a = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final b CornerSize(float f) {
        return new i(f);
    }

    public static final b CornerSize(int v) {
        return new h(((float)v));
    }

    public static final b CornerSize-0680j_4(float f) {
        return new f(f, null);
    }

    public static final b getZeroCornerSize() {
        return d.a;
    }

    public static void getZeroCornerSize$annotations() {
    }
}

