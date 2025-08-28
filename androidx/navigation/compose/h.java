package androidx.navigation.compose;

import androidx.compose.runtime.Y;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.navigation.s;

public final class h implements Y {
    public final m a;
    public final s b;
    public final SnapshotStateList c;

    public h(m m0, s s0, SnapshotStateList snapshotStateList0) {
        this.a = m0;
        this.b = s0;
        this.c = snapshotStateList0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.onTransitionComplete$navigation_compose_release(this.b);
        this.c.remove(this.b);
    }
}

