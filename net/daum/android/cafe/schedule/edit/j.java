package net.daum.android.cafe.schedule.edit;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class j {
    public static final int[] a;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        j.a = arr_v;
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            j.a[NavigationButtonType.OK.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

