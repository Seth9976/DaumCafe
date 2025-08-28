package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class m {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NavigationButtonType.SEARCH.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        m.$EnumSwitchMapping$0 = arr_v;
    }
}

