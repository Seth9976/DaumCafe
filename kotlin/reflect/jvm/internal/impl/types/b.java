package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;

public class B {
    public B() {
        super();
    }

    public E0 computeProjection(v0 v00, C c0, TypeParameterUpperBoundEraser typeParameterUpperBoundEraser0, L l0) {
        A.checkNotNullParameter(v00, "parameter");
        A.checkNotNullParameter(c0, "typeAttr");
        A.checkNotNullParameter(typeParameterUpperBoundEraser0, "typeParameterUpperBoundEraser");
        A.checkNotNullParameter(l0, "erasedUpperBound");
        return new G0(Variance.OUT_VARIANCE, l0);
    }

    public static E0 computeProjection$default(B b0, v0 v00, C c0, TypeParameterUpperBoundEraser typeParameterUpperBoundEraser0, L l0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeProjection");
        }
        if((v & 8) != 0) {
            l0 = typeParameterUpperBoundEraser0.getErasedUpperBound(v00, c0);
        }
        return b0.computeProjection(v00, c0, typeParameterUpperBoundEraser0, l0);
    }
}

