package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.SubcomposeLayoutState;

public final class n0 {
    public static final int $stable = 8;
    public final H a;
    public final SubcomposeLayoutState b;
    public final r0 c;

    public n0(H h0, SubcomposeLayoutState subcomposeLayoutState0, r0 r00) {
        super();
        this.a = h0;
        this.b = subcomposeLayoutState0;
        this.c = r00;
    }

    public static final H access$getItemContentFactory$p(n0 n00) {
        return n00.a;
    }

    public static final SubcomposeLayoutState access$getSubcomposeLayoutState$p(n0 n00) {
        return n00.b;
    }

    public final p0 createNestedPrefetchRequest-VKLhPVY(int v, long v1, o0 o00) {
        return new m0(this, v, v1, o00, null);
    }

    public final b0 schedulePrefetch-VKLhPVY(int v, long v1, o0 o00) {
        b0 b00 = new m0(this, v, v1, o00, null);
        this.c.schedulePrefetch(((p0)b00));
        return b00;
    }
}

