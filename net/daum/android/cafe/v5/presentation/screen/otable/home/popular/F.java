package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import net.daum.android.cafe.v5.presentation.event.ViewPagerEvent;

public abstract class f {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ViewPagerEvent.values().length];
        try {
            arr_v[ViewPagerEvent.RefreshCurrentTab.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ViewPagerEvent.TabReselected.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        f.$EnumSwitchMapping$0 = arr_v;
    }
}

