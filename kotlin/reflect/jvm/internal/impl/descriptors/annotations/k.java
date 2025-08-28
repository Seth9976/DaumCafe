package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.internal.A;

public abstract class k {
    public static final i composeAnnotations(i i0, i i1) {
        A.checkNotNullParameter(i0, "first");
        A.checkNotNullParameter(i1, "second");
        if(i0.isEmpty()) {
            return i1;
        }
        return !i1.isEmpty() ? new CompositeAnnotations(new i[]{i0, i1}) : i0;
    }
}

