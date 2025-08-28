package net.daum.android.cafe.activity.profile.view;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class c {
    public static final int[] a;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        c.a = arr_v;
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            c.a[NavigationButtonType.OK.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

