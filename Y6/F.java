package y6;

import A7.g;
import A7.q;
import D9.o;
import android.view.View;
import java.util.concurrent.Callable;
import v7.A;
import w6.a;
import x6.b;
import x6.c;

public abstract class f {
    @Deprecated
    public static g activated(View view0) {
        c.checkNotNull(view0, "view == null");
        view0.getClass();
        return new e(view0, 2);
    }

    public static A attachEvents(View view0) {
        c.checkNotNull(view0, "view == null");
        return new k(view0, 0);
    }

    public static A attaches(View view0) {
        c.checkNotNull(view0, "view == null");
        return new m(view0, true);
    }

    @Deprecated
    public static g clickable(View view0) {
        c.checkNotNull(view0, "view == null");
        view0.getClass();
        return new e(view0, 0);
    }

    public static A clicks(View view0) {
        c.checkNotNull(view0, "view == null");
        return new k(view0, 1);
    }

    public static A detaches(View view0) {
        c.checkNotNull(view0, "view == null");
        return new m(view0, false);
    }

    public static A drags(View view0) {
        c.checkNotNull(view0, "view == null");
        return new p(view0, b.PREDICATE_ALWAYS_TRUE, 0);
    }

    public static A drags(View view0, q q0) {
        c.checkNotNull(view0, "view == null");
        c.checkNotNull(q0, "handled == null");
        return new p(view0, q0, 0);
    }

    public static A draws(View view0) {
        c.checkNotNull(view0, "view == null");
        return new k(view0, 6);
    }

    @Deprecated
    public static g enabled(View view0) {
        c.checkNotNull(view0, "view == null");
        view0.getClass();
        return new e(view0, 3);
    }

    public static a focusChanges(View view0) {
        c.checkNotNull(view0, "view == null");
        return new r(view0);
    }

    public static A globalLayouts(View view0) {
        c.checkNotNull(view0, "view == null");
        return new k(view0, 7);
    }

    public static A hovers(View view0) {
        c.checkNotNull(view0, "view == null");
        return new p(view0, b.PREDICATE_ALWAYS_TRUE, 1);
    }

    public static A hovers(View view0, q q0) {
        c.checkNotNull(view0, "view == null");
        c.checkNotNull(q0, "handled == null");
        return new p(view0, q0, 1);
    }

    public static A keys(View view0) {
        c.checkNotNull(view0, "view == null");
        return new p(view0, b.PREDICATE_ALWAYS_TRUE, 2);
    }

    public static A keys(View view0, q q0) {
        c.checkNotNull(view0, "view == null");
        c.checkNotNull(q0, "handled == null");
        return new p(view0, q0, 2);
    }

    public static A layoutChangeEvents(View view0) {
        c.checkNotNull(view0, "view == null");
        return new k(view0, 2);
    }

    public static A layoutChanges(View view0) {
        c.checkNotNull(view0, "view == null");
        return new k(view0, 3);
    }

    public static A longClicks(View view0) {
        c.checkNotNull(view0, "view == null");
        return new y(view0, b.CALLABLE_ALWAYS_TRUE, 0);
    }

    public static A longClicks(View view0, Callable callable0) {
        c.checkNotNull(view0, "view == null");
        c.checkNotNull(callable0, "handled == null");
        return new y(view0, callable0, 0);
    }

    public static A preDraws(View view0, Callable callable0) {
        c.checkNotNull(view0, "view == null");
        c.checkNotNull(callable0, "proceedDrawingPass == null");
        return new y(view0, callable0, 1);
    }

    @Deprecated
    public static g pressed(View view0) {
        c.checkNotNull(view0, "view == null");
        view0.getClass();
        return new e(view0, 1);
    }

    public static A scrollChangeEvents(View view0) {
        c.checkNotNull(view0, "view == null");
        return new k(view0, 4);
    }

    @Deprecated
    public static g selected(View view0) {
        c.checkNotNull(view0, "view == null");
        view0.getClass();
        return new e(view0, 4);
    }

    public static A systemUiVisibilityChanges(View view0) {
        c.checkNotNull(view0, "view == null");
        return new k(view0, 5);
    }

    public static A touches(View view0) {
        c.checkNotNull(view0, "view == null");
        return new p(view0, b.PREDICATE_ALWAYS_TRUE, 3);
    }

    public static A touches(View view0, q q0) {
        c.checkNotNull(view0, "view == null");
        c.checkNotNull(q0, "handled == null");
        return new p(view0, q0, 3);
    }

    public static g visibility(View view0) {
        c.checkNotNull(view0, "view == null");
        return f.visibility(view0, 8);
    }

    public static g visibility(View view0, int v) {
        c.checkNotNull(view0, "view == null");
        switch(v) {
            case 0: {
                throw new IllegalArgumentException("Setting visibility to VISIBLE when false would have no effect.");
            }
            case 4: 
            case 8: {
                return new o(view0, v, 2);
            }
            default: {
                throw new IllegalArgumentException("Must set visibility to INVISIBLE or GONE when false.");
            }
        }
    }
}

