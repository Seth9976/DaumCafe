package androidx.compose.foundation.gestures;

import O.i;

public interface c0 {
    void transformBy-d-4ec7I(float arg1, long arg2, float arg3);

    static void transformBy-d-4ec7I$default(c0 c00, float f, long v, float f1, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transformBy-d-4ec7I");
        }
        if((v1 & 1) != 0) {
            f = 1.0f;
        }
        if((v1 & 2) != 0) {
            v = i.Companion.getZero-F1C5BW0();
        }
        if((v1 & 4) != 0) {
            f1 = 0.0f;
        }
        ((p)c00).transformBy-d-4ec7I(f, v, f1);
    }
}

