package androidx.navigation.compose;

import androidx.navigation.A0;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import androidx.navigation.O;
import androidx.navigation.y0;
import kotlin.Metadata;

@y0("navigation")
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\tB\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/navigation/compose/e;", "Landroidx/navigation/O;", "Landroidx/navigation/A0;", "navigatorProvider", "<init>", "(Landroidx/navigation/A0;)V", "Landroidx/navigation/NavGraph;", "createDestination", "()Landroidx/navigation/NavGraph;", "androidx/navigation/compose/d", "navigation-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class e extends O {
    public static final int $stable;

    public e(A0 a00) {
        super(a00);
    }

    @Override  // androidx.navigation.O
    public NavDestination createDestination() {
        return this.createDestination();
    }

    @Override  // androidx.navigation.O
    public NavGraph createDestination() {
        return new d(this);
    }
}

