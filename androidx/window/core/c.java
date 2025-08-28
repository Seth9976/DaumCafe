package androidx.window.core;

public final class c {
    public static final c INSTANCE;
    public static final SpecificationComputer.VerificationMode a;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        c.a = SpecificationComputer.VerificationMode.QUIET;
    }

    public final SpecificationComputer.VerificationMode getVerificationMode() {
        return c.a;
    }
}

