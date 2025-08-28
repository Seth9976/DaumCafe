package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.L;

public interface h {
    public static final h DEFAULT;

    static {
        h.DEFAULT = p.Companion.getDefault();
    }

    boolean equalTypes(L arg1, L arg2);

    boolean isSubtypeOf(L arg1, L arg2);
}

