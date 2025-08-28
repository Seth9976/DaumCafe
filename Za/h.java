package za;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class h {
    public static final int[] a;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        h.a = arr_v;
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            h.a[NavigationButtonType.OK.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

