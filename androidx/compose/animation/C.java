package androidx.compose.animation;

import androidx.compose.runtime.Y;
import androidx.compose.runtime.snapshots.SnapshotStateList;

public final class c implements Y {
    public final SnapshotStateList a;
    public final Object b;
    public final AnimatedContentTransitionScopeImpl c;

    public c(SnapshotStateList snapshotStateList0, Object object0, AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl0) {
        this.a = snapshotStateList0;
        this.b = object0;
        this.c = animatedContentTransitionScopeImpl0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.remove(this.b);
        this.c.getTargetSizeMap$animation_release().remove(this.b);
    }
}

