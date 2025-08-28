package e9;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class k {
    public static final int[] a;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        k.a = arr_v;
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            k.a[NavigationButtonType.REFRESH.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

