package x6;

import A7.q;
import java.util.concurrent.Callable;

public abstract class b {
    public static final Callable CALLABLE_ALWAYS_TRUE;
    public static final q PREDICATE_ALWAYS_TRUE;

    static {
        a a0 = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        b.CALLABLE_ALWAYS_TRUE = a0;
        b.PREDICATE_ALWAYS_TRUE = a0;
    }
}

