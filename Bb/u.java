package Bb;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class u {
    public static final int[] a;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        u.a = arr_v;
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            u.a[NavigationButtonType.OK.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            u.a[NavigationButtonType.DRAFT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

