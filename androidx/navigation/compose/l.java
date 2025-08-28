package androidx.navigation.compose;

import U7.q;
import androidx.compose.ui.window.i;
import androidx.navigation.NavDestination;
import androidx.navigation.g;
import kotlin.jvm.internal.s;

public final class l extends NavDestination implements g {
    public static final int $stable;
    public final i m;
    public final q n;

    public l(m m0, i i0, q q0) {
        super(m0);
        this.m = i0;
        this.n = q0;
    }

    public l(m m0, i i0, q q0, int v, s s0) {
        if((v & 2) != 0) {
            i0 = new i(false, false, false, 7, null);
        }
        this(m0, i0, q0);
    }

    public final q getContent$navigation_compose_release() {
        return this.n;
    }

    public final i getDialogProperties$navigation_compose_release() {
        return this.m;
    }
}

