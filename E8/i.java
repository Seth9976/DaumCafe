package e8;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.text.N;

public abstract class i {
    public static final String access$toRuntimeFqName(c c0) {
        String s = c0.getRelativeClassName().asString();
        A.checkNotNullExpressionValue(s, "relativeClassName.asString()");
        String s1 = N.replace$default(s, '.', '$', false, 4, null);
        return c0.getPackageFqName().isRoot() ? s1 : c0.getPackageFqName() + '.' + s1;
    }
}

