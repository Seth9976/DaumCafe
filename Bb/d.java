package Bb;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class d {
    public static final int[] a;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        d.a = arr_v;
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            d.a[NavigationButtonType.EDIT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

