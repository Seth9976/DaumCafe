package kotlin.reflect.jvm.internal.impl.load.java.lazy;

public final class c implements d {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.d
    public boolean getCorrectNullabilityForNotNullTypeParameter() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.d
    public boolean getEnhancePrimitiveArrays() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.d
    public boolean getIgnoreNullabilityForErasedValueParameters() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.d
    public boolean getTypeEnhancementImprovementsInStrictMode() {
        return false;
    }
}

