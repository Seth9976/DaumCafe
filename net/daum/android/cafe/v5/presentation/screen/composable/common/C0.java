package net.daum.android.cafe.v5.presentation.screen.composable.common;

import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public abstract class c0 {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[MainTab.values().length];
        try {
            arr_v[MainTab.HOME.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MainTab.MY_FEED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c0.$EnumSwitchMapping$0 = arr_v;
    }
}

