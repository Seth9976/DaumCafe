package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class q {
    public q(s s0) {
        super();
    }

    public final T findIntersectionType(Collection collection0) {
        Set set0;
        A.checkNotNullParameter(collection0, "types");
        IntegerLiteralTypeConstructor.Companion.Mode integerLiteralTypeConstructor$Companion$Mode0 = IntegerLiteralTypeConstructor.Companion.Mode.INTERSECTION_TYPE;
        if(!collection0.isEmpty()) {
            Iterator iterator0 = collection0.iterator();
            if(!iterator0.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can\'t be reduced.");
            }
            Object object0 = iterator0.next();
            while(iterator0.hasNext()) {
                Object object1 = iterator0.next();
                T t0 = (T)object1;
                object0 = (T)object0;
                r.Companion.getClass();
                if(object0 != null && t0 != null) {
                    x0 x00 = ((L)object0).getConstructor();
                    x0 x01 = t0.getConstructor();
                    boolean z = x00 instanceof r;
                    if(z && x01 instanceof r) {
                        switch(p.$EnumSwitchMapping$0[integerLiteralTypeConstructor$Companion$Mode0.ordinal()]) {
                            case 1: {
                                set0 = s0.intersect(((r)x00).getPossibleTypes(), ((r)x01).getPossibleTypes());
                                break;
                            }
                            case 2: {
                                set0 = s0.union(((r)x00).getPossibleTypes(), ((r)x01).getPossibleTypes());
                                break;
                            }
                            default: {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        r r0 = new r(r.access$getValue$p(((r)x00)), r.access$getModule$p(((r)x00)), set0, null);
                        object0 = KotlinTypeFactory.integerLiteralType(m0.Companion.getEmpty(), r0, false);
                    }
                    else if(z) {
                        if(!((r)x00).getPossibleTypes().contains(t0)) {
                            t0 = null;
                        }
                        object0 = t0;
                    }
                    else if(!(x01 instanceof r) || !((r)x01).getPossibleTypes().contains(object0)) {
                        object0 = null;
                    }
                }
                else {
                    object0 = null;
                }
            }
            return (T)object0;
        }
        return null;
    }
}

