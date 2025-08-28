package net.daum.android.cafe.activity.profile.view;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class g {
    public static final int[] a;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        g.a = arr_v;
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[NavigationButtonType.OK.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

