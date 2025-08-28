package androidx.navigation;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/navigation/NavDestination;", "invoke", "(Landroidx/navigation/NavDestination;)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class NavController.launchSingleTopInternal.childHierarchyId.1 extends Lambda implements l {
    public static final NavController.launchSingleTopInternal.childHierarchyId.1 INSTANCE;

    static {
        NavController.launchSingleTopInternal.childHierarchyId.1.INSTANCE = new NavController.launchSingleTopInternal.childHierarchyId.1();
    }

    public NavController.launchSingleTopInternal.childHierarchyId.1() {
        super(1);
    }

    public final Integer invoke(NavDestination navDestination0) {
        A.checkNotNullParameter(navDestination0, "it");
        return navDestination0.getId();
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((NavDestination)object0));
    }
}

