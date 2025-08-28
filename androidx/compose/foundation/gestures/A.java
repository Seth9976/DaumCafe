package androidx.compose.foundation.gestures;

public interface a {
    void dragTo(float arg1, float arg2);

    static void dragTo$default(a a0, float f, float f1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dragTo");
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        ((b)a0).dragTo(f, f1);
    }
}

