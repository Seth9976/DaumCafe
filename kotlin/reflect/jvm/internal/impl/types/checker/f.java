package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.E;
import kotlin.reflect.jvm.internal.impl.types.I;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import v8.i;

public abstract class f {
    public static final U0 intersectTypes(List list0) {
        T t0;
        A.checkNotNullParameter(list0, "types");
        switch(list0.size()) {
            case 0: {
                throw new IllegalStateException("Expected some types");
            }
            case 1: {
                return (U0)s0.single(list0);
            }
            default: {
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                boolean z = false;
                boolean z1 = false;
                for(Object object0: list0) {
                    U0 u00 = (U0)object0;
                    z = z || N.isError(u00);
                    if(u00 instanceof T) {
                        t0 = (T)u00;
                    }
                    else {
                        if(!(u00 instanceof E)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if(kotlin.reflect.jvm.internal.impl.types.A.isDynamic(u00)) {
                            return u00;
                        }
                        t0 = ((E)u00).getLowerBound();
                        z1 = true;
                    }
                    arrayList0.add(t0);
                }
                if(z) {
                    return i.createErrorType(ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES, new String[]{list0.toString()});
                }
                if(!z1) {
                    return z.INSTANCE.intersectTypes$descriptors(arrayList0);
                }
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object1: list0) {
                    arrayList1.add(I.upperIfFlexible(((U0)object1)));
                }
                return KotlinTypeFactory.flexibleType(z.INSTANCE.intersectTypes$descriptors(arrayList0), z.INSTANCE.intersectTypes$descriptors(arrayList1));
            }
        }
    }
}

