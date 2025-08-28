package gb;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class e {
    public static final int[] a;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        e.a = arr_v;
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            e.a[NavigationButtonType.CREATE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

