package androidx.navigation.compose;

import U7.l;
import U7.q;
import U7.r;
import androidx.compose.animation.d;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.navigation.NavDestination;
import androidx.navigation.s;
import kotlin.L;
import kotlin.f;

public final class ComposeNavigator.Destination extends NavDestination {
    public static final int $stable = 8;
    public final r m;
    public l n;
    public l o;
    public l p;
    public l q;
    public l r;

    @f
    public ComposeNavigator.Destination(g g0, q q0) {
        this(g0, b.composableLambdaInstance(1587956030, true, new r() {
            final q $content;

            {
                this.$content = q0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((d)object0), ((s)object1), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(d d0, s s0, o o0, int v) {
                this.$content.invoke(s0, o0, ((int)(v >> 3 & 14)));
            }
        }));
    }

    public ComposeNavigator.Destination(g g0, r r0) {
        super(g0);
        this.m = r0;
    }

    public final r getContent$navigation_compose_release() {
        return this.m;
    }

    public final l getEnterTransition$navigation_compose_release() {
        return this.n;
    }

    public final l getExitTransition$navigation_compose_release() {
        return this.o;
    }

    public final l getPopEnterTransition$navigation_compose_release() {
        return this.p;
    }

    public final l getPopExitTransition$navigation_compose_release() {
        return this.q;
    }

    public final l getSizeTransform$navigation_compose_release() {
        return this.r;
    }

    public final void setEnterTransition$navigation_compose_release(l l0) {
        this.n = l0;
    }

    public final void setExitTransition$navigation_compose_release(l l0) {
        this.o = l0;
    }

    public final void setPopEnterTransition$navigation_compose_release(l l0) {
        this.p = l0;
    }

    public final void setPopExitTransition$navigation_compose_release(l l0) {
        this.q = l0;
    }

    public final void setSizeTransform$navigation_compose_release(l l0) {
        this.r = l0;
    }
}

