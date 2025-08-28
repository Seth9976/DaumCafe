package g9;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarButton.Type;

public abstract class g {
    public static final int[] a;
    public static final int[] b;

    static {
        int[] arr_v = new int[TabBarButton.Type.values().length];
        g.b = arr_v;
        try {
            arr_v[TabBarButton.Type.EDIT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.b[TabBarButton.Type.DELETE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        int[] arr_v1 = new int[NavigationButtonType.values().length];
        g.a = arr_v1;
        try {
            arr_v1[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[NavigationButtonType.PROFILE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

