package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.d;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;

public final class g0 implements h0 {
    public static final g0 INSTANCE;

    static {
        g0.INSTANCE = new g0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.h0
    public void boundsViolationInSubstitution(O0 o00, L l0, L l1, v0 v00) {
        A.checkNotNullParameter(o00, "substitutor");
        A.checkNotNullParameter(l0, "unsubstitutedArgument");
        A.checkNotNullParameter(l1, "argument");
        A.checkNotNullParameter(v00, "typeParameter");
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.h0
    public void conflictingProjection(u0 u00, v0 v00, L l0) {
        A.checkNotNullParameter(u00, "typeAlias");
        A.checkNotNullParameter(l0, "substitutedArgument");
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.h0
    public void recursiveTypeAlias(u0 u00) {
        A.checkNotNullParameter(u00, "typeAlias");
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.h0
    public void repeatedAnnotation(d d0) {
        A.checkNotNullParameter(d0, "annotation");
    }
}

