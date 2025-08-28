package androidx.navigation.compose;

import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import androidx.navigation.V;
import androidx.navigation.s;
import androidx.navigation.x0;
import androidx.navigation.y0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlinx.coroutines.flow.e0;

@y0("dialog")
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\b\u0007\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\n\u001A\u00020\u00072\u0006\u0010\u0006\u001A\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0011\u001A\u00020\u00072\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00050\u000B2\b\u0010\u000E\u001A\u0004\u0018\u00010\r2\b\u0010\u0010\u001A\u0004\u0018\u00010\u000FH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001F\u0010\u0018\u001A\u00020\u00072\u0006\u0010\u0015\u001A\u00020\u00052\u0006\u0010\u0017\u001A\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001C\u001A\u00020\u00072\u0006\u0010\u001A\u001A\u00020\u0005H\u0000¢\u0006\u0004\b\u001B\u0010\tR \u0010 \u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000B0\u001D8@X\u0080\u0004¢\u0006\u0006\u001A\u0004\b\u001E\u0010\u001FR \u0010#\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050!0\u001D8@X\u0080\u0004¢\u0006\u0006\u001A\u0004\b\"\u0010\u001F¨\u0006&"}, d2 = {"Landroidx/navigation/compose/m;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/compose/l;", "<init>", "()V", "Landroidx/navigation/s;", "backStackEntry", "Lkotlin/L;", "dismiss$navigation_compose_release", "(Landroidx/navigation/s;)V", "dismiss", "", "entries", "Landroidx/navigation/V;", "navOptions", "Landroidx/navigation/x0;", "navigatorExtras", "navigate", "(Ljava/util/List;Landroidx/navigation/V;Landroidx/navigation/x0;)V", "createDestination", "()Landroidx/navigation/compose/l;", "popUpTo", "", "savedState", "popBackStack", "(Landroidx/navigation/s;Z)V", "entry", "onTransitionComplete$navigation_compose_release", "onTransitionComplete", "Lkotlinx/coroutines/flow/e0;", "getBackStack$navigation_compose_release", "()Lkotlinx/coroutines/flow/e0;", "backStack", "", "getTransitionInProgress$navigation_compose_release", "transitionInProgress", "Companion", "androidx/navigation/compose/k", "navigation-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class m extends Navigator {
    public static final int $stable = 0;
    public static final k Companion = null;
    public static final String NAME = "dialog";

    static {
        m.Companion = new k(null);
    }

    public m() {
        super();
    }

    @Override  // androidx.navigation.Navigator
    public NavDestination createDestination() {
        return this.createDestination();
    }

    public l createDestination() {
        return new l(this, null, c.INSTANCE.getLambda-1$navigation_compose_release(), 2, null);
    }

    public final void dismiss$navigation_compose_release(s s0) {
        this.popBackStack(s0, false);
    }

    public final e0 getBackStack$navigation_compose_release() {
        return this.a().getBackStack();
    }

    public final e0 getTransitionInProgress$navigation_compose_release() {
        return this.a().getTransitionsInProgress();
    }

    @Override  // androidx.navigation.Navigator
    public void navigate(List list0, V v0, x0 x00) {
        for(Object object0: list0) {
            this.a().push(((s)object0));
        }
    }

    public final void onTransitionComplete$navigation_compose_release(s s0) {
        this.a().markTransitionComplete(s0);
    }

    @Override  // androidx.navigation.Navigator
    public void popBackStack(s s0, boolean z) {
        this.a().popWithTransition(s0, z);
        int v = s0.indexOf(((Iterable)this.a().getTransitionsInProgress().getValue()), s0);
        int v1 = 0;
        for(Object object0: ((Iterable)this.a().getTransitionsInProgress().getValue())) {
            if(v1 < 0) {
                h0.throwIndexOverflow();
            }
            if(v1 > v) {
                this.onTransitionComplete$navigation_compose_release(((s)object0));
            }
            ++v1;
        }
    }
}

