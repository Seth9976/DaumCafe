package kotlin.jvm.internal;

import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.B;

public final class O {
    public O(s s0) {
        super();
    }

    public final String toString(B b0) {
        A.checkNotNullParameter(b0, "typeParameter");
        StringBuilder stringBuilder0 = new StringBuilder();
        switch(N.$EnumSwitchMapping$0[b0.getVariance().ordinal()]) {
            case 1: {
                break;
            }
            case 2: {
                stringBuilder0.append("in ");
                break;
            }
            case 3: {
                stringBuilder0.append("out ");
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        stringBuilder0.append(b0.getName());
        return stringBuilder0.toString();
    }
}

