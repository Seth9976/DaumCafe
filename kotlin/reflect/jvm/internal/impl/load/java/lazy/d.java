package kotlin.reflect.jvm.internal.impl.load.java.lazy;

public interface d {
    public static final b Companion;

    static {
        d.Companion = b.a;
    }

    boolean getCorrectNullabilityForNotNullTypeParameter();

    boolean getEnhancePrimitiveArrays();

    boolean getIgnoreNullabilityForErasedValueParameters();

    boolean getTypeEnhancementImprovementsInStrictMode();
}

