package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.internal.A;

public abstract class h {
    public static d findAnnotation(i i0, kotlin.reflect.jvm.internal.impl.name.d d0) {
        A.checkNotNullParameter(d0, "fqName");
        for(Object object0: i0) {
            if(A.areEqual(((d)object0).getFqName(), d0)) {
                return (d)object0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static boolean hasAnnotation(i i0, kotlin.reflect.jvm.internal.impl.name.d d0) {
        A.checkNotNullParameter(d0, "fqName");
        return i0.findAnnotation(d0) != null;
    }
}

