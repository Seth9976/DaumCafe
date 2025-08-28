package net.daum.android.cafe.activity.homemain;

import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public abstract class o {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[MainTab.values().length];
        try {
            arr_v[MainTab.HOME.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MainTab.OCAFE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MainTab.MY_CAFE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MainTab.POPULAR.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MainTab.MY_FEED.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MainTab.MY_NOTICE.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        o.$EnumSwitchMapping$0 = arr_v;
    }
}

