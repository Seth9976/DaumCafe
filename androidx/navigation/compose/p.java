package androidx.navigation.compose;

import androidx.compose.runtime.Y;
import androidx.compose.runtime.a2;
import androidx.navigation.s;

public final class p implements Y {
    public final a2 a;
    public final g b;

    public p(a2 a20, g g0) {
        this.a = a20;
        this.b = g0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        for(Object object0: NavHostKt.access$NavHost$lambda$17(this.a)) {
            this.b.onTransitionComplete(((s)object0));
        }
    }
}

