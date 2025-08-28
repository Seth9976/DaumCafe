package androidx.compose.animation.core;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class r {
    public r(s s0) {
        super();
    }

    public static final float[] access$getOurPercent(r r0) {
        float[] arr_f;
        r0.getClass();
        if(androidx.compose.animation.core.s.access$get_ourPercent$cp() != null) {
            arr_f = androidx.compose.animation.core.s.access$get_ourPercent$cp();
            A.checkNotNull(arr_f);
            return arr_f;
        }
        androidx.compose.animation.core.s.access$set_ourPercent$cp(new float[91]);
        arr_f = androidx.compose.animation.core.s.access$get_ourPercent$cp();
        A.checkNotNull(arr_f);
        return arr_f;
    }
}

