package androidx.window.layout;

import androidx.window.core.b;
import kotlin.jvm.internal.A;

public final class s {
    public s(kotlin.jvm.internal.s s0) {
        super();
    }

    public final void validateFeatureBounds$window_release(b b0) {
        A.checkNotNullParameter(b0, "bounds");
        if(b0.getWidth() == 0 && b0.getHeight() == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if(b0.getLeft() != 0 && b0.getTop() != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }
}

