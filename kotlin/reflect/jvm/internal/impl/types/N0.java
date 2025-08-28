package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;

public abstract class n0 {
    public static final m0 replaceAnnotations(m0 m00, i i0) {
        A.checkNotNullParameter(m00, "<this>");
        A.checkNotNullParameter(i0, "newAnnotations");
        if(m.getAnnotations(m00) == i0) {
            return m00;
        }
        l l0 = m.getAnnotationsAttribute(m00);
        if(l0 != null) {
            m0 m01 = m00.remove(l0);
            if(m01 != null) {
                m00 = m01;
            }
        }
        return i0.iterator().hasNext() || !i0.isEmpty() ? m00.plus(new l(i0)) : m00;
    }

    public static final m0 toDefaultAttributes(i i0) {
        A.checkNotNullParameter(i0, "<this>");
        return j0.toAttributes$default(q.INSTANCE, i0, null, null, 6, null);
    }
}

