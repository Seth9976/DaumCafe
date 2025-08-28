package androidx.compose.material3.carousel;

public interface t {
    void add(float arg1, boolean arg2);

    static void add$default(t t0, float f, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: add");
        }
        if((v & 2) != 0) {
            z = false;
        }
        ((v)t0).add(f, z);
    }
}

