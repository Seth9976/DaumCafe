package androidx.compose.foundation.gestures;

import O.i;

public final class p implements c0 {
    public final DefaultTransformableState a;

    public p(DefaultTransformableState defaultTransformableState0) {
        super();
        this.a = defaultTransformableState0;
    }

    @Override  // androidx.compose.foundation.gestures.c0
    public void transformBy-d-4ec7I(float f, long v, float f1) {
        this.a.getOnTransformation().invoke(f, i.box-impl(v), f1);
    }
}

