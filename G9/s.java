package g9;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarButton.Type;

public abstract class s {
    public static final int[] a;
    public static final int[] b;

    static {
        int[] arr_v = new int[TabBarButton.Type.values().length];
        s.b = arr_v;
        try {
            arr_v[TabBarButton.Type.APPLY_START.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            s.b[TabBarButton.Type.APPLY_TERMINATED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        int[] arr_v1 = new int[NavigationButtonType.values().length];
        s.a = arr_v1;
        try {
            arr_v1[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            s.a[NavigationButtonType.MENU.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

