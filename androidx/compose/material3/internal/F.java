package androidx.compose.material3.internal;

public interface f {
    void dragTo(float arg1, float arg2);

    static void dragTo$default(f f0, float f1, float f2, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dragTo");
        }
        if((v & 2) != 0) {
            f2 = 0.0f;
        }
        ((h)f0).dragTo(f1, f2);
    }
}

