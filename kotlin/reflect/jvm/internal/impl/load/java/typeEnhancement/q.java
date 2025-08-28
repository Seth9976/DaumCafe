package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.A;

public abstract class q {
    public static final boolean shouldEnhance(TypeComponentPosition typeComponentPosition0) {
        A.checkNotNullParameter(typeComponentPosition0, "<this>");
        return typeComponentPosition0 != TypeComponentPosition.INFLEXIBLE;
    }
}

