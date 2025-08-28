package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.g0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.checker.m;

public final class r {
    public r(s s0) {
        super();
    }

    public final kotlin.reflect.jvm.internal.impl.types.s makeDefinitelyNotNull(U0 u00, boolean z, boolean z1) {
        boolean z2;
        A.checkNotNullParameter(u00, "type");
        if(u00 instanceof kotlin.reflect.jvm.internal.impl.types.s) {
            return (kotlin.reflect.jvm.internal.impl.types.s)u00;
        }
        if(!z1) {
            u00.getConstructor();
            if(!(u00.getConstructor().getDeclarationDescriptor() instanceof v0) && !(u00 instanceof m) && !(u00 instanceof b0)) {
                z2 = false;
            }
            else if(u00 instanceof b0) {
                z2 = R0.isNullableType(u00);
            }
            else {
                h h0 = u00.getConstructor().getDeclarationDescriptor();
                g0 g00 = h0 instanceof g0 ? ((g0)h0) : null;
                if(g00 == null || g00.isInitialized()) {
                    z2 = !z || !(u00.getConstructor().getDeclarationDescriptor() instanceof v0) ? !kotlin.reflect.jvm.internal.impl.types.checker.s.INSTANCE.isSubtypeOfAny(u00) : R0.isNullableType(u00);
                }
                else {
                    z2 = true;
                }
            }
            if(!z2) {
                return null;
            }
        }
        if(u00 instanceof E) {
            A.areEqual(((E)u00).getLowerBound().getConstructor(), ((E)u00).getUpperBound().getConstructor());
        }
        return new kotlin.reflect.jvm.internal.impl.types.s(I.lowerIfFlexible(u00).makeNullableAsSpecified(false), z, null);
    }

    public static kotlin.reflect.jvm.internal.impl.types.s makeDefinitelyNotNull$default(r r0, U0 u00, boolean z, boolean z1, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        if((v & 4) != 0) {
            z1 = false;
        }
        return r0.makeDefinitelyNotNull(u00, z, z1);
    }
}

