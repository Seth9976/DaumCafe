package h0;

public final class e {
    public static final int $stable;
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final float constrainedMap(float f, float f1, float f2, float f3, float f4) {
        return this.lerp(f, f1, Math.max(0.0f, Math.min(1.0f, this.lerpInv(f2, f3, f4))));
    }

    public final float lerp(float f, float f1, float f2) {
        return (f1 - f) * f2 + f;
    }

    public final float lerpInv(float f, float f1, float f2) {
        return f == f1 ? 0.0f : (f2 - f) / (f1 - f);
    }
}

