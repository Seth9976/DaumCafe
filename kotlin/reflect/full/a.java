package kotlin.reflect.full;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.reflect.A;
import kotlin.reflect.d;
import kotlin.reflect.f;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.e;

public final class a implements e {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();
    }

    public a() {
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.e
    public Iterable getNeighbors(Object object0) {
        f f0 = ((A)object0).getClassifier();
        d d0 = f0 instanceof d ? ((d)f0) : null;
        if(d0 == null) {
            throw new KotlinReflectionInternalError("Supertype not a class: " + ((A)object0));
        }
        List list0 = d0.getSupertypes();
        if(((A)object0).getArguments().isEmpty()) {
            return list0;
        }
        kotlin.jvm.internal.A.checkNotNull(((A)object0), "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        O0 o00 = O0.create(((KTypeImpl)(((A)object0))).getType());
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object1: list0) {
            A a0 = (A)object1;
            kotlin.jvm.internal.A.checkNotNull(a0, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            L l0 = o00.substitute(((KTypeImpl)a0).getType(), Variance.INVARIANT);
            if(l0 == null) {
                throw new KotlinReflectionInternalError("Type substitution failed: " + a0 + " (" + ((A)object0) + ')');
            }
            kotlin.jvm.internal.A.checkNotNullExpressionValue(l0, "substitutor.substitute((…: $supertype ($current)\")");
            arrayList0.add(new KTypeImpl(l0, null, 2, null));
        }
        return arrayList0;
    }
}

