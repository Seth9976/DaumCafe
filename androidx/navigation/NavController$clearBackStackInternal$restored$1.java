package androidx.navigation;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/L;", "invoke", "(Landroidx/navigation/NavOptionsBuilder;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NavController.clearBackStackInternal.restored.1 extends Lambda implements l {
    public static final NavController.clearBackStackInternal.restored.1 INSTANCE;

    static {
        NavController.clearBackStackInternal.restored.1.INSTANCE = new NavController.clearBackStackInternal.restored.1();
    }

    public NavController.clearBackStackInternal.restored.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((NavOptionsBuilder)object0));
        return L.INSTANCE;
    }

    public final void invoke(NavOptionsBuilder navOptionsBuilder0) {
        A.checkNotNullParameter(navOptionsBuilder0, "$this$navOptions");
        navOptionsBuilder0.setRestoreState(true);
    }
}

