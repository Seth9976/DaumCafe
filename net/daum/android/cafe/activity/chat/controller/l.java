package net.daum.android.cafe.activity.chat.controller;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class l {
    public static final int[] a;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        l.a = arr_v;
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.a[NavigationButtonType.MORE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

