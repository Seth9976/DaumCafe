package androidx.compose.foundation.gestures;

import U7.p;
import androidx.compose.foundation.MutatePriority;
import kotlin.coroutines.d;

public interface d0 {
    boolean isTransformInProgress();

    Object transform(MutatePriority arg1, p arg2, d arg3);

    static Object transform$default(d0 d00, MutatePriority mutatePriority0, p p0, d d0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transform");
        }
        if((v & 1) != 0) {
            mutatePriority0 = MutatePriority.Default;
        }
        return ((DefaultTransformableState)d00).transform(mutatePriority0, p0, d0);
    }
}

