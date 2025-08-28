package b5;

import android.animation.TypeEvaluator;

public final class f implements TypeEvaluator {
    public static final TypeEvaluator CIRCULAR_REVEAL;
    public final i a;

    static {
        f.CIRCULAR_REVEAL = new f();
    }

    public f() {
        super();
        this.a = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public i evaluate(float f, i i0, i i1) {
        this.a.set(f * i1.centerX + (1.0f - f) * i0.centerX, f * i1.centerY + (1.0f - f) * i0.centerY, f * i1.radius + (1.0f - f) * i0.radius);
        return this.a;
    }

    @Override  // android.animation.TypeEvaluator
    public Object evaluate(float f, Object object0, Object object1) {
        return this.evaluate(f, ((i)object0), ((i)object1));
    }
}

