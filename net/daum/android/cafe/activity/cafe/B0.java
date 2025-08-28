package net.daum.android.cafe.activity.cafe;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class b0 {
    public static final int[] a;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        b0.a = arr_v;
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b0.a[NavigationButtonType.REFRESH.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

