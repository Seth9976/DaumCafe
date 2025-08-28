package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;

public abstract class f {
    public static final d access$child(d d0, String s) {
        d d1 = d0.child(i.identifier(s));
        A.checkNotNullExpressionValue(d1, "child(Name.identifier(name))");
        return d1;
    }

    public static final d access$childSafe(kotlin.reflect.jvm.internal.impl.name.f f0, String s) {
        d d0 = f0.child(i.identifier(s)).toSafe();
        A.checkNotNullExpressionValue(d0, "child(Name.identifier(name)).toSafe()");
        return d0;
    }
}

