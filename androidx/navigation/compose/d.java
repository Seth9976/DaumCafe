package androidx.navigation.compose;

import U7.l;
import androidx.navigation.NavGraph;
import androidx.navigation.Navigator;

public final class d extends NavGraph {
    public static final int $stable = 8;
    public l q;
    public l r;
    public l s;
    public l t;
    public l u;

    public d(Navigator navigator0) {
        super(navigator0);
    }

    public final l getEnterTransition$navigation_compose_release() {
        return this.q;
    }

    public final l getExitTransition$navigation_compose_release() {
        return this.r;
    }

    public final l getPopEnterTransition$navigation_compose_release() {
        return this.s;
    }

    public final l getPopExitTransition$navigation_compose_release() {
        return this.t;
    }

    public final l getSizeTransform$navigation_compose_release() {
        return this.u;
    }

    public final void setEnterTransition$navigation_compose_release(l l0) {
        this.q = l0;
    }

    public final void setExitTransition$navigation_compose_release(l l0) {
        this.r = l0;
    }

    public final void setPopEnterTransition$navigation_compose_release(l l0) {
        this.s = l0;
    }

    public final void setPopExitTransition$navigation_compose_release(l l0) {
        this.t = l0;
    }

    public final void setSizeTransform$navigation_compose_release(l l0) {
        this.u = l0;
    }
}

