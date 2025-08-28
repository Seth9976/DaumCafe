package androidx.navigation.compose;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import androidx.navigation.V;
import androidx.navigation.s;
import androidx.navigation.x0;
import androidx.navigation.y0;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.e0;

@y0("composable")
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\t\b\u0007\u0018\u0000 \'2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002()B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001A\u00020\f2\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\t\u001A\u0004\u0018\u00010\b2\b\u0010\u000B\u001A\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u001F\u0010\u0014\u001A\u00020\f2\u0006\u0010\u0011\u001A\u00020\u00062\u0006\u0010\u0013\u001A\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001A\u00020\f2\u0006\u0010\u0016\u001A\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001A\u00020\f2\u0006\u0010\u0016\u001A\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0018R \u0010\u001F\u001A\b\u0012\u0004\u0012\u00020\u00120\u001A8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u001D\u0010\u001ER \u0010$\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060!0 8@X\u0080\u0004¢\u0006\u0006\u001A\u0004\b\"\u0010#R\u001D\u0010&\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050 8F¢\u0006\u0006\u001A\u0004\b%\u0010#¨\u0006*"}, d2 = {"Landroidx/navigation/compose/g;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/compose/ComposeNavigator$Destination;", "<init>", "()V", "", "Landroidx/navigation/s;", "entries", "Landroidx/navigation/V;", "navOptions", "Landroidx/navigation/x0;", "navigatorExtras", "Lkotlin/L;", "navigate", "(Ljava/util/List;Landroidx/navigation/V;Landroidx/navigation/x0;)V", "createDestination", "()Landroidx/navigation/compose/ComposeNavigator$Destination;", "popUpTo", "", "savedState", "popBackStack", "(Landroidx/navigation/s;Z)V", "entry", "prepareForTransition", "(Landroidx/navigation/s;)V", "onTransitionComplete", "Landroidx/compose/runtime/D0;", "c", "Landroidx/compose/runtime/D0;", "isPop$navigation_compose_release", "()Landroidx/compose/runtime/D0;", "isPop", "Lkotlinx/coroutines/flow/e0;", "", "getTransitionsInProgress$navigation_compose_release", "()Lkotlinx/coroutines/flow/e0;", "transitionsInProgress", "getBackStack", "backStack", "Companion", "androidx/navigation/compose/f", "Destination", "navigation-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class g extends Navigator {
    public static final int $stable = 0;
    public static final f Companion = null;
    public static final String NAME = "composable";
    public final D0 c;

    static {
        g.Companion = new f(null);
    }

    public g() {
        super();
        this.c = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
    }

    @Override  // androidx.navigation.Navigator
    public NavDestination createDestination() {
        return this.createDestination();
    }

    public ComposeNavigator.Destination createDestination() {
        return new ComposeNavigator.Destination(this, b.INSTANCE.getLambda-1$navigation_compose_release());
    }

    public final e0 getBackStack() {
        return this.a().getBackStack();
    }

    public final e0 getTransitionsInProgress$navigation_compose_release() {
        return this.a().getTransitionsInProgress();
    }

    public final D0 isPop$navigation_compose_release() {
        return this.c;
    }

    @Override  // androidx.navigation.Navigator
    public void navigate(List list0, V v0, x0 x00) {
        for(Object object0: list0) {
            this.a().pushWithTransition(((s)object0));
        }
        this.c.setValue(Boolean.FALSE);
    }

    public final void onTransitionComplete(s s0) {
        this.a().markTransitionComplete(s0);
    }

    @Override  // androidx.navigation.Navigator
    public void popBackStack(s s0, boolean z) {
        this.a().popWithTransition(s0, z);
        this.c.setValue(Boolean.TRUE);
    }

    public final void prepareForTransition(s s0) {
        this.a().prepareForTransition(s0);
    }
}

