package kotlin.reflect.jvm;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.G;
import kotlin.reflect.A;
import kotlin.reflect.B;
import kotlin.reflect.d;
import kotlin.reflect.f;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.h;

public abstract class b {
    public static final d getJvmErasure(A a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "<this>");
        f f0 = a0.getClassifier();
        if(f0 != null) {
            d d0 = b.getJvmErasure(f0);
            if(d0 != null) {
                return d0;
            }
        }
        throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + a0);
    }

    public static final d getJvmErasure(f f0) {
        Object object0;
        kotlin.jvm.internal.A.checkNotNullParameter(f0, "<this>");
        if(f0 instanceof d) {
            return (d)f0;
        }
        if(!(f0 instanceof B)) {
            throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + f0);
        }
        List list0 = ((B)f0).getUpperBounds();
        Iterator iterator0 = list0.iterator();
        while(true) {
            object0 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object1 = iterator0.next();
            kotlin.jvm.internal.A.checkNotNull(((A)object1), "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            h h0 = ((KTypeImpl)(((A)object1))).getType().getConstructor().getDeclarationDescriptor();
            if(h0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f) {
                object0 = (kotlin.reflect.jvm.internal.impl.descriptors.f)h0;
            }
            if(object0 != null && ((kotlin.reflect.jvm.internal.impl.descriptors.f)object0).getKind() != ClassKind.INTERFACE && ((kotlin.reflect.jvm.internal.impl.descriptors.f)object0).getKind() != ClassKind.ANNOTATION_CLASS) {
                object0 = object1;
                break;
            }
        }
        A a0 = (A)object0;
        if(a0 == null) {
            a0 = (A)s0.firstOrNull(list0);
        }
        if(a0 != null) {
            d d0 = b.getJvmErasure(a0);
            return d0 == null ? G.getOrCreateKotlinClass(Object.class) : d0;
        }
        return G.getOrCreateKotlinClass(Object.class);
    }

    public static void getJvmErasure$annotations(A a0) {
    }
}

