package androidx.compose.ui.graphics;

public interface a1 {
    float getLength();

    long getPosition-tuRUvjQ(float arg1);

    boolean getSegment(float arg1, float arg2, U0 arg3, boolean arg4);

    static boolean getSegment$default(a1 a10, float f, float f1, U0 u00, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSegment");
        }
        if((v & 8) != 0) {
            z = true;
        }
        return ((y)a10).getSegment(f, f1, u00, z);
    }

    long getTangent-tuRUvjQ(float arg1);

    void setPath(U0 arg1, boolean arg2);
}

