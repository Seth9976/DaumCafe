package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.resolve.u;
import kotlin.reflect.jvm.internal.impl.types.L;

public interface p extends h {
    public static final o Companion;

    static {
        p.Companion = o.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.h
    boolean equalTypes(L arg1, L arg2);

    k getKotlinTypeRefiner();

    u getOverridingUtil();

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.h
    boolean isSubtypeOf(L arg1, L arg2);
}

