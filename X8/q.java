package x8;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;

public abstract class q {
    public static final TypeVariance convertVariance(Variance variance0) {
        A.checkNotNullParameter(variance0, "<this>");
        switch(p.$EnumSwitchMapping$0[variance0.ordinal()]) {
            case 1: {
                return TypeVariance.INV;
            }
            case 2: {
                return TypeVariance.IN;
            }
            case 3: {
                return TypeVariance.OUT;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

