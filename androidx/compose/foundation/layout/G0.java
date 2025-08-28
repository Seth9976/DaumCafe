package androidx.compose.foundation.layout;

import kotlin.jvm.internal.s;

public final class g0 {
    public g0(s s0) {
        super();
    }

    public final FillElement height(float f) {
        return new FillElement(Direction.Vertical, f, "fillMaxHeight");
    }

    public final FillElement size(float f) {
        return new FillElement(Direction.Both, f, "fillMaxSize");
    }

    public final FillElement width(float f) {
        return new FillElement(Direction.Horizontal, f, "fillMaxWidth");
    }
}

