package kotlinx.coroutines.flow;

public final class b0 {
    public static final b0 a;
    public static final d0 b;
    public static final StartedLazily c;

    static {
        b0.a = new b0();  // 初始化器: Ljava/lang/Object;-><init>()V
        b0.b = new d0();
        b0.c = new StartedLazily();
    }

    public final c0 WhileSubscribed(long v, long v1) {
        return new StartedWhileSubscribed(v, v1);
    }

    public static c0 WhileSubscribed$default(b0 b00, long v, long v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0L;
        }
        if((v2 & 2) != 0) {
            v1 = 0x7FFFFFFFFFFFFFFFL;
        }
        return b00.WhileSubscribed(v, v1);
    }

    public final c0 getEagerly() {
        return b0.b;
    }

    public final c0 getLazily() {
        return b0.c;
    }
}

