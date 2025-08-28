package androidx.navigation;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/navigation/NavDestination;", "destination", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class NavController.executePopOperations.5 extends Lambda implements l {
    public static final NavController.executePopOperations.5 INSTANCE;

    static {
        NavController.executePopOperations.5.INSTANCE = new NavController.executePopOperations.5();
    }

    public NavController.executePopOperations.5() {
        super(1);
    }

    public final NavDestination invoke(NavDestination navDestination0) {
        A.checkNotNullParameter(navDestination0, "destination");
        NavGraph navGraph0 = navDestination0.getParent();
        return navGraph0 != null && navGraph0.getStartDestinationId() == navDestination0.getId() ? navDestination0.getParent() : null;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((NavDestination)object0));
    }
}

