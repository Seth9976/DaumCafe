package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.B;
import kotlin.reflect.jvm.internal.impl.types.C;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.G0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class f extends B {
    public f() {
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.B
    public E0 computeProjection(v0 v00, C c0, TypeParameterUpperBoundEraser typeParameterUpperBoundEraser0, L l0) {
        E0 e00;
        A.checkNotNullParameter(v00, "parameter");
        A.checkNotNullParameter(c0, "typeAttr");
        A.checkNotNullParameter(typeParameterUpperBoundEraser0, "typeParameterUpperBoundEraser");
        A.checkNotNullParameter(l0, "erasedUpperBound");
        if(!(c0 instanceof a)) {
            return super.computeProjection(v00, c0, typeParameterUpperBoundEraser0, l0);
        }
        a a0 = (a)c0;
        if(!a0.isRaw()) {
            a0 = a0.withFlexibility(JavaTypeFlexibility.INFLEXIBLE);
        }
        switch(e.$EnumSwitchMapping$0[a0.getFlexibility().ordinal()]) {
            case 1: {
                return new G0(Variance.INVARIANT, l0);
            }
            case 2: 
            case 3: {
                if(v00.getVariance().getAllowsOutPosition()) {
                    List list0 = l0.getConstructor().getParameters();
                    A.checkNotNullExpressionValue(list0, "erasedUpperBound.constructor.parameters");
                    e00 = list0.isEmpty() ? R0.makeStarProjection(v00, a0) : new G0(Variance.OUT_VARIANCE, l0);
                }
                else {
                    T t0 = DescriptorUtilsKt.getBuiltIns(v00).getNothingType();
                    e00 = new G0(Variance.INVARIANT, t0);
                }
                A.checkNotNullExpressionValue(e00, "{\n                if (!p…          }\n            }");
                return e00;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

