package coil.size;

import kotlin.f;
import kotlin.jvm.internal.A;

public abstract class b {
    public static final j Size(int v, int v1) {
        return new j(a.Dimension(v), a.Dimension(v1));
    }

    public static final j Size(int v, e e0) {
        return new j(a.Dimension(v), e0);
    }

    public static final j Size(e e0, int v) {
        return new j(e0, a.Dimension(v));
    }

    public static final j getOriginalSize() {
        return j.ORIGINAL;
    }

    @f
    public static void getOriginalSize$annotations() {
    }

    public static final boolean isOriginal(j j0) {
        return A.areEqual(j0, j.ORIGINAL);
    }
}

