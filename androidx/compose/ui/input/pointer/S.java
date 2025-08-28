package androidx.compose.ui.input.pointer;

public final class s {
    public static final s a;
    public static final t b;
    public static final t c;
    public static final t d;
    public static final t e;

    static {
        s.a = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
        s.b = w.getPointerIconDefault();
        s.c = w.getPointerIconCrosshair();
        s.d = w.getPointerIconText();
        s.e = w.getPointerIconHand();
    }

    public final t getCrosshair() {
        return s.c;
    }

    public final t getDefault() {
        return s.b;
    }

    public final t getHand() {
        return s.e;
    }

    public final t getText() {
        return s.d;
    }
}

